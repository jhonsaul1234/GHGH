package com.example.myapplicationghgh

import com.example.myapplicationghgh.domain.model.Categoria
import com.example.myapplicationghgh.domain.model.Producto

// ============================================================
// Actividad 2.2 — Tipos de datos y variables
// ============================================================
fun actividad22() {
    println("======================================")
    println("ACTIVIDAD 2.2 — Tipos de datos")
    println("======================================")

    // --- Tipo explícito: yo declaro el tipo ---
    val nombreProducto: String = "Trucha frita"
    val precioUnitario: Double = 24.50
    val stockDisponible: Int = 12
    val estaActivo: Boolean = true
    val inicial: Char = 'T'

    // --- Tipo inferido: Kotlin lo deduce del valor ---
    val categoria = "Platos de fondo"   // String
    val descuento = 0.15                 // Double
    val vendidosHoy = 7                  // Int

    println("Producto: $nombreProducto")
    println("Precio: S/ $precioUnitario")
    println("Stock: $stockDisponible unidades")
    println("Activo: $estaActivo | Inicial: $inicial")
    println("Categoria: $categoria | Descuento: $descuento")
    println("Total del dia: ${precioUnitario * vendidosHoy}")
}

// ============================================================
// Actividad 2.3 — val vs var
// ============================================================
fun actividad23() {
    println("\n======================================")
    println("ACTIVIDAD 2.3 — val vs var")
    println("======================================")

    val iva = 0.18
    // iva = 0.21   // <- descomente esta línea para ver: Val cannot be reassigned

    var contador = 0
    contador = contador + 1
    contador += 1
    println("IVA (val, no cambia): $iva")
    println("Contador (var, cambia): $contador")
}

// ============================================================
// Actividad 2.4 — Null-safety
// ============================================================
fun actividad24() {
    println("\n======================================")
    println("ACTIVIDAD 2.4 — Null-safety")
    println("======================================")

    val descripcion: String? = null
    val notaCliente: String? = "Sin ají, por favor"

    // ?. llamada segura: si es null, toda la expresión es null
    println(descripcion?.length)      // imprime null
    println(notaCliente?.length)      // imprime 17

    // ?: operador Elvis: valor por defecto cuando hay null
    val textoMostrado = descripcion ?: "Sin descripción"
    println(textoMostrado)

    // Combinación frecuente en la UI
    val largo = descripcion?.length ?: 0
    println("Largo seguro: $largo")
}

// ============================================================
// Actividad 3.1 — Crear y recorrer listas
// ============================================================
fun actividad31() {
    println("\n======================================")
    println("ACTIVIDAD 3.1 — Listas inmutables")
    println("======================================")

    val categorias = listOf("Entradas", "Platos de fondo", "Bebidas", "Postres")

    println("Cantidad de categorias: ${categorias.size}")
    println("La primera es: ${categorias[0]}")
    println("La ultima es: ${categorias[categorias.size - 1]}")

    // Recorrer con for
    for (categoria in categorias) {
        println("- $categoria")
    }

    // Recorrer con índice
    categorias.forEachIndexed { indice, valor ->
        println("$indice -> $valor")
    }
}

// ============================================================
// Actividad 3.2 — Error de índice y versión segura
// ============================================================
fun actividad32() {
    println("\n======================================")
    println("ACTIVIDAD 3.2 — Error de índice")
    println("======================================")

    val categorias = listOf("Entradas", "Platos de fondo", "Bebidas", "Postres")

    // println(categorias[10])  // <- IndexOutOfBoundsException si se descomenta

    println(categorias.getOrNull(10))   // imprime null en lugar de fallar
    println(categorias.firstOrNull())   // el primero, o null si la lista está vacía
}

// ============================================================
// Actividad 3.3 — Lista mutable
// ============================================================
fun actividad33() {
    println("\n======================================")
    println("ACTIVIDAD 3.3 — Lista mutable")
    println("======================================")

    val carrito = mutableListOf<String>()

    carrito.add("Trucha frita")
    carrito.add("Chicha morada")
    carrito.add("Mazamorra")
    println("Carrito: $carrito")

    carrito.remove("Chicha morada")
    println("Despues de quitar: $carrito")
    println("Esta vacio: ${carrito.isEmpty()}")
}

// ============================================================
// Actividad 3.4 — Las seis operaciones esenciales
// ============================================================
fun actividad34() {
    println("\n======================================")
    println("ACTIVIDAD 3.4 — Seis operaciones")
    println("======================================")

    val precios = listOf(24.50, 8.00, 9.00, 15.50, 28.00, 4.50)
    val platos = listOf("Trucha", "Chicha", "Mazamorra", "Chairo", "Lomo", "Emoliente")

    // filter: se queda con los que cumplen la condición
    println(precios.filter { it > 10.0 })

    // map: transforma cada elemento
    println(platos.map { it.uppercase() })

    // sumOf: suma un valor calculado de cada elemento
    println("Total: ${precios.sumOf { it }}")

    // find: el primero que cumple, o null
    println(platos.find { it.startsWith("M") })

    // sortedBy / sortedDescending
    println(precios.sortedDescending())

    // count y average
    println("Caros: ${precios.count { it > 20 }}")
    println("Promedio: ${precios.average()}")
}

// ============================================================
// Actividad 7 — Instanciar Producto y reporte
// ============================================================
fun actividad7() {
    println("\n======================================")
    println("ACTIVIDAD 7 — Instanciar Producto")
    println("======================================")

    // FORMA 1 — Posicional
    val trucha = Producto("p-01", "Trucha frita", 24.50, Categoria.PLATO_FONDO)

    // FORMA 2 — Con nombres (RECOMENDADA)
    val chicha = Producto(
        nombre = "Chicha morada",
        id = "p-04",
        precio = 8.00,
        categoria = Categoria.BEBIDA
    )

    // FORMA 3 — Aprovechando todos los parámetros
    val chairo = Producto(
        id = "p-02",
        nombre = "Chairo paceño",
        precio = 15.50,
        categoria = Categoria.ENTRADA,
        descripcion = "Sopa tradicional con chuño, carne y verduras",
        disponible = true
    )

    // FORMA 4 — Un producto agotado, para probar las reglas
    val emoliente = Producto(
        id = "p-05",
        nombre = "Emoliente",
        precio = 4.50,
        categoria = Categoria.BEBIDA,
        disponible = false
    )

    val catalogo = listOf(trucha, chicha, chairo, emoliente)

    println("=== CATALOGO (${catalogo.size} productos) ===")
    catalogo.forEach { producto ->
        println(producto)
    }

    // 7.3 — Reporte
    println()
    println("=== REPORTE ===")
    catalogo.forEach { p ->
        val estado = if (p.sePuedePedir) "DISPONIBLE" else "AGOTADO"
        println("[$estado] ${p.nombre} - ${p.precioFormateado}")
        println("         ${p.descripcionCorta}")
    }

    println()
    println("Pedibles: ${catalogo.count { it.sePuedePedir }}")
    println("Suma de precios: ${catalogo.sumOf { it.precio }}")
    println("Mas caro: ${catalogo.maxByOrNull { it.precio }?.nombre}")
    println("Solo bebidas: ${catalogo.filter { it.categoria == Categoria.BEBIDA }.map { it.nombre }}")
    println("Por categoria: ${catalogo.groupBy { it.categoria }.mapValues { it.value.size }}")

    // Actividad 8 — copy(), igualdad y desestructuración
    println()
    println("=== COPY E IGUALDAD ===")

    val truchaEnOferta = trucha.copy(precio = 19.90)
    println("Original: ${trucha.precio}")           // 24.5, intacto
    println("En oferta: ${truchaEnOferta.precio}")  // 19.9

    val copiaExacta = trucha.copy()
    println("Son iguales: ${trucha == copiaExacta}")  // true

    // Desestructuración
    val (identificador, nombreProd, precioProd) = trucha
    println("$identificador | $nombreProd | S/ $precioProd")
}

// ============================================================
// MAIN — ejecuta todas las actividades en orden
// ============================================================
fun main() {
    actividad22()
    actividad23()
    actividad24()
    actividad31()
    actividad32()
    actividad33()
    actividad34()
    actividad7()
}
