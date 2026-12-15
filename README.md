# AppNavViewUTEQ — Navegación Lateral con Navigation Drawer y Jetpack Navigation

Aplicación móvil nativa desarrollada en **Kotlin** para Android que implementa el patrón de navegación lateral mediante **`DrawerLayout`**, **`NavigationView`** y **`Jetpack Navigation Component` (`NavHostFragment`)** bajo las directrices de **Material Design 3**, aplicando la identidad visual institucional de la Universidad Técnica Estatal de Quevedo (UTEQ).

---

## Datos Académicos

| Campo | Detalle |
| :--- | :--- |
| **Institución** | Universidad Técnica Estatal de Quevedo (UTEQ) |
| **Facultad** | Facultad de Ciencias de la Computación y Diseño Digital (FCCDD) |
| **Carrera** | Ingeniería en Software — 6to Nivel, Paralelo "A" (Período 2026–2027 SPA) |
| **Asignatura** | Aplicaciones Móviles — Unidad 2 |
| **Práctica** | Práctica 6 — Implementación de Navigation Drawer y Navigation Component |
| **Docente** | Ing. Cristian Gabriel Zambrano Vega |
| **Estudiante** | Moisés Antonio Panamá Murillo |
| **Correo Institucional** | `mpanamam@uteq.edu.ec` |
| **Repositorio GitHub** | [github.com/MoisesPanama/Practica-6-navigation-drawer-uteq](https://github.com/MoisesPanama/Practica-6-navigation-drawer-uteq) |

---

## Descripción General y Arquitectura

La aplicación gestiona 8 vistas organizadas en un grafo único de navegación (`res/navigation/nav_graph.xml`), diferenciando entre **destinos de nivel superior** (accesibles desde el menú lateral deslizante con ícono hamburguesa `☰`) y un **destino secundario** (con navegación ascendente mediante flecha de retorno `←` en la barra superior):

* **Paleta Institucional UTEQ (Material 3):** Verde bosque institucional (`#1B6B2F`), contenedor primario (`#CDEFD0`), superficie clara (`#F7FAF7`) y contenedor lateral (`#F7F4FA`), con soporte para tema claro y oscuro (`values` / `values-night`).
* **Gestión de Barra Superior (`AppBarConfiguration`):** Sincronización automática del título de cada fragmento y del ícono de navegación en `MaterialToolbar` mediante `NavigationUI`.
* **Experiencia Edge-to-Edge e Insets:** Implementación de `enableEdgeToEdge` con `SystemBarStyle.dark(TRANSPARENT)` y ajuste dinámico de márgenes interiores (`WindowInsetsCompat`) sobre `main_content`, `toolbar` y `nav_header`.
* **Control de Retroceso Prioritario (`OnBackPressedCallback`):** Si el panel lateral (`DrawerLayout`) se encuentra desplegado, el gesto o botón **Atrás** cierra primero el menú antes de salir de la actividad o retroceder en el grafo.
* **Menú de Opciones en Toolbar:** Menú contextual (`toolbar_menu.xml`) con acción **Información** que muestra un mensaje emergente (`Toast`: *"App NavView UTEQ · Unidad 2"*).

### Destinos Configurados en `nav_graph.xml`

| ID en Grafo | Fragmento | Título en Toolbar | Nivel de Navegación | Descripción Funcional |
| :--- | :--- | :--- | :--- | :--- |
| `homeFragment` | `HomeFragment` | Inicio | Superior (Drawer — Destino inicial) | Pantalla de bienvenida e introducción al menú lateral. |
| `clientesFragment` | `ClientesFragment` | Clientes | Superior (Drawer) | Módulo de clientes con botón `btnDetalle` hacia la vista secundaria. |
| `detalleFragment` | `DetalleFragment` | Detalle del cliente | Secundario (`action_clientes_to_detalle`) | Vista de detalle con flecha `←` (`onSupportNavigateUp`) para volver a Clientes. |
| `productosFragment` | `ProductosFragment` | Productos | Superior (Drawer) | Vista de catálogo institucional de productos. |
| `noticiasFragment` | `NoticiasFragment` | Noticias UTEQ | Superior (Drawer) | Sección de noticias y comunicados institucionales. |
| `revistasFragment` | `RevistasFragment` | Revistas UTEQ | Superior (Drawer) | Sección de publicaciones científicas y revistas académicas. |
| `videosFragment` | `VideosFragment` | Videos UTEQ | Superior (Drawer) | Sección de contenido audiovisual institucional. |
| `tikTokFragment` | `TikTokFragment` | TikTok UTEQ | Superior (Drawer) | Sección de contenido corto en redes sociales UTEQ. |

---

## Estructura del Proyecto

```text
AppNavViewUTEQ/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/uteq/appnavviewuteq/
│       │   ├── MainActivity.kt
│       │   ├── HomeFragment.kt
│       │   ├── ClientesFragment.kt
│       │   ├── DetalleFragment.kt
│       │   ├── ProductosFragment.kt
│       │   ├── NoticiasFragment.kt
│       │   ├── RevistasFragment.kt
│       │   ├── VideosFragment.kt
│       │   └── TikTokFragment.kt
│       └── res/
│           ├── drawable/          # bg_icon_circle, header_scrim, header_uteq_bg, vectores ic_*
│           ├── layout/            # activity_main, nav_header y layouts de los 8 fragments
│           ├── menu/              # drawer_menu.xml, toolbar_menu.xml
│           ├── navigation/        # nav_graph.xml
│           ├── values/            # colors.xml, strings.xml, themes.xml
│           └── values-night/      # colors.xml, themes.xml
├── evidencias/                    # Capturas de ejecución verificadas en emulador Android
├── gradle/libs.versions.toml      # Catálogo de dependencias (Navigation, DrawerLayout, CircleImageView)
└── README.md
```

---

## Requisitos y Ejecución

* **Entorno:** Android Studio (Kotlin / Gradle Kotlin DSL)
* **SDK Mínimo (`minSdk`):** API 26 (Android 8.0)
* **Librerías principales:** `androidx.drawerlayout:drawerlayout:1.2.0`, `androidx.navigation:navigation-fragment`, `androidx.navigation:navigation-ui`, `com.google.android.material:material` y `de.hdodenhof:circleimageview:3.1.0`.

### Compilación e instalación por consola

```bash
# Compilar APK de depuración
./gradlew assembleDebug

# Instalar en emulador o dispositivo conectado por ADB
./gradlew installDebug

# Iniciar la actividad principal
adb shell am start -W -n com.uteq.appnavviewuteq/.MainActivity
```

---

## Evidencias de Funcionamiento

Las siguientes capturas fueron obtenidas directamente desde el emulador Android ejecutando la aplicación compilada:

| Pantalla Inicial (`HomeFragment`) | Menú Lateral (`NavigationView`) |
| :---: | :---: |
| ![Inicio](evidencias/01_inicio.png) | ![Menú Lateral](evidencias/02_menu_lateral.png) |
| **Sección Clientes (`ClientesFragment`)** | **Detalle del Cliente (`DetalleFragment` — Flecha `←`)** |
| ![Clientes](evidencias/03_clientes.png) | ![Detalle Cliente](evidencias/04_detalle_cliente.png) |
| **Sección Productos (`ProductosFragment`)** | **Sección Noticias UTEQ (`NoticiasFragment`)** |
| ![Productos](evidencias/05_productos.png) | ![Noticias UTEQ](evidencias/06_noticias_uteq.png) |
| **Sección Revistas UTEQ (`RevistasFragment`)** | **Sección Videos UTEQ (`VideosFragment`)** |
| ![Revistas UTEQ](evidencias/07_revistas_uteq.png) | ![Videos UTEQ](evidencias/08_videos_uteq.png) |
| **Sección TikTok UTEQ (`TikTokFragment`)** | **Menú de Opciones en Toolbar (`⋮`)** |
| ![TikTok UTEQ](evidencias/09_tiktok_uteq.png) | ![Menú Toolbar](evidencias/10_menu_toolbar.png) |

---

## Conclusión

La integración de `DrawerLayout` y `NavigationView` con `Jetpack Navigation Component` permite estructurar aplicaciones Android multi-pantalla de forma declarativa, garantizando una gestión consistente de la pila de retroceso (`BackStack`), transiciones limpias entre destinos de nivel superior y secundario, y una interfaz adaptable bajo Material Design 3.

---

**Autor:** Moisés Antonio Panamá Murillo · [@MoisesPanama](https://github.com/MoisesPanama) · Universidad Técnica Estatal de Quevedo (UTEQ)
