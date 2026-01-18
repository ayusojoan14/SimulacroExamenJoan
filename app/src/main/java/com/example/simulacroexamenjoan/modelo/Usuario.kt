package com.example.simulacroexamenjoan.modelo

import kotlinx.serialization.SerialName

data class Usuario (
    @SerialName("id")
    val id: String="",

    @SerialName("nombre")
    val nombre: String="",

    @SerialName("telefono")
    val telefono: String="",

    @SerialName("mensajes")
    val mensajes: List<Mensaje> = emptyList()

    )