package com.example.simulacroexamenjoan.modelo

import kotlinx.serialization.SerialName

data class Mensaje (
  @SerialName("enviado")
  val enviado: Boolean,
  @SerialName("mensaje")
  val mensaje: String
)