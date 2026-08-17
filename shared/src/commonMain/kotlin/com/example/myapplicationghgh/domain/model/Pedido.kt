package com.example.myapplicationghgh.domain.model

/**
 * Entidad principal del CRUD — el Pedido.
 * Agrupa al cliente, la lista de items y el estado actual del pedido.
 *
 * items es una lista inmutable: para modificarla se usa copy() con una nueva lista,
 * respetando el principio de inmutabilidad.
 *
 * esFiado indica si el cliente pagará después (deuda/fiado).
 * estado por defecto es Pendiente al crear el pedido.
 * fecha es String por simplicidad (en la Unidad II se migrará a kotlinx-datetime).
 */
data class Pedido(
    val id: String,
    val clienteId: String,
    val nombreCliente: String,
    val items: List<ItemPedido>,
    val fecha: String,
    val esFiado: Boolean = false,
    val estado: EstadoPedido = EstadoPedido.Pendiente,
    val observaciones: String? = null
) {
    /** Total del pedido: suma de todos los subtotales de los items. */
    val total: Double
        get() = items.sumOf { it.subtotal }

    /** true si el pedido tiene al menos un item válido. */
    val esValido: Boolean
        get() = items.isNotEmpty() && items.all { it.esValido }

    /** Cantidad total de productos distintos en el pedido. */
    val cantidadItems: Int
        get() = items.size

    /** Texto descriptivo del estado para mostrar en la UI. */
    val estadoDescripcion: String
        get() = when (val e = estado) {
            is EstadoPedido.Pendiente      -> "Pendiente"
            is EstadoPedido.EnPreparacion  -> "En preparación"
            is EstadoPedido.Entregado      -> "Entregado el ${e.fechaEntrega}"
            is EstadoPedido.Cancelado      -> "Cancelado: ${e.motivo}"
        }
}
