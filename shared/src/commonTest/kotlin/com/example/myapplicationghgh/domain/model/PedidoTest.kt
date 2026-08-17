package com.example.myapplicationghgh.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PedidoTest {

    // ── datos de prueba ───────────────────────────────────────────────────────

    private val item1 = ItemPedido(
        productoId = "p-01",
        nombreProducto = "Arroz Costeño 1kg",
        cantidad = 2,
        precioUnitario = 3.50
    )

    private val item2 = ItemPedido(
        productoId = "p-03",
        nombreProducto = "Aceite Primor 1L",
        cantidad = 1,
        precioUnitario = 8.90
    )

    private val pedidoBase = Pedido(
        id = "ped-001",
        clienteId = "c-01",
        nombreCliente = "Juan Quispe",
        items = listOf(item1, item2),
        fecha = "2026-08-17"
    )

    // ── Test 1: total es la suma correcta de todos los subtotales ─────────────
    @Test
    fun totalEsSumaDeSubtotalesDeItems() {
        // item1: 2 × 3.50 = 7.00  |  item2: 1 × 8.90 = 8.90  →  total = 15.90
        assertEquals(expected = 15.90, actual = pedidoBase.total)
    }

    // ── Test 2: pedido con items válidos es válido ────────────────────────────
    @Test
    fun pedidoConItemsValidosEsValido() {
        assertTrue(pedidoBase.esValido)
    }

    // ── Test 3: pedido sin items NO es válido ─────────────────────────────────
    @Test
    fun pedidoSinItemsNoEsValido() {
        val pedidoVacio = pedidoBase.copy(items = emptyList())
        assertFalse(pedidoVacio.esValido)
    }

    // ── Test 4: estado por defecto es Pendiente ───────────────────────────────
    @Test
    fun estadoPorDefectoEsPendiente() {
        assertEquals(expected = EstadoPedido.Pendiente, actual = pedidoBase.estado)
    }

    // ── Test 5: estadoDescripcion refleja estado Entregado con fecha ──────────
    @Test
    fun estadoDescripcionMuestraFechaEnEstadoEntregado() {
        val entregado = pedidoBase.copy(estado = EstadoPedido.Entregado("17/08/2026"))
        assertEquals(expected = "Entregado el 17/08/2026", actual = entregado.estadoDescripcion)
    }

    // ── Test 6: estadoDescripcion refleja estado Cancelado con motivo ─────────
    @Test
    fun estadoDescripcionMuestraMotivoEnEstadoCancelado() {
        val cancelado = pedidoBase.copy(estado = EstadoPedido.Cancelado("Producto agotado"))
        assertEquals(expected = "Cancelado: Producto agotado", actual = cancelado.estadoDescripcion)
    }

    // ── Test 7: cantidadItems devuelve el número correcto de líneas ───────────
    @Test
    fun cantidadItemsDevuelveNumeroDeLineas() {
        assertEquals(expected = 2, actual = pedidoBase.cantidadItems)
    }
}
