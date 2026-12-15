# AppNavViewUTEQ — Navegación Lateral con Navigation Drawer y Jetpack Navigation

## Universidad Técnica Estatal de Quevedo (UTEQ)

**Facultad de Ciencias de la Computación y Diseño Digital (FCCDD)**

| Datos académicos | |
|---|---|
| **Carrera** | Ingeniería en Software — 6to Nivel, Paralelo "A", Período 2026–2027 SPA |
| **Asignatura** | Aplicaciones Móviles — Unidad 2 (Práctica de Navigation Drawer) |
| **Docente** | Ing. Cristian Gabriel Zambrano Vega |
| **Estudiante** | Moisés Antonio Panamá Murillo |
| **Correo institucional** | mpanamam@uteq.edu.ec |
| **GitHub** | [@MoisesPanama](https://github.com/MoisesPanama) |
| **Paquete de la aplicación** | `com.uteq.appnavviewuteq` |

---

## 1. Descripción general

**AppNavViewUTEQ** es una aplicación Android nativa desarrollada en **Kotlin** que demuestra la implementación del patrón de navegación lateral **Navigation Drawer** con **Jetpack Navigation Component** y **Material Design 3**. La interfaz adopta una estética minimalista basada en la identidad institucional de la UTEQ: un contenedor circular suave con el ícono de cada sección, un título en mayúsculas con espaciado tipográfico y una descripción breve, todo centrado sobre una superficie clara.

La arquitectura combina tres piezas fundamentales:

```text
DrawerLayout
├── Contenido principal
│   ├── MaterialToolbar (título, hamburguesa/flecha y menú ⋮)
│   └── FragmentContainerView  →  NavHostFragment  →  nav_graph.xml
└── NavigationView
    ├── Cabecera institucional (nav_header.xml)
    └── Menú lateral (drawer_menu.xml) con 7 destinos principales
```

- **`DrawerLayout`**: contenedor raíz que permite deslizar el panel lateral y superponerlo al contenido.
- **`NavigationView`**: panel lateral con cabecera institucional (`nav_header.xml`) y los 7 destinos principales (`drawer_menu.xml`).
- **`NavHostFragment` + `nav_graph.xml`**: host de fragments que resuelve los 8 destinos declarados y la acción de navegación hacia el detalle del cliente.
- **NavigationUI**: sincroniza automáticamente el ícono hamburguesa (`☰`) en los destinos de nivel superior y la flecha de retorno (`←`) en el destino secundario.

### Paleta institucional

| Rol | Color | Uso |
|---|---|---|
| Verde bosque | `#1B6B2F` | Barra superior, títulos, botones e íconos |
| Verde oscuro | `#124D21` | Degradado de la cabecera del drawer |
| Verde contenedor | `#D6F0DC` | Círculo de íconos |
| Dorado UTEQ | `#C7A30A` | Acento institucional |
| Superficie clara | `#F7FAF7` | Fondo de las pantallas |
| Fondo del drawer | `#F7F4FA` | Panel lateral |
| Texto primario | `#1A241C` | Títulos y contenido |
| Texto secundario | `#4A584D` | Descripciones |

---

## 2. Arquitectura de navegación

### Destinos configurados en `nav_graph.xml`

| # | ID en el grafo | Fragmento | Etiqueta | Tipo | Acceso |
|---|---|---|---|---|---|
| 1 | `homeFragment` | `HomeFragment` | Inicio | Nivel superior | Menú lateral · `startDestination` |
| 2 | `clientesFragment` | `ClientesFragment` | Clientes | Nivel superior | Menú lateral |
| 3 | `productosFragment` | `ProductosFragment` | Productos | Nivel superior | Menú lateral |
| 4 | `noticiasFragment` | `NoticiasFragment` | Noticias UTEQ | Nivel superior | Menú lateral |
| 5 | `revistasFragment` | `RevistasFragment` | Revistas UTEQ | Nivel superior | Menú lateral |
| 6 | `videosFragment` | `VideosFragment` | Videos UTEQ | Nivel superior | Menú lateral |
| 7 | `tikTokFragment` | `TikTokFragment` | TikTok UTEQ | Nivel superior | Menú lateral |
| 8 | `detalleFragment` | `DetalleFragment` | Detalle del cliente | Secundario | `btnDetalle` → `action_clientes_to_detalle` |

Los **7 destinos de nivel superior** se declaran en `AppBarConfiguration` junto con el `drawerLayout`; el **destino secundario** `detalleFragment` se abre desde `ClientesFragment` mediante la acción `action_clientes_to_detalle` y habilita la navegación ascendente con `onSupportNavigateUp()` y `navigateUp(appBarConfiguration)`.

### Detalles técnicos implementados

- **Edge-to-edge**: `enableEdgeToEdge()` con `SystemBarStyle.dark(Color.TRANSPARENT)` para barras de sistema transparentes e íconos claros sobre el verde institucional.
- **WindowInsets**: `WindowInsetsCompat` aplicado a `main_content` (padding izquierdo, derecho e inferior), a la `toolbar` (padding superior y altura mínima `actionBarSize + statusBar`) y a la cabecera del drawer mediante `navView.getHeaderView(0)`, evitando que la barra de estado o los gestos inferiores tapen contenido.
- **Botón atrás**: `OnBackPressedCallback` que cierra primero el `DrawerLayout` (`GravityCompat.START`) si está abierto antes de delegar la navegación normal.
- **Menú de opciones**: `toolbar_menu.xml` con la opción **Información** en `showAsAction="never"` (menú `⋮`); al pulsarla se muestra el `Toast` `"App NavView UTEQ · Unidad 2"`.
- **Cabecera del drawer**: `CircleImageView` (`de.hdodenhof:circleimageview:3.1.0`) de 64 dp con borde blanco de 2 dp, degradado institucional y capa `header_scrim` para garantizar legibilidad.
- **Navegación ascendente**: la `MaterialToolbar` muestra la flecha `←` en el detalle y el ícono hamburguesa en los destinos principales, sincronizados por `NavigationUI`.
- **Diseño minimalista M3**: pantallas centradas con padding de 32 dp, círculo de 120 dp (`bg_icon_circle`), ícono vectorial de 52 dp en verde UTEQ, título de 22 sp con `letterSpacing="0.06"` y descripción de 15 sp.
- **Tema**: `Theme.AppNavViewUTEQ` hereda de `Theme.Material3.Light.NoActionBar` en `values` y `values-night` para mantener la consistencia visual clara.

### Dependencias principales

| Dependencia | Versión | Uso |
|---|---|---|
| `androidx.navigation:navigation-fragment-ktx` | `2.8.9` | Grafo y navegación entre fragments |
| `androidx.navigation:navigation-ui-ktx` | `2.8.9` | Integración con `DrawerLayout` y `NavController` |
| `com.google.android.material:material` | `1.14.0` | Material 3, toolbar, botones, `NavigationView` |
| `de.hdodenhof:circleimageview` | `3.1.0` | Avatar circular de la cabecera |
| `androidx.appcompat:appcompat` | `1.8.0` | Compatibilidad y `AppCompatActivity` |
| `androidx.activity:activity-ktx` | `1.13.0` | `enableEdgeToEdge` y `OnBackPressedCallback` |
| Android Gradle Plugin | `9.5.3` | Compilación del módulo |

**SDK:** `compileSdk` 37 · `targetSdk` 37 · `minSdk` 26 (Android 8.0) · Java 11.

---

## 3. Estructura del proyecto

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
│           ├── drawable/          # bg_icon_circle, header_scrim, header_uteq_bg,
│           │                      # 8 íconos vectoriales y placeholder de avatar
│           ├── layout/            # activity_main, nav_header y 8 fragments
│           ├── menu/              # drawer_menu.xml, toolbar_menu.xml
│           ├── navigation/        # nav_graph.xml
│           ├── values/            # colors.xml, strings.xml, themes.xml
│           ├── values-night/      # themes.xml (consistencia visual)
│           └── xml/               # backup_rules, data_extraction_rules
├── evidencias/                    # 10 capturas PNG + .gitkeep
├── gradle/
│   ├── libs.versions.toml         # catálogo de versiones y dependencias
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 4. Compilación y ejecución

### Requisitos

- Android Studio con Android Gradle Plugin 9.5.3 (JDK 17+ incluido).
- Android SDK Platform 37 y Build Tools correspondientes.
- Emulador o dispositivo físico con **API 26 (Android 8.0) o superior**.

### Desde Android Studio

1. Abrir la carpeta del proyecto y esperar la sincronización de Gradle.
2. Seleccionar el módulo `app` y ejecutar ▶ **Run 'app'**.

### Desde la terminal (Windows)

```powershell
# Compilar el APK de depuración
.\gradlew.bat assembleDebug

# Instalar en el emulador o dispositivo conectado
.\gradlew.bat installDebug

# Iniciar la aplicación
adb shell am start -W -n com.uteq.appnavviewuteq/.MainActivity
```

El APK generado se encuentra en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 5. Evidencias de funcionamiento

Capturas obtenidas sobre el emulador **Pixel_9_Pro (Android 17)** con resolución 1280 × 2856 mediante `adb exec-out screencap -p`.

| Vista | Evidencia | Descripción |
|---|---|---|
| **01 · Inicio** | <a href="evidencias/01_inicio.png"><img src="evidencias/01_inicio.png" width="180" alt="Pantalla inicial"></a> | `HomeFragment` como `startDestination`, con el título "INICIO DE LA APP". |
| **02 · Menú lateral** | <a href="evidencias/02_menu_lateral.png"><img src="evidencias/02_menu_lateral.png" width="180" alt="Menú lateral abierto"></a> | `NavigationView` abierto: cabecera UTEQ (Moisés Panamá · Ingeniería de Software · UTEQ) y los 7 destinos. |
| **03 · Clientes** | <a href="evidencias/03_clientes.png"><img src="evidencias/03_clientes.png" width="180" alt="Pantalla Clientes"></a> | `ClientesFragment` con el botón **Ver Detalles** (`btnDetalle`). |
| **04 · Detalle del cliente** | <a href="evidencias/04_detalle_cliente.png"><img src="evidencias/04_detalle_cliente.png" width="180" alt="Detalle del cliente"></a> | Destino secundario con la flecha de retorno `←` en la `MaterialToolbar`. |
| **05 · Productos** | <a href="evidencias/05_productos.png"><img src="evidencias/05_productos.png" width="180" alt="Pantalla Productos"></a> | `ProductosFragment` con el ícono de inventario y su descripción. |
| **06 · Noticias UTEQ** | <a href="evidencias/06_noticias_uteq.png"><img src="evidencias/06_noticias_uteq.png" width="180" alt="Pantalla Noticias UTEQ"></a> | `NoticiasFragment` con el comunicado institucional de la sección. |
| **07 · Revistas UTEQ** | <a href="evidencias/07_revistas_uteq.png"><img src="evidencias/07_revistas_uteq.png" width="180" alt="Pantalla Revistas UTEQ"></a> | `RevistasFragment` dedicado a publicaciones científicas. |
| **08 · Videos UTEQ** | <a href="evidencias/08_videos_uteq.png"><img src="evidencias/08_videos_uteq.png" width="180" alt="Pantalla Videos UTEQ"></a> | `VideosFragment` con el ícono de reproducción. |
| **09 · TikTok UTEQ** | <a href="evidencias/09_tiktok_uteq.png"><img src="evidencias/09_tiktok_uteq.png" width="180" alt="Pantalla TikTok UTEQ"></a> | `TikTokFragment` con el ícono musical y contenido corto. |
| **10 · Menú de la toolbar** | <a href="evidencias/10_menu_toolbar.png"><img src="evidencias/10_menu_toolbar.png" width="180" alt="Menú de opciones Información"></a> | Menú `⋮` desplegado mostrando **Información** (`Toast` "App NavView UTEQ · Unidad 2"). |

---

## 6. Conclusión

La práctica consolida el uso de **Jetpack Navigation Component** junto con **Material Design 3** para construir una navegación lateral robusta: los destinos de nivel superior se sincronizan automáticamente con el `NavigationView`, el detalle del cliente demuestra la navegación jerárquica con acción explícita y la interfaz respeta las áreas seguras del sistema mediante `WindowInsets`. El resultado es una aplicación limpia, consistente con la identidad visual de la UTEQ y lista para ejecutarse en dispositivos desde Android 8.0.

---

**Autor:** Moisés Antonio Panamá Murillo · `mpanamam@uteq.edu.ec` · GitHub [@MoisesPanama](https://github.com/MoisesPanama)
