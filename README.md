# App Salud (`AppRegistos`)

Aplicación Android desarrollada en **Kotlin** con **Jetpack Compose** y **Material Design 3** para el registro y seguimiento diario de indicadores biométricos personales.

## Qué es y cuál es su función

**App Salud** permite llevar un control local y sin conexión de mediciones diarias de salud:

- **Onboarding persistente:** Guía inicial de dos pantallas; al completarla se guarda la preferencia en `DataStore` para ir directo al panel principal en próximos inicios.
- **Dashboard de promedios:** Calcula automáticamente los promedios históricos de azúcar en sangre (`mg/dL`), presión arterial (`mmHg`) y oxigenación (`%`).
- **Gestión CRUD:** Permite crear registros con fecha automática (`dd/MM/yyyy`), consultar el historial ordenado del más reciente al más antiguo, editar registros existentes y eliminarlos deslizando la tarjeta (*swipe-to-delete*).

## Arquitectura

La app sigue una arquitectura **MVVM** con **Repository Pattern**, inyección de dependencias mediante **Dagger Hilt** y flujo reactivo de datos con `Flow` y `StateFlow`:

- **Presentación (`views`, `onBoardViews`, `components`, `navigation`, `ui.theme`):** Pantallas en Jetpack Compose, navegación con `NavHost` (`NavManager`) y tema `SaludTheme`.
- **Estado y ViewModel (`state`, `viewModel`):** `SaludViewModel` administra `SaludState`, calcula promedios y ejecuta operaciones CRUD en `viewModelScope`.
- **Repositorio y Persistencia (`repository`, `room`, `model`, `data`, `di`):** `SaludRepository` conecta el `ViewModel` con Room (`SaludDatabase` y `SaludDatabaseDao`), `DataStoreM` guarda el estado del onboarding y `AppModule` provee las dependencias `Singleton`.

## Función de las vistas

| Vista / Acción | Archivo(s) | Función |
| :--- | :--- | :--- |
| **OnBoarding** | [`MainOnBoarding`](app/src/main/java/com/example/appregistos/onBoardViews/MainOnBoarding.kt), [`OnBoardingPager`](app/src/main/java/com/example/appregistos/onBoardViews/OnBoardingPager.kt) | Presenta 2 pantallas deslizables con animaciones Lottie explicando la app; en la última muestra el botón **"Entrar"**, guarda `is_boarding_completed = true` en `DataStoreM` y navega a `home`. |
| **Inicio (`HomeView`)** | [`HomeView`](app/src/main/java/com/example/appregistos/views/HomeView.kt) | Panel principal que muestra 3 tarjetas (`DashboardCard`) con los promedios calculados de azúcar (`mg/dL`), presión arterial (`mmHg`) y oxigenación (`%`), más un botón flotante para ir al historial (`all`). |
| **Registros (`AllView`)** | [`AllView`](app/src/main/java/com/example/appregistos/views/AllView.kt) | Muestra el historial completo en un `LazyColumn` ordenado del más reciente al más antiguo; permite tocar un registro para editarlo (`edit/{id}`) y cuenta con un botón flotante `+` para abrir `add`. |
| **Agregar (`AddView`)** | [`AddView`](app/src/main/java/com/example/appregistos/views/AddView.kt) | Limpia el formulario al entrar precargando la fecha actual (`dd/MM/yyyy`) y permite capturar y guardar un nuevo `RegistroSalud` en Room mediante `SaludViewModel.addRegistro()`. |
| **Editar (`EditView`)** | [`EditView`](app/src/main/java/com/example/appregistos/views/EditView.kt) | Carga los datos de un registro existente a partir de su `id`, permitiendo modificar cualquiera de sus campos y guardar los cambios con `SaludViewModel.updateRegistro(id)`. |
| **Delete (Eliminar)** | [`AllView`](app/src/main/java/com/example/appregistos/views/AllView.kt) | Acción integrada en cada tarjeta de `AllView` mediante `SwipeableActionsBox`; al deslizar el elemento hacia la izquierda se muestra el icono de papelera y se ejecuta `SaludViewModel.deleteRegistro(item)`. |

## Diseño

### OnBoarding

| OnBoarding 1 | OnBoarding 2 |
| :---: | :---: |
| <img src="interfaz/onBoarding1.jpg" width="240" alt="OnBoarding 1"/> | <img src="interfaz/onBoarding2.jpg" width="240" alt="OnBoarding 2"/> |
| Control de Salud Diario | Historial y Promedios (botón "Entrar") |

### Views de la App

| HomeView | AllView | AddView |
| :---: | :---: | :---: |
| <img src="interfaz/homeView.jpg" width="220" alt="HomeView"/> | <img src="interfaz/allView.jpg" width="220" alt="AllView"/> | <img src="interfaz/addView.jpg" width="220" alt="AddView"/> |
| Promedios generales | Historial de registros | Nuevo registro |

| EditView | Delete (Swipe en AllView) |
| :---: | :---: |
| <img src="interfaz/editView.jpg" width="220" alt="EditView"/> | <img src="interfaz/delete.jpg" width="220" alt="Eliminar registro"/> |
| Edición de registro por ID | Deslizar para eliminar |

## Esquema DB

La base de datos SQLite `salud_db` gestionada con Room contiene la tabla `registros_salud`:

<p align="center">
  <img src="interfaz/Esquema_DB.png" width="340" alt="Esquema de Base de Datos registros_salud"/>
</p>

| Columna | Propiedad (`RegistroSalud`) | Tipo | Restricciones |
| :--- | :--- | :--- | :--- |
| `id` | `id` | `INTEGER` / `Long` | `PRIMARY KEY AUTOINCREMENT` |
| `fecha` | `fecha` | `VARCHAR` / `String` | `NOT NULL` |
| `azucar` | `azucar` | `REAL` / `Double` | `NOT NULL` |
| `presion_sistolica` | `presionSistolica` | `INTEGER` / `Int` | `NOT NULL` |
| `presion_diastolica` | `presionDiastolica` | `INTEGER` / `Int` | `NOT NULL` |
| `oxigenacion` | `oxigenacion` | `INTEGER` / `Int` | `NOT NULL` |
