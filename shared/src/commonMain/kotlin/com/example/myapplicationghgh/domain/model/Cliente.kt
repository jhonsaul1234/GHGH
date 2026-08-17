package com.example.myapplicationghgh.domain.model

/**
 * Entidad secundaria que representa a un cliente de la bodega.
 * Los clientes pueden tener deudas (fiados), por eso se rastrea saldoDeuda.
 *
 * telefono es nullable porque no siempre se registra.
 * saldoDeuda por defecto es 0.0 (sin deuda).
 */
data class Cliente(
    val id: String,
    val nombre: String,
    val direccion: String,
    val telefono: String? = null,
    val saldoDeuda: Double = 0.0
) {
    /** true si el cliente tiene deuda pendiente. */
    val tieneDeuda: Boolean
        get() = saldoDeuda > 0.0

    /** Representación amigable del saldo para mostrar en pantalla. */
    val resumenDeuda: String
        get() = if (tieneDeuda) "Debe S/ ${"%.2f".format(saldoDeuda)}" else "Sin deuda"
}
