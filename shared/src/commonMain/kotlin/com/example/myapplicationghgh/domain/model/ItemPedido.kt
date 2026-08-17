package com.example.myapplicationghgh.domain.model

/**
 * Entidad secundaria: representa una línea dentro de un pedido.
 * Un pedido puede tener muchos items; cada item apunta a un producto
 * y registra la cantidad solicitada y el precio al momento de la venta.
 *
 * precioUnitario se guarda en el item (no se toma del producto en vivo)
 * para preservar el precio histórico aunque el producto cambie de precio.
 */
data class ItemPedido(
    val productoId: String,
    val nombreProducto: String,
    val cantidad: Int,
    val precioUnitario: Double
) {
    /** Subtotal de esta línea: cantidad × precio unitario. */
    val subtotal: Double
        get() = cantidad * precioUnitario

    /** Verifica que el item sea válido (cantidad y precio positivos). */
    val esValido: Boolean
        get() = cantidad > 0 && precioUnitario > 0
}
