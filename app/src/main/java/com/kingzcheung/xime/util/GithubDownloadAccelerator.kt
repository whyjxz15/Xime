package com.kingzcheung.xime.util

import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException

/** Accelerate public GitHub files only; private/signed URLs must never be sent to the mirror. */
object GithubDownloadAccelerator : Interceptor {
    private const val MIRROR = "https://ghfast.top/"
    private val githubFilePath = Regex("^/[^/]+/[^/]+/(?:releases/download/|archive/|blob/|raw/).+")

    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val url = original.url
        val supportedHostAndPath = when (url.host) {
            "raw.githubusercontent.com", "gist.githubusercontent.com" -> true
            "github.com" -> githubFilePath.matches(url.encodedPath)
            else -> false
        }
        if (!supportedHostAndPath || url.scheme != "https" || url.port != 443 ||
            url.username.isNotEmpty() || url.password.isNotEmpty() || url.query != null ||
            original.method !in setOf("GET", "HEAD") ||
            original.header("Authorization") != null || original.header("Cookie") != null ||
            original.header("Proxy-Authorization") != null
        ) {
            return chain.proceed(original)
        }

        val publicUrl = url.newBuilder().fragment(null).build()
        val accelerated = original.newBuilder().url(MIRROR + publicUrl).build()
        try {
            val response = chain.proceed(accelerated)
            if (response.isSuccessful) return response
            response.close()
        } catch (e: IOException) {
            // A failed mirror must not disable the original download.
        }
        return chain.proceed(original)
    }
}
