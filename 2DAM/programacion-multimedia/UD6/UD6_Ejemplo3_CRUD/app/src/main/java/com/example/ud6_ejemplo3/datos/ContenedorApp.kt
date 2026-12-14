package com.example.ud6_ejemplo3.datos

import com.example.ud6_ejemplo3.conexion.DepartamentoServicioApi
import com.example.ud6_ejemplo3.conexion.TrabajadoresServicioApi
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface ContenedorApp {
    val trabajadorRepositorio: TrabajadorRepositorio
}

class TrabajadorContenedorApp : ContenedorApp {
    private val baseUrl = "http://192.168.0.147:3000"

    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val servicioRetrofit: TrabajadoresServicioApi by lazy {
        retrofit.create(TrabajadoresServicioApi::class.java)
    }

    private val servicioRetrofitDepartamento: DepartamentoServicioApi by lazy {
        retrofit.create(DepartamentoServicioApi::class.java)
    }

    override val trabajadorRepositorio: TrabajadorRepositorio by lazy {
        ConexionTrabajadorRepositorio(servicioRetrofit, servicioRetrofitDepartamento)
    }
}