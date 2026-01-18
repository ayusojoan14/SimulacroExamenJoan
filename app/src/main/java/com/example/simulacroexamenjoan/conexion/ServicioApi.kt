package com.example.simulacroexamenjoan.conexion

import com.example.simulacroexamenjoan.modelo.Usuario
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ServicioApi {



    //Con el get nos da una lista de usuarios
    @GET("usuarios")
    suspend fun obtenerUsuarios(): List<Usuario>


    //Con el post insetamos usuarios
    @POST("usuarios")
    suspend fun insertarUsuario(
        @Body usuario: Usuario
    ): Usuario

    //Conn el put actualizamos el usuarios pero con la ID

    @PUT("usuarios/{id}")
    suspend fun actualizarUsuario(
        @Path("id") id : String,
        @Body usuario: Usuario
    ): Usuario


    //Aqui eliminamos el usuarion pero insertando la id
    @DELETE("usuario/{id}")
    suspend fun elimiarUsuario(
        @Path("id")id: String,
    ): Usuario
}