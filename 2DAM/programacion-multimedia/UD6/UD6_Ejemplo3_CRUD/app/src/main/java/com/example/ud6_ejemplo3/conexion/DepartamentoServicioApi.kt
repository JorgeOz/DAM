package com.example.ud6_ejemplo3.conexion

import com.example.ud6_ejemplo3.modelo.Departamento
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface DepartamentoServicioApi {
    @GET("departamento")
    suspend fun obtenerDepartamento(): Departamento

    @PUT("departamento/{id}")
    suspend fun actualizarDepartamento(
        @Path("id") id: String,
        @Body departamento: Departamento
    ): Departamento

}