package com.kingzcheung.xime.util

import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import okhttp3.RequestBody.Companion.toRequestBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class GithubDownloadAcceleratorTest {
    private val release = "https://github.com/owner/repo/releases/download/v1/plugin.xipk"
    private val raw = "https://raw.githubusercontent.com/owner/repo/main/index.yaml"

    private fun client(seen: MutableList<String>, respond: (Request) -> Int): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(GithubDownloadAccelerator)
            .addInterceptor { chain ->
                val request = chain.request()
                seen.add(request.url.toString())
                val code = respond(request)
                Response.Builder().request(request).protocol(Protocol.HTTP_1_1)
                    .code(code).message("test").body("test".toResponseBody()).build()
            }.build()

    @Test fun publicReleaseAndRawFilesUseMirrorFirst() {
        for (url in listOf(release, raw)) {
            val seen = mutableListOf<String>()
            client(seen) { 200 }.newCall(Request.Builder().url(url).build()).execute().close()
            assertEquals(listOf("https://ghfast.top/$url"), seen)
        }
    }

    @Test fun unsuccessfulMirrorFallsBackToOriginal() {
        val seen = mutableListOf<String>()
        client(seen) { if (it.url.host == "ghfast.top") 503 else 200 }
            .newCall(Request.Builder().url(release).build()).execute().use { assertEquals(200, it.code) }
        assertEquals(listOf("https://ghfast.top/$release", release), seen)
    }

    @Test fun mirrorConnectionFailureFallsBackToOriginal() {
        val seen = mutableListOf<String>()
        client(seen) {
            if (it.url.host == "ghfast.top") throw IOException("mirror unavailable")
            200
        }.newCall(Request.Builder().url(release).build()).execute().use { assertEquals(200, it.code) }
        assertEquals(listOf("https://ghfast.top/$release", release), seen)
    }

    @Test fun privateOrUnsupportedRequestsAreNeverSentToMirror() {
        val requests = listOf(
            Request.Builder().url("$release?token=secret").build(),
            Request.Builder().url(release).header("Authorization", "Bearer secret").build(),
            Request.Builder().url(release).header("Cookie", "session=secret").build(),
            Request.Builder().url("https://user:secret@github.com/owner/repo/releases/download/v1/a.zip").build(),
            Request.Builder().url("https://example.com/file.zip").build(),
            Request.Builder().url("https://github.com/owner/repo").build(),
            Request.Builder().url("https://api.github.com/repos/owner/repo").build(),
            Request.Builder().url(release).post("payload".toRequestBody()).build(),
        )
        for (request in requests) {
            val seen = mutableListOf<String>()
            client(seen) { 200 }.newCall(request).execute().close()
            assertEquals(listOf(request.url.toString()), seen)
            assertTrue(seen.none { it.startsWith("https://ghfast.top/") })
        }
    }

    @Test fun headRequestsUseMirror() {
        val seen = mutableListOf<String>()
        client(seen) { 200 }.newCall(Request.Builder().url(release).head().build()).execute().close()
        assertEquals(listOf("https://ghfast.top/$release"), seen)
    }
}
