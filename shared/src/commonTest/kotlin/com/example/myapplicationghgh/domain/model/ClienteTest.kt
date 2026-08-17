package com.example.myapplicationghgh.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ClienteTest {

    // ── Test 1: cliente sin deuda → tieneDeuda es false ───────────────────────
    @Test
    fun clienteSinDeudaTieneDeudaEsFalse() {
        val cliente = Cliente(
            id = "c-01",
            nombre = "María Ccama",
            direccion = "Jr. Puno 123"
        )
        assertFalse(cliente.tieneDeuda)
    }

    // ── Test 2: cliente con deuda → tieneDeuda es true ────────────────────────
    @Test
    fun clienteConDeudaTieneDeudaEsTrue() {
        val cliente = Cliente(
            id = "c-02",
            nombre = "Pedro Mamani",
            direccion = "Av. Ejército 456",
            saldoDeuda = 35.50
        )
        assertTrue(cliente.tieneDeuda)
    }

    // ── Test 3: resumenDeuda muestra monto cuando hay deuda ───────────────────
    @Test
    fun resumenDeudaMuestraMontoConDeuda() {
        val cliente = Cliente(
            id = "c-03",
            nombre = "Ana Flores",
            direccion = "Jr. Lima 789",
            saldoDeuda = 12.00
        )
        assertEquals(expected = "Debe S/ 12.00", actual = cliente.resumenDeuda)
    }

    // ── Test 4: resumenDeuda muestra "Sin deuda" cuando saldo es 0 ────────────
    @Test
    fun resumenDeudaMuestraSinDeudaCuandoSaldoCero() {
        val cliente = Cliente(
            id = "c-04",
            nombre = "Luis Ticona",
            direccion = "Calle Real 10"
        )
        assertEquals(expected = "Sin deuda", actual = cliente.resumenDeuda)
    }

    // ── Test 5: telefono nullable, por defecto es null ────────────────────────
    @Test
    fun telefonoPorDefectoEsNull() {
        val cliente = Cliente(
            id = "c-05",
            nombre = "Rosa Apaza",
            direccion = "Pasaje Sol 5"
        )
        assertEquals(expected = null, actual = cliente.telefono)
    }
}
