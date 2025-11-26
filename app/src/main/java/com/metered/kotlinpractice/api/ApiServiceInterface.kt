package com.metered.kotlinpractice.api

import com.metered.kotlinpractice.ui.Bank.model.BankDetails
import com.metered.kotlinpractice.ui.Bank.model.BankUiState
import com.metered.kotlinpractice.utils.JUUConstants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

/*interface ApiServiceInterface {
    @GET(JUUConstants.GET_BANK_DETAILS)
    suspend fun getBankDetails(): BankDetails


    companion object Factory {
        fun getRetrofitDriver(token: String): ApiServiceInterface {
            val httpClient = OkHttpClient.Builder()
            httpClient.addInterceptor { chain ->
                val original = chain.request()
                val builder = original.newBuilder()
                    // .addHeader("Content-Type", "application/json")
                    .addHeader("Authorization", "Bearer $token")//x-access-token
                    .method(original.method, original.body)
                chain.proceed(builder.build())
            }.addInterceptor(logsInterceptor())
                .readTimeout(60, TimeUnit.SECONDS)
                .connectTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)

            // val rxAdapter = RxJavaCallAdapterFactory.createWithScheduler(Schedulers.io())

            return Retrofit.Builder()
                .client(httpClient.build())
                .baseUrl("https://gbfs.citibikenyc.com")
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .addConverterFactory(GsonConverterFactory.create())
                .build().create(ApiServiceInterface::class.java)
        }
        private fun logsInterceptor(): HttpLoggingInterceptor {
            val logInterceptor = HttpLoggingInterceptor()

            logInterceptor.level = HttpLoggingInterceptor.Level.BODY

            return logInterceptor
        }

    }
}*/

interface ApiServiceInterface {

    @GET(JUUConstants.GET_BANK_DETAILS)
    suspend fun getBankDetails(): Response<BankDetails>

    companion object {
        fun getRetrofitDriver(token: String): ApiServiceInterface {
            val client = OkHttpClient.Builder()
                .addInterceptor { chain ->
                    val request = chain.request().newBuilder()
                        .addHeader("Authorization", "Bearer $token")
                        .build()
                    chain.proceed(request)
                }
                .build()

            return Retrofit.Builder()
                .baseUrl("https://gbfs.citibikenyc.com/gbfs/en/") // ✅ use working API base
//                .baseUrl("https://gbfs.citibikenyc.com/") // ✅ use working API base
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build()
                .create(ApiServiceInterface::class.java)
        }
    }
}
