package com.example.simulacroexamenjoan.ui

import android.service.autofill.UserData
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simulacroexamenjoan.datos.UsuarioRepositorio
import com.example.simulacroexamenjoan.modelo.Mensaje
import com.example.simulacroexamenjoan.modelo.Usuario
import kotlinx.coroutines.launch
import okio.IOException


//Hay que hacee un exito con todos las funciones del CRUD
sealed interface UsuarioUIState{
    data class ObtenerExito(val usuario: List<Usuario>) : UsuarioUIState

    data class CrearExito(val usuario: Usuario) : UsuarioUIState

    data class ActualizarExito(val usuario: Usuario) :  UsuarioUIState

    data class EliminarExito(val id : String ) : UsuarioUIState

    object Error: UsuarioUIState

    object Cargando: UsuarioUIState

}

class UsuarioViewModel(
    private val usuarioRepositorio: UsuarioRepositorio
): ViewModel(){
    var usuarioUIState: UsuarioUIState by mutableStateOf(UsuarioUIState.Cargando)


    var usuarioPulsado: Usuario by mutableStateOf(
        Usuario (id = "", nombre = "", telefono = "")
    )
        private set
    init {
        obtenerUsuarios()
    }

    //FUNCION DE ACTUALIZAR
    fun actualizarUsuario(usuario: Usuario){
        usuarioPulsado = usuario
    }



    //FUNCION DE OBTENER
    fun obtenerUsuarios(){
        viewModelScope.launch {
            usuarioUIState = UsuarioUIState.Cargando
            usuarioUIState = try {
                val listarusuarios = usuarioRepositorio.obtenerUsuario()
                UsuarioUIState.ObtenerExito(listarusuarios)
            }catch (e : IOException){
                UsuarioUIState.Error
            }
        }
    }


    //FUNCION DE INSERTAR USUARIO
    fun insertarUsuario(usuario: Usuario){
        viewModelScope.launch {
            usuarioUIState = UsuarioUIState.Cargando
            usuarioUIState = try {
                val usuarioInsertado = usuarioRepositorio.insertarUsuario(usuario)
                obtenerUsuarios() //REFRESCA LA LISTA
                UsuarioUIState.CrearExito(usuarioInsertado)
            }catch (e : IOException){
                UsuarioUIState.Error
            }catch (e : IOException){
                UsuarioUIState.Error
            }
        }
    }


    fun enviarMensaje(texto: String){
        viewModelScope.launch {
            try {
                val nuevoMensaje = usuarioPulsado.mensajes + Mensaje(
                    enviado = true,
                    mensaje = texto
                )

                val usuarioActualizado = usuarioPulsado.copy(
                    mensajes = nuevoMensaje
                )

                val resultado = usuarioRepositorio.actualizarUsuario(
                    usuarioActualizado.id,
                    usuarioActualizado
                )

            }
        }
    }


}