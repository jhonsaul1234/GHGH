# Comparativa de Frameworks de Desarrollo Móvil Multiplataforma

**Curso:** Desarrollo de Aplicaciones Móviles — Semestre 2026-II
**Equipo:** CodeCraft
**Docente:** Ing. Noé Wilber Tipo Mamani

---

## Tabla comparativa

| Dimensión | Kotlin Multiplatform (KMP) | Flutter | React Native |
|---|---|---|---|
| **1. Lenguaje y curva de aprendizaje** | Kotlin — lenguaje moderno con null-safety, corrutinas y tipado estático. Curva moderada para quienes ya conocen Java/Android. Para nuevos desarrolladores requiere aprender Kotlin antes del framework (JetBrains, 2025a). | Dart — lenguaje creado por Google específicamente para Flutter. Sintaxis similar a Java/JavaScript. Curva baja a media; Dart es sencillo pero poco usado fuera de Flutter (Google, 2025). | JavaScript / TypeScript — lenguaje ampliamente conocido. Curva muy baja para desarrolladores web. Sin embargo, el puente JS-nativo puede generar confusión en depuración (Meta, 2025). |
| **2. Estrategia de UI** | UI compartida opcional con Compose Multiplatform, o UI nativa por plataforma. El equipo decide cuánto compartir. Máxima flexibilidad (JetBrains, 2025a). | Motor de renderizado propio (Skia/Impeller). Los widgets se dibujan píxel a píxel, idénticos en todas las plataformas. No usa componentes nativos del SO (Google, 2025). | Componentes nativos del sistema operativo. El código JS se traduce a vistas nativas de Android/iOS. La apariencia sigue las guías de cada plataforma (Meta, 2025). |
| **3. Qué se comparte y qué no** | Se comparte la lógica de negocio (dominio, datos, repositorios) en `commonMain`. La UI puede ser compartida con Compose Multiplatform o implementarse de forma nativa por plataforma. iOS requiere Xcode para compilar (JetBrains, 2025a). | Se comparte absolutamente todo: UI, lógica y navegación. Un solo árbol de widgets para todas las plataformas. Menos control sobre comportamiento específico de plataforma (Google, 2025). | Se comparte la lógica JS y los componentes de React. Las vistas se mapean a nativos, pero algunas APIs requieren módulos nativos adicionales escritos en Swift/Kotlin (Meta, 2025). |
| **4. Rendimiento y compilación** | Compila a bytecode JVM en Android y a binario nativo (LLVM) en iOS. Rendimiento nativo real en ambas plataformas. No hay capa de interpretación en tiempo de ejecución (JetBrains, 2025b). | Compila a ARM nativo (AOT) en producción. Rendimiento muy alto gracias al motor Impeller. El renderizado propio evita el puente nativo pero aleja la UI de las guías del SO (Google, 2025). | Usa un puente JavaScript (o la nueva arquitectura JSI) para comunicarse con el código nativo. El rendimiento mejoró significativamente con la Nueva Arquitectura (0.71+), pero sigue sin ser completamente nativo (Meta, 2025). |
| **5. Ecosistema y madurez** | KMP alcanzó estabilidad en 2023; Compose Multiplatform es estable para Android y Desktop, beta para iOS. Ecosistema creciendo rápidamente, pero aún menor que Flutter/RN en librerías de terceros (JetBrains, 2025a; Touchlab, 2025). | Lanzado en 2018, maduro y con un ecosistema muy amplio (pub.dev). Gran comunidad, documentación extensa y soporte activo de Google. Es el framework multiplataforma con más paquetes disponibles (Google, 2025). | Lanzado en 2015, el más antiguo de los tres. Ecosistema npm enorme heredado de React. Comunidad muy grande, aunque la transición a la Nueva Arquitectura generó fragmentación temporal (Meta, 2025). |
| **6. Empresa y casos reales** | JetBrains (creadores de IntelliJ/Android Studio). Casos de uso en producción: Netflix (lógica de dominio), VMware, Philips y Cash App comparten lógica entre Android e iOS con KMP (Touchlab, 2025). | Google. Casos reales: Google Pay, eBay Motors, BMW App, Alibaba (Xianyu). Usado en más de 1 millón de apps publicadas en tiendas (Google, 2025). | Meta (Facebook). Casos reales: Facebook, Instagram, Shopify, Microsoft Teams mobile. Es el framework multiplataforma con más años en producción a escala masiva (Meta, 2025). |
| **7. Entorno de desarrollo en Windows** | Android Studio en Windows permite desarrollar y compilar el target Android y Desktop sin restricciones. El target iOS **no puede compilarse desde Windows**: requiere macOS y Xcode (JetBrains, 2025a). | Flutter en Windows permite compilar para Android, Windows Desktop y Web sin restricciones. El target iOS tampoco se puede compilar desde Windows: requiere macOS y Xcode (Google, 2025). | React Native en Windows permite compilar para Android. El target iOS requiere macOS y Xcode. Existe React Native for Windows (Microsoft) para apps de escritorio en Windows (Meta, 2025). |

---

## Conclusión del equipo

Los tres frameworks son opciones válidas para el desarrollo móvil multiplataforma, pero cada uno responde a escenarios distintos.

**Elegiríamos Flutter** cuando la prioridad sea entregar una UI pixel-perfect idéntica en todas las plataformas con el mínimo esfuerzo, y cuando el equipo no tenga experiencia previa en Kotlin ni en desarrollo nativo. Su ecosistema maduro y la baja curva de aprendizaje de Dart lo hacen ideal para proyectos donde la velocidad de prototipado sea clave.

**Elegiríamos React Native** cuando el equipo provenga del mundo web con experiencia en JavaScript/TypeScript y React. Su integración con el ecosistema npm y la posibilidad de reutilizar código web lo hacen muy eficiente para equipos full-stack. Es la opción más probada en aplicaciones de escala masiva.

**El curso usa KMP** por razones técnicas y pedagógicas bien fundamentadas: KMP compila a código nativo real en cada plataforma (JVM en Android, LLVM en iOS), lo que garantiza rendimiento sin capas intermedias. Permite compartir la lógica de negocio manteniendo acceso completo a las APIs nativas de cada plataforma (JetBrains, 2025a). Además, Kotlin es el lenguaje oficial de Android, por lo que los conocimientos adquiridos son directamente aplicables al desarrollo nativo. Finalmente, la estrategia de compartir solo la lógica — y no forzar una UI única — produce aplicaciones que se sienten realmente nativas en cada sistema operativo, lo cual es el estándar de calidad esperado en la industria actual.

---

## Referencias

Google. (2025). *Flutter documentation*. https://docs.flutter.dev/

JetBrains. (2025a). *Kotlin Multiplatform documentation*. https://kotlinlang.org/docs/multiplatform.html

JetBrains. (2025b). *Kotlin language documentation: Basic types, collections and null safety*. https://kotlinlang.org/docs/basic-types.html

Meta. (2025). *React Native documentation*. https://reactnative.dev/docs/getting-started

Touchlab. (2025). *Kotlin Multiplatform resources*. https://touchlab.co/

---

*Declaración de uso de IA: se utilizó un asistente de inteligencia artificial (Kiro) como apoyo para estructurar y mejorar la redacción de este documento. El equipo verificó cada dato en las fuentes oficiales citadas. La conclusión refleja el criterio propio del equipo.*
