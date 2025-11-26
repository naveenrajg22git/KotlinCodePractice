package com.metered.kotlinpractice.dependencyinjection.module

import android.app.Application
import com.metered.kotlinpractice.api.AuthInterceptors
import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module // Tells Dagger how to create objects	Use with @Provides
/**
 * This line defines a Dagger Module class that takes an Application instance as a constructor parameter.
 * So: ApplicationModule → a Dagger module (usually annotated with @Module)
 * application: Application → the Android Application context, passed in so you can provide it to other dependencies that need it
 */
class ApplicationModule(val application: Application) {


    private val CONNECTION_TIMEOUT: Long = 60
    private val READ_TIMEOUT: Long = 60
    private val WRITE_TIMEOUT: Long = 60

    @Provides //Manually tell how to construct a type	Return Retrofit/Room instances
    @Singleton //Keeps a single instance (like a global object)	Retrofit, Database

    fun provideOkHttpClient(
        logging: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor(AuthInterceptors())
            .connectTimeout(CONNECTION_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS).build()

    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        @Suppress("NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
        return Retrofit.Builder()
            .baseUrl("BuildConfig.ENDPOINT_BASE_URL)") // Build Variant
            .addConverterFactory(GsonConverterFactory.create())//com.squareup.retrofit2:converter-gson:2.9.0
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())//com.squareup.retrofit2:adapter-rxjava2:2.9.0
            .client(okHttpClient)
            .build()

    }
}