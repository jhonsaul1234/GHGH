# BodegaApp

## Bitácora

- s1: entorno configurado; proyecto ejecutando en Android y Desktop.
- s2: modelo de dominio (Producto, Categoria) en commonMain con pruebas en verde.


> Gestiona pedidos, clientes y fiados de tu bodega o tienda familiar — sin internet, desde tu celular.

## Problema que resuelve

Muchas bodegas y tiendas familiares del entorno local registran sus ventas, fiados y clientes en cuadernos o de memoria. Esto genera errores al cobrar, pérdida de información y dificultad para saber cuánto se debe o cuánto hay en stock. BodegaApp digitaliza ese proceso de forma sencilla, funcionando incluso sin conexión a internet.

## Público objetivo

Dueños y encargados de bodegas, tiendas de barrio o minimarkets familiares que necesitan registrar ventas y controlar fiados de sus clientes habituales, especialmente en zonas con conectividad limitada.

## Funcionalidades previstas

- F1: Registrar, listar, editar y eliminar productos del catálogo (CRUD de productos)
- F2: Registrar pedidos de clientes con uno o varios productos
- F3: Controlar fiados: registrar deuda y marcar como pagado
- F4: Iniciar sesión con usuario y contraseña (autenticación)
- F5: Trabajar sin conexión y sincronizar datos cuando haya internet (offline-first)
- F6: Escanear código QR/barras del producto para agregarlo rápidamente al pedido

## Entidad principal del CRUD

**Pedido** — atributos tentativos:
- `id: String` — identificador único
- `clienteId: String` — referencia al cliente
- `nombreCliente: String` — nombre del cliente (snapshot)
- `items: List<ItemPedido>` — lista de productos pedidos
- `fecha: String` — fecha del pedido
- `esFiado: Boolean` — indica si se paga después
- `estado: EstadoPedido` — Pendiente / EnPreparacion / Entregado / Cancelado
- `observaciones: String?` — nota adicional opcional

## Capacidad nativa prevista

Cámara / Escáner QR — para leer el código de barras o QR de un producto y agregarlo al pedido sin escribir manualmente. Se implementará en la semana 9.

## Equipo CodeCraft

| Integrante | Código | Rol semana 1 |
|---|---|---|
| [Nombre 1] | [código] | Coordinación |
| [Nombre 2] | [código] | Lógica y datos |
| [Nombre 3] | [código] | UI |
| [Nombre 4] | [código] | QA y documentación |

## Tecnologías

Kotlin Multiplatform · Compose Multiplatform · targets Android y Desktop

(iOS preparado: requiere macOS para compilar)
