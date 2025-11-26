package com.metered.kotlinpractice.api

import okhttp3.Interceptor
import okhttp3.Response

/**
 * class AuthInterceptor : Interceptor
 *
 * You’re implementing OkHttp’s Interceptor interface.
 *
 * Interceptors let you inspect, modify, or retry network requests/responses globally — before they hit the server or after the response comes back.
 *
 * It’s often used for logging, caching, or adding headers (like Authorization tokens).
 */
class AuthInterceptors : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        var request = chain.request()

        val requestBuilder = request.newBuilder()
        /*.header("Authorization", "Bearer " + Prefs.getStringValue(Prefs.ACCESS_TOKEN))*/

        request = requestBuilder.build()
        return chain.proceed(request)
    }
}