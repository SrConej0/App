package com.example.app.di

import com.example.app.data.api.ApiService
import com.example.app.data.repository.Repository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Módulo de inyección de dependencias
 * Proporciona instancias de las dependencias necesarias para la aplicación
 */
object AppModule {
    
    // URL base de la API de TheMealDB
    private const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
    
    // Cliente HTTP con interceptor de logging
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()
    
    // Instancia de Retrofit
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    // Instancia del servicio de API
    val apiService: ApiService = retrofit.create(ApiService::class.java)
    
    // Instancia del repositorio
    val repository = Repository(apiService)
}