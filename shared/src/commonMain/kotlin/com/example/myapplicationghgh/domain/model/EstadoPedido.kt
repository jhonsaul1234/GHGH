package com.example.myapplicationghgh.domain.model

/**
 * Estados posibles de un pedido, modelados con sealed interface.
 *
 * Se elige sealed interface (no enum) porque cada estado puede
 * llevar datos propios: Entregado guarda la fecha, Cancelado guarda el motivo.
 *
 * Ventaja: el compilador exige cubrir todos los casos en un bloque when,
 * por lo que si se agrega un estado nuevo el IDE señala cada lugar a actualizar.
 */
sealed interface EstadoPedido {

    /** El pedido fue registrado pero aún no se procesa. */
    data object Pendiente : EstadoPedido

    /** El pedido está siendo preparado en la tienda. */
    data object EnPreparacion : EstadoPedido

    /** El pedido fue entregado al cliente. Guarda la fecha de entrega. */
    data class Entregado(val fechaEntrega: String) : EstadoPedido

    /** El pedido fue cancelado. Guarda el motivo de la cancelación. */
    data class Cancelado(val motivo: String) : EstadoPedido
}
