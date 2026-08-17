# Actas del equipo CodeCraft

## Acta 1 — Semana 1 — 11 de agosto de 2026

**Asistentes:** [Nombre 1], [Nombre 2], [Nombre 3], [Nombre 4]

**Acuerdos:**

1. Idea elegida: **BodegaApp** — porque resuelve un problema real y cotidiano de las tiendas y bodegas familiares del entorno local, tiene una entidad principal clara (Pedido), requiere autenticación, funciona offline y tiene alcance realista de 4 a 6 pantallas.

2. Ideas descartadas:
   - *Red social estudiantil* — excede el alcance de un semestre (demasiadas entidades y funciones).
   - *Marketplace multi-tienda* — requiere pasarela de pagos y lógica compleja fuera del alcance.
   - *App de noticias* — no tiene CRUD propio ni autenticación relevante.
   - *Calculadora de propinas* — demasiado simple, no justifica un semestre de desarrollo.

3. Roles de la semana 1:

   | Integrante | Rol |
   |---|---|
   | [Nombre 1] | Coordinación |
   | [Nombre 2] | Lógica y datos |
   | [Nombre 3] | UI |
   | [Nombre 4] | QA y documentación |

4. Horario fijo de reunión semanal: **martes y jueves a las 19:00 horas** (canal de Discord del equipo).

**Compromisos individuales de la semana:**

- [Nombre 1]: Convocar las reuniones, moderar la lluvia de ideas, redactar el acta y realizar la entrega final en la plataforma del curso.
- [Nombre 2]: Liderar la definición de la entidad principal del CRUD (Pedido) y el borrador de funcionalidades técnicas de la propuesta.
- [Nombre 3]: Liderar la descripción del público objetivo y el borrador de las pantallas principales que tendrá la app.
- [Nombre 4]: Configurar el repositorio en GitHub, verificar el checklist de viabilidad, cuidar la redacción del README y del cuadro comparativo.

---

### Checklist de viabilidad — BodegaApp

| Criterio | Tipo | ¿Cumple? |
|---|---|---|
| Tiene una entidad principal clara para el CRUD (Pedido: crear, listar, editar, eliminar) | Obligatorio | ✅ Sí |
| Requiere usuarios que inician sesión (autenticación JWT en Unidad II) | Obligatorio | ✅ Sí |
| Tiene sentido usarla SIN conexión a internet (offline-first es requisito del producto final) | Obligatorio | ✅ Sí |
| El alcance es realista: entre 4 y 6 pantallas principales, 1 o 2 entidades secundarias | Obligatorio | ✅ Sí |
| Existe al menos un usuario real con quien validar | Recomendado | ✅ Sí — dueño de bodega familiar |
| Alguna capacidad nativa le aporta valor (cámara/QR) | Recomendado | ✅ Sí — escáner QR de productos |

**Resultado:** la idea cumple todos los criterios obligatorios y ambos recomendados. ✅ Aprobada.
