package com.wsturgiss.lightimmich

import com.wsturgiss.lightimmich.immich.ImmichSetupQr
import com.wsturgiss.lightimmich.immich.ImmichSetupQr.ParseResult
import com.wsturgiss.lightimmich.ui.SetupForm
import com.wsturgiss.lightimmich.ui.applySetupScan
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ImmichSetupQrTest {
    private val key = "test-api-key-0123456789"

    private fun payload(url: String = "https://photos.example.com", apiKey: String = key, version: String = "1", type: String = "light-immich-setup") =
        """{"type":"$type","version":$version,"url":"$url","apiKey":"$apiKey"}"""

    private fun success(raw: String) = (ImmichSetupQr.parse(raw) as? ParseResult.Success)?.config
        ?: throw AssertionError("expected success for $raw, got ${ImmichSetupQr.parse(raw)}")

    private fun failure(raw: String): String {
        val result = ImmichSetupQr.parse(raw)
        assertTrue("expected failure for $raw, got $result", result is ParseResult.Failure)
        return (result as ParseResult.Failure).reason
    }

    @Test fun validPayload() {
        val config = success(payload())
        assertEquals("https://photos.example.com", config.url)
        assertEquals(key, config.apiKey)
        assertFalse(config.usesHttp)
    }

    @Test fun valuesAndWhitespaceAreTrimmedAndUnknownKeysIgnored() {
        val config = success("  {\"type\":\"light-immich-setup\",\"version\":1,\"url\":\" https://photos.example.com/ \",\"apiKey\":\" $key \",\"label\":\"home\"}\n")
        assertEquals("https://photos.example.com/", config.url)
        assertEquals(key, config.apiKey)
    }

    @Test fun httpUrlIsAcceptedAndFlagged() {
        assertTrue(success(payload(url = "http://192.168.1.20:2283")).usesHttp)
        assertTrue(success(payload(url = "HTTP://192.168.1.20:2283")).usesHttp)
    }

    @Test fun missingFieldsAreRejected() {
        assertTrue("URL" in failure("""{"type":"light-immich-setup","version":1,"apiKey":"$key"}"""))
        assertTrue("URL" in failure(payload(url = "  ")))
        assertTrue("API key" in failure("""{"type":"light-immich-setup","version":1,"url":"https://photos.example.com"}"""))
        assertTrue("API key" in failure(payload(apiKey = "   ")))
        assertTrue("version" in failure("""{"type":"light-immich-setup","url":"https://photos.example.com","apiKey":"$key"}"""))
    }

    @Test fun wrongTypesAreRejected() {
        assertTrue("URL" in failure("""{"type":"light-immich-setup","version":1,"url":42,"apiKey":"$key"}"""))
        assertTrue("API key" in failure("""{"type":"light-immich-setup","version":1,"url":"https://photos.example.com","apiKey":123}"""))
        assertTrue("version" in failure(payload(version = "\"1\"")))
    }

    @Test fun otherVersionsAndTypesAreRejected() {
        assertTrue("newer version" in failure(payload(version = "2")))
        assertTrue("not an Immich setup code" in failure(payload(type = "something-else")))
        assertTrue("not an Immich setup code" in failure("""{"version":1,"url":"https://photos.example.com","apiKey":"$key"}"""))
    }

    @Test fun malformedInputIsRejected() {
        listOf(
            "",
            "   ",
            "https://photos.example.com",
            "WIFI:S:home;T:WPA;P:pass;;",
            "not a setup code",
            """{"type":"light-immich-setup","version":1,""",
            """{type: light-immich-setup}""",
            """["light-immich-setup"]""",
        ).forEach { failure(it) }
    }

    @Test fun invalidUrlsAreRejected() {
        assertTrue("https://" in failure(payload(url = "ftp://photos.example.com")))
        assertTrue("https://" in failure(payload(url = "javascript:alert(1)")))
        assertTrue("https://" in failure(payload(url = "photos.example.com")))
        assertTrue("host" in failure(payload(url = "https:///no-host")))
        assertTrue("not valid" in failure(payload(url = "https://photos example.com")))
    }

    @Test fun failureReasonsAndToStringNeverContainTheApiKey() {
        listOf(payload(version = "2"), payload(url = "ftp://x"), payload(type = "other"), payload(url = "https:///x"))
            .forEach { assertFalse(key in failure(it)) }
        assertFalse(key in success(payload()).toString())
        assertFalse(key in SetupForm("https://photos.example.com", key).toString())
    }

    @Test fun scanFillsTheSetupFormAndKeepsItOnFailure() {
        val typed = SetupForm("https://typed.example.com", "typed-key", allowHttp = false)
        val scanned = applySetupScan(typed, payload())
        assertEquals(SetupForm("https://photos.example.com", key, allowHttp = false), scanned.form)
        assertTrue("Setup code scanned" in scanned.message)

        val http = applySetupScan(typed, payload(url = "http://192.168.1.20:2283"))
        assertEquals(SetupForm("http://192.168.1.20:2283", key, allowHttp = true), http.form)
        assertTrue("unencrypted HTTP" in http.message)

        val rejected = applySetupScan(typed, "WIFI:S:home;;")
        assertEquals(typed, rejected.form)
        assertEquals("This QR code is not an Immich setup code.", rejected.message)
    }
}
