package com.wsturgiss.lightimmich.immich

import android.content.ContentResolver
import android.net.Uri
import android.util.Log
import com.wsturgiss.lightimmich.backup.UploadException
import com.wsturgiss.lightimmich.database.BackupRecord
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okio.BufferedSink
import okio.source
import java.io.IOException
import java.io.InterruptedIOException
import java.time.Instant
import java.util.concurrent.TimeUnit

data class ImmichCredentials(val baseUrl: String, val apiKey: String)

class ImmichRepository(private val api: ImmichApi, private val store: SecureCredentialStore) {
    fun connected() = store.getImmich() != null

    suspend fun configure(baseUrl: String, apiKey: String, allowHttp: Boolean) {
        val credentials = ImmichCredentials(normalizeUrl(baseUrl, allowHttp), apiKey.trim())
        require(credentials.apiKey.isNotEmpty()) { "API key is required" }
        withContext(Dispatchers.IO) { api.validate(credentials) }
        store.saveImmich(credentials)
    }

    fun backupCredentials() = store.getImmich()?.let {
        ImmichBackupCredentials(it.baseUrl, it.apiKey, store.immichDeviceId())
    } ?: throw ImmichAuthorizationException()
    fun disconnect() = store.clearImmich()

    companion object {
        fun normalizeUrl(value: String, allowHttp: Boolean = false): String {
            val input = value.trim().trimEnd('/')
            val url = if (input.contains("://")) input else "${if (allowHttp) "http" else "https"}://$input"
            require(url.startsWith("https://") || allowHttp && url.startsWith("http://")) {
                "Use an https:// server URL or enable unencrypted HTTP"
            }
            return url
        }
    }
}

@Serializable private data class ImmichAssetResponse(val id: String, val status: String)

data class ImmichBackupCredentials(val baseUrl: String, val apiKey: String, val deviceId: String)

class ImmichAuthorizationException : IOException("Immich API key is no longer valid")

class ImmichApi(private val resolver: ContentResolver, private val client: OkHttpClient) {
    private val json = Json { ignoreUnknownKeys = true }

    fun validate(credentials: ImmichCredentials) {
        execute(
            credentials,
            Request.Builder().url(url(credentials.baseUrl, "/api/users/me")).header("x-api-key", credentials.apiKey).get().build(),
            client.newBuilder().callTimeout(CONNECTION_TIMEOUT_SECONDS, TimeUnit.SECONDS).build(),
            validationRequest = true,
        ) { Unit }
    }

    fun upload(credentials: ImmichBackupCredentials, item: BackupRecord): String {
        val body = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart("assetData", item.displayName ?: "LightPhone-${item.id}", streamBody(Uri.parse(item.contentUri), item.mimeType, item.sizeBytes))
            .addFormDataPart("deviceId", credentials.deviceId)
            .addFormDataPart("deviceAssetId", "${item.mediaStoreVolume}-${item.mediaStoreId}")
            .addFormDataPart("fileCreatedAt", timestamp(item.dateTakenMillis ?: item.dateAddedSeconds?.times(1000)))
            .addFormDataPart("fileModifiedAt", timestamp(item.dateModifiedSeconds?.times(1000) ?: item.dateTakenMillis ?: item.dateAddedSeconds?.times(1000)))
            .build()
        return execute(ImmichCredentials(credentials.baseUrl, credentials.apiKey), Request.Builder().url(url(credentials.baseUrl, "/api/assets")).header("x-api-key", credentials.apiKey).post(body).build()) {
            json.decodeFromString<ImmichAssetResponse>(it).id
        }
    }

    private fun streamBody(uri: Uri, mime: String, size: Long) = object : RequestBody() {
        override fun contentType() = mime.toMediaType()
        override fun contentLength() = if (size > 0) size else -1L
        override fun writeTo(sink: BufferedSink) {
            resolver.openInputStream(uri)?.use { sink.writeAll(it.source()) } ?: throw java.io.FileNotFoundException("Local photo unavailable")
        }
    }

    private fun timestamp(value: Long?) = Instant.ofEpochMilli(value ?: System.currentTimeMillis()).toString()
    private fun url(base: String, path: String) = base.trimEnd('/') + path
    private fun <T> execute(
        credentials: ImmichCredentials,
        request: Request,
        http: OkHttpClient = client,
        validationRequest: Boolean = false,
        parse: (String) -> T,
    ): T = try {
        http.newCall(request).execute().use {
            Log.i("PhotoBackupImmich", "server response HTTP ${it.code}")
            if (it.code == 401 || it.code == 403) throw ImmichAuthorizationException()
            if (!it.isSuccessful) throw UploadException("immich_http_${it.code}", "Immich returned HTTP ${it.code}", it.code == 408 || it.code == 429 || it.code >= 500, it.header("Retry-After")?.toLongOrNull()?.times(1000))
            parse(it.body?.string().orEmpty())
        }
    } catch (e: java.io.FileNotFoundException) {
        throw e
    } catch (e: UploadException) {
        throw e
    } catch (e: InterruptedIOException) {
        if (validationRequest) {
            throw UploadException("immich_connection_timeout", "Connection timed out after $CONNECTION_TIMEOUT_SECONDS seconds. Check the server URL and network.", true)
        }
        throw unreachable()
    } catch (e: IOException) {
        throw unreachable()
    }

    companion object {
        const val CONNECTION_TIMEOUT_SECONDS = 20L
        fun unreachable() = UploadException("immich_unreachable", "Immich server is unreachable. Check the server URL and network.", true)
    }
}
