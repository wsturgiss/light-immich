package com.wsturgiss.lightimmich.immich

import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.intOrNull
import java.net.URI
import java.net.URISyntaxException

/**
 * Reads an Immich server URL and API key from a scanned setup QR code.
 *
 * Payload, version 1 (JSON object; other keys are ignored):
 *
 * ```
 * {"type":"light-immich-setup","version":1,"url":"https://photos.example.com","apiKey":"..."}
 * ```
 *
 * `url` must be an http or https URL with a host. `apiKey` must be a non-blank string.
 * [ImmichRepository.configure] still normalizes the URL and checks the key against the server
 * before anything is saved. Failure reasons never include the API key.
 *
 * `scripts/make-setup-qr.sh` generates codes in this format.
 */
object ImmichSetupQr {
    const val TYPE = "light-immich-setup"
    const val VERSION = 1

    class Config(val url: String, val apiKey: String) {
        val usesHttp get() = url.startsWith("http://", ignoreCase = true)

        override fun equals(other: Any?) = other is Config && other.url == url && other.apiKey == apiKey
        override fun hashCode() = 31 * url.hashCode() + apiKey.hashCode()

        /** Leaves the API key out, so a logged or printed Config does not leak it. */
        override fun toString() = "Config(url=$url, apiKey=<redacted>)"
    }

    sealed interface ParseResult {
        data class Success(val config: Config) : ParseResult
        data class Failure(val reason: String) : ParseResult
    }

    private val json = Json { isLenient = false }

    fun parse(raw: String): ParseResult {
        val text = raw.trim()
        if (text.isEmpty()) return failure("The QR code is empty.")
        val obj = if (text.startsWith("{")) {
            try {
                json.parseToJsonElement(text) as? JsonObject
            } catch (_: SerializationException) {
                null
            }
        } else {
            null
        } ?: return failure(NOT_SETUP_CODE)

        if (obj.string("type") != TYPE) return failure(NOT_SETUP_CODE)
        val version = (obj["version"] as? JsonPrimitive)?.takeIf { !it.isString }?.intOrNull
            ?: return failure("The setup code has no version.")
        if (version != VERSION) return failure("This setup code needs a newer version of Immich.")

        val url = obj.string("url")?.trim()?.ifEmpty { null }
            ?: return failure("The setup code has no server URL.")
        val apiKey = obj.string("apiKey")?.trim()?.ifEmpty { null }
            ?: return failure("The setup code has no API key.")

        val uri = try {
            URI(url)
        } catch (_: URISyntaxException) {
            return failure("The setup code's server URL is not valid.")
        }
        val scheme = uri.scheme?.lowercase()
        if (scheme != "https" && scheme != "http") return failure("The setup code's server URL must start with https:// or http://.")
        if (uri.host.isNullOrEmpty()) return failure("The setup code's server URL has no host.")

        return ParseResult.Success(Config(url, apiKey))
    }

    private fun JsonObject.string(name: String) = (this[name] as? JsonPrimitive)?.takeIf { it.isString }?.content

    private fun failure(reason: String) = ParseResult.Failure(reason)

    private const val NOT_SETUP_CODE = "This QR code is not an Immich setup code."
}
