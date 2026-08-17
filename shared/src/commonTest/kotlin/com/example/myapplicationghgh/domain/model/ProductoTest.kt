package com.example.myapplicationghgh.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ProductoTest {

    // ── datos de prueba reutilizables ──────────────────────────────────────────

    private val productoCompleto = Producto(
        id = "p-01",
        nombre = "Arroz Costeño 1kg",
        precio = 3.50,
        categoria = Categoria.ABARROTES,
        stock = 20,
        descripcion = "Arroz extra largo de primera calidad"
    )

    private val productoSinDescripcion = Producto(
        id = "p-02",
        nombre = "Inca Kola 600ml",
        precio = 2.00,
        categoria = Categoria.BEBIDAS,
        stock = 0          // sin stock → no se puede vender
    )

    // ── Test 1: descripcionCorta devuelve la descripción cuando existe ─────────
    @Test
    fun descripcionCortaDevuelveDescripcionCuandoExiste() {
        assertEquals(
            expected = "Arroz extra largo de primera calidad",
            actual = productoCompleto.descripcionCorta
        )
    }

    // ── Test 2: descripcionCorta devuelve texto por defecto cuando es null ─────
    @Test
    fun descripcionCortaDevuelveTextoDefectoCuandoEsNull() {
        assertEquals(
            expected = "Sin descripción",
            actual = productoSinDescripcion.descripcionCorta
        )
    }

    // ── Test 3: sePuedeVender es true cuando stock > 0, precio > 0 y disponible ─
    @Test
    fun sePuedeVenderEsTrueCuandoProductoDisponibleConStock() {
        assertTrue(productoCompleto.sePuedeVender)
    }

    // ── Test 4: sePuedeVender es false cuando stock es 0 ──────────────────────
    @Test
    fun sePuedeVenderEsFalseCuandoStockEsCero() {
        assertFalse(productoSinDescripcion.sePuedeVender)
    }

    // ── Test 5: sePuedeVender es false cuando disponible = false ──────────────
    @Test
    fun sePuedeVenderEsFalseCuandoNoDisponible() {
        val agotado = productoCompleto.copy(disponible = false)
        assertFalse(agotado.sePuedeVender)
    }

    // ── Test 6: copy() no modifica el objeto original ────────────────────────
    @Test
    fun copyNoCambiaElOriginal() {
        val enOferta = productoCompleto.copy(precio = 2.99)
        assertEquals(expected = 3.50, actual = productoCompleto.precio)
        assertEquals(expected = 2.99, actual = enOferta.precio)
    }

    // ── Test 7: data class equals compara por contenido ──────────────────────
    @Test
    fun dosProductosConMismosDatosSonIguales() {
        val copia = productoCompleto.copy()
        assertEquals(expected = productoCompleto, actual = copia)
    }
}
