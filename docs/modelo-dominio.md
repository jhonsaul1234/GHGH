# Modelo del Dominio — App Gestión de Pedidos de Bodega

## 1. Contexto del problema

Muchas bodegas y tiendas familiares del entorno local no tienen forma de registrar sus pedidos, fiados y clientes. Llevan todo en cuadernos o de memoria, lo que genera errores, pérdidas y dificultad para cobrar deudas. Esta app resuelve eso permitiendo registrar pedidos, clientes y productos, funcionando incluso sin conexión a internet.

---

## 2. Entidades del dominio

### 2.1 Entidad principal — `Pedido`

Archivo: `domain/model/Pedido.kt`

| Propiedad        | Tipo                  | Decisión de diseño                                                                 |
|------------------|-----------------------|------------------------------------------------------------------------------------|
| `id`             | `String`              | Identificador único. En la Unidad II se generará con UUID.                         |
| `clienteId`      | `String`              | Referencia al cliente (relación por ID, no por objeto embebido).                   |
| `nombreCliente`  | `String`              | Se desnormaliza para mostrar sin consulta extra (patrón snapshot).                 |
| `items`          | `List<ItemPedido>`    | Lista inmutable. Para modificar se usa `copy()` con nueva lista.                   |
| `fecha`          | `String`              | String por simplicidad. Se migrará a `kotlinx-datetime` en Unidad II.              |
| `esFiado`        | `Boolean`             | Indica si el cliente pagará después. Por defecto `false`.                          |
| `estado`         | `EstadoPedido`        | Sealed interface para estados con datos propios. Por defecto `Pendiente`.          |
| `observaciones`  | `String?`             | Nullable: puede no haber nota adicional.                                           |

**Propiedades calculadas:**
- `total` → suma de todos los subtotales de los items.
- `esValido` → verifica que haya items y que todos sean válidos.
- `cantidadItems` → número de líneas del pedido.
- `estadoDescripcion` → texto legible del estado actual.

---

### 2.2 Entidad secundaria — `Producto`

Archivo: `domain/model/Producto.kt`

| Propiedad      | Tipo        | Decisión de diseño                                                              |
|----------------|-------------|---------------------------------------------------------------------------------|
| `id`           | `String`    | Clave única del producto.                                                       |
| `nombre`       | `String`    | Obligatorio siempre.                                                            |
| `precio`       | `Double`    | `Double` por simplicidad en clase. En producción se usará `BigDecimal`.         |
| `categoria`    | `Categoria` | Enum de opciones fijas.                                                         |
| `stock`        | `Int`       | Cantidad disponible en tienda.                                                  |
| `descripcion`  | `String?`   | Nullable: no todos los productos tienen descripción detallada.                  |
| `disponible`   | `Boolean`   | Por defecto `true`. Permite ocultar productos sin eliminarlos.                  |

**Propiedades calculadas:**
- `descripcionCorta` → devuelve descripción o `"Sin descripción"` si es null (operador Elvis `?:`).
- `sePuedeVender` → `true` solo si disponible, stock > 0 y precio > 0.

---

### 2.3 Entidad secundaria — `Cliente`

Archivo: `domain/model/Cliente.kt`

| Propiedad     | Tipo      | Decisión de diseño                                       |
|---------------|-----------|----------------------------------------------------------|
| `id`          | `String`  | Clave única.                                             |
| `nombre`      | `String`  | Obligatorio.                                             |
| `direccion`   | `String`  | Obligatorio para localizar al cliente.                   |
| `telefono`    | `String?` | Nullable: no siempre se tiene el número.                 |
| `saldoDeuda`  | `Double`  | Monto de fiado acumulado. Por defecto `0.0`.             |

**Propiedades calculadas:**
- `tieneDeuda` → `true` si `saldoDeuda > 0`.
- `resumenDeuda` → texto formateado para mostrar en pantalla.

---

### 2.4 Entidad secundaria — `ItemPedido`

Archivo: `domain/model/ItemPedido.kt`

| Propiedad         | Tipo      | Decisión de diseño                                                                    |
|-------------------|-----------|---------------------------------------------------------------------------------------|
| `productoId`      | `String`  | Referencia al producto.                                                               |
| `nombreProducto`  | `String`  | Desnormalizado (snapshot) para preservar el nombre histórico.                         |
| `cantidad`        | `Int`     | Cuántas unidades se piden.                                                            |
| `precioUnitario`  | `Double`  | Se guarda al momento de la venta para preservar el precio histórico.                  |

**Propiedades calculadas:**
- `subtotal` → `cantidad × precioUnitario`.
- `esValido` → `cantidad > 0 && precioUnitario > 0`.

---

## 3. Tipos de opciones cerradas

### 3.1 `enum class Categoria`

Archivo: `domain/model/Categoria.kt`

Se eligió `enum` porque las categorías son un conjunto fijo y no necesitan llevar datos propios. Valores: `ABARROTES`, `BEBIDAS`, `LACTEOS`, `LIMPIEZA`, `SNACKS`, `OTROS`.

### 3.2 `sealed interface EstadoPedido`

Archivo: `domain/model/EstadoPedido.kt`

Se eligió `sealed interface` (no `enum`) porque algunos estados necesitan llevar datos propios:

| Estado          | Tipo          | Dato extra                              |
|-----------------|---------------|-----------------------------------------|
| `Pendiente`     | `data object` | —                                       |
| `EnPreparacion` | `data object` | —                                       |
| `Entregado`     | `data class`  | `fechaEntrega: String`                  |
| `Cancelado`     | `data class`  | `motivo: String`                        |

**Ventaja:** el compilador obliga a cubrir todos los casos en un bloque `when`. Al agregar un nuevo estado, el IDE señala cada lugar del código que debe actualizarse.

---

## 4. Principios aplicados

| Principio            | Aplicación concreta                                                                 |
|----------------------|-------------------------------------------------------------------------------------|
| **Inmutabilidad**    | Todas las propiedades son `val`. Para modificar se usa `copy()`.                    |
| **Null-safety**      | Solo `descripcion`, `telefono` y `observaciones` son nullable; el resto garantizado.|
| **Datos calculados** | `total`, `subtotal`, `sePuedeVender`, etc. son propiedades calculadas, no almacenadas.|
| **Un concepto / un archivo** | Cada entidad tiene su propio archivo `.kt`.                               |
| **commonMain puro**  | Ningún import comienza con `android.` o `java.`; compila en cualquier plataforma.  |

---

## 5. Estructura de archivos

```
shared/src/
├── commonMain/kotlin/com/example/myapplicationghgh/
│   └── domain/
│       └── model/
│           ├── Categoria.kt
│           ├── Producto.kt
│           ├── Cliente.kt
│           ├── ItemPedido.kt
│           ├── EstadoPedido.kt
│           └── Pedido.kt
└── commonTest/kotlin/com/example/myapplicationghgh/
    └── domain/
        └── model/
            ├── ProductoTest.kt   (7 tests)
            ├── PedidoTest.kt     (7 tests)
            ├── ClienteTest.kt    (5 tests)
            └── ItemPedidoTest.kt (4 tests)
```

---

## 6. Diagrama de relaciones

```
Pedido ──────────────── Cliente  (clienteId → Cliente.id)
  │
  └── List<ItemPedido> (productoId → Producto.id)
         │
         └── precioUnitario: snapshot del precio al vender

Pedido.estado → EstadoPedido (sealed)
Producto.categoria → Categoria (enum)
```

---

*Nota: este documento se actualiza cada semana conforme avance el proyecto.*
