package com.example.simulacroexamenjoan.datos

import com.example.simulacroexamenjoan.conexion.ServicioApi
import com.example.simulacroexamenjoan.modelo.Usuario

interface UsuarioRepositorio{
    suspend fun obtenerUsuario(): List<Usuario>

    suspend fun insertarUsuario(usuario: Usuario): Usuario

    suspend fun actualizarUsuario(id: String, usuario: Usuario): Usuario

    suspend fun elimiarUsuario(id: String): Usuario
}

class ConexionUsuarioRepositorio(
    private val usuarioServicioApi: ServicioApi
) : UsuarioRepositorio{
    override suspend fun obtenerUsuario()= usuarioServicioApi.obtenerUsuarios()

    override suspend fun insertarUsuario(usuario: Usuario)= usuarioServicioApi.insertarUsuario(usuario)

    override suspend fun actualizarUsuario(id: String, usuario: Usuario) = usuarioServicioApi.actualizarUsuario(id,usuario)

    override suspend fun elimiarUsuario(id: String) = usuarioServicioApi.elimiarUsuario(id)
}

