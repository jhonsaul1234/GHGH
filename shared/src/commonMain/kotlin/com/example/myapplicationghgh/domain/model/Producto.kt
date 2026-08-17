package com.example.myapplicationghgh.domain.model

/**
 * Entidad principal del CRUD.
 * Representa un producto disponible en la tienda/bodega.
 *
 * Propiedades obligatorias: id, nombre, precio, categoria, stock.
 * Propiedades opcionales: descripcion (puede no existir), disponible (por defecto true).
 * Propiedades calculadas: descripcionCorta, sePuedeVender — no se almacenan, se recalculan al leerlas.
 */
data class Producto(
    val id: String,
    val nombre: String,
    val precio: Double,
    val categoria: Categoria,
    val stock: Int,
    val descripcion: String? = null,
    val disponible: Boolean = true
) {
    /** Devuelve la descripción o un texto por defecto si es null. */
    val descripcionCorta: String
        get() = descripcion ?: "Sin descripción"

    /** Un producto se puede vender solo si está disponible, tiene stock > 0 y precio > 0. */
    val sePuedeVender: Boolean
        get() = disponible && stock > 0 && precio > 0
}
