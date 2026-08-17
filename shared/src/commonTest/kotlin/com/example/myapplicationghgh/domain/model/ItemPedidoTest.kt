package com.example.myapplicationghgh.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ItemPedidoTest {

    // ── Test 1: subtotal es cantidad × precioUnitario ─────────────────────────
    @Test
    fun subtotalEsCalculadoCorrectamente() {
        val item = ItemPedido(
            productoId = "p-01",
            nombreProducto = "Leche Gloria 400g",
            cantidad = 3,
            precioUnitario = 4.50
        )
        assertEquals(expected = 13.50, actual = item.subtotal)
    }

    // ── Test 2: item con cantidad y precio positivos es válido ────────────────
    @Test
    fun itemConDatosPositivosEsValido() {
        val item = ItemPedido(
            productoId = "p-02",
            nombreProducto = "Jabón Bolivar",
            cantidad = 5,
            precioUnitario = 1.20
        )
        assertTrue(item.esValido)
    }

    // ── Test 3: item con cantidad 0 NO es válido ──────────────────────────────
    @Test
    fun itemConCantidadCeroNoEsValido() {
        val item = ItemPedido(
            productoId = "p-03",
            nombreProducto = "Azúcar Cartavio 1kg",
            cantidad = 0,
            precioUnitario = 3.80
        )
        assertFalse(item.esValido)
    }

    // ── Test 4: item con precio 0 NO es válido ────────────────────────────────
    @Test
    fun itemConPrecioCeroNoEsValido() {
        val item = ItemPedido(
            productoId = "p-04",
            nombreProducto = "Galleta Soda",
            cantidad = 2,
            precioUnitario = 0.0
        )
        assertFalse(item.esValido)
    }
}
