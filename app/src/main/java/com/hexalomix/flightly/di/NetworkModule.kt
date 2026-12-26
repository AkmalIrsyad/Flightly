package com.hexalomix.flightly.di

import com.hexalomix.flightly.BuildConfig
import com.hexalomix.flightly.data.local.AirportDataSource
import com.hexalomix.flightly.data.remote.FlightApiService
import com.hexalomix.flightly.data.repository.FlightRepositoryImpl
import com.hexalomix.flightly.domain.repository.FlightRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        val apiKeyInterceptor = Interceptor { chain ->
            val originalRequest = chain.request()
            val originalUrl = originalRequest.url
            val urlWithApiKey = originalUrl.newBuilder()
                .addQueryParameter("api_key", BuildConfig.SERP_API_KEY)
                .build()
            val newRequest = originalRequest.newBuilder()
                .url(urlWithApiKey)
                .build()
            chain.proceed(newRequest)
        }
        return OkHttpClient.Builder()
            .addInterceptor(apiKeyInterceptor)
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideFlightApiService(client: OkHttpClient): FlightApiService {
        return Retrofit.Builder()
            .baseUrl("https://serpapi.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FlightApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideFlightRepository(
        apiService: FlightApiService,
        airportDataSource: AirportDataSource
    ): FlightRepository {
        return FlightRepositoryImpl(apiService, airportDataSource)
    }
}
