# Aplicación OpenStreetMap - Registro de Ubicaciones

Esta aplicación móvil Android permite marcar ubicaciones en un mapa de OpenStreetMap y registrarlas con nombres personalizados, con una interfaz moderna y funcionalidades avanzadas.

## ✨ Características Principales

### 🎨 **Interfaz Moderna**
- **Diseño Material Design** con colores personalizados y animaciones
- **Pantalla scrolleable** con cuatro secciones optimizadas:
  - **Formulario de registro** (400dp de altura)
  - **Búsqueda de ubicaciones del mundo** (350dp de altura)
  - **Lista de ubicaciones** (400dp de altura) 
  - **Mapa interactivo** (500dp de altura)
- **Scroll vertical** para ver todos los fragments completos

### 📍 **Funcionalidades del Mapa**
- **Ubicación actual automática** - La app inicia en tu ubicación GPS
- **Marcadores interactivos** - Toca el mapa para marcar ubicaciones
- **Botón de ubicación actual** - FAB para centrar en tu posición
- **Navegación fluida** - Zoom, pan y controles táctiles

### 📝 **Gestión de Ubicaciones**
- **Registro con nombres** - Asocia nombres personalizados a ubicaciones
- **Lista organizada** - Ve todas las ubicaciones registradas
- **Búsqueda en tiempo real** - Busca ubicaciones por nombre
- **Acciones rápidas** - Ver en mapa o eliminar ubicaciones
- **Información detallada** - Coordenadas y fecha de registro

### 🔍 **Búsqueda de Ubicaciones del Mundo**
- **Búsqueda global** - Busca ciudades, países y lugares del mundo
- **Spinner con sugerencias** - Despliega resultados de búsqueda
- **Búsqueda automática** - Busca mientras escribes (3+ caracteres)
- **Base de datos integrada** - 20+ ciudades principales del mundo
- **Información detallada** - Nombre, país, estado y coordenadas
- **Acciones rápidas** - Ver en mapa o registrar directamente

### 🔍 **Búsqueda y Filtrado**
- **Barra de búsqueda** - Filtra ubicaciones por nombre
- **Resultados instantáneos** - Búsqueda en tiempo real
- **Estado vacío** - Mensaje cuando no hay ubicaciones

## 🚀 Cómo usar la aplicación

### 1. **Marcar una ubicación**
- Toca cualquier punto en el mapa
- Aparecerá un marcador azul en la ubicación seleccionada
- Las coordenadas se mostrarán automáticamente en el formulario

### 2. **Registrar la ubicación**
- Ingresa un nombre para la ubicación en el formulario
- Presiona el botón "Registrar Ubicación"
- La ubicación aparecerá en la lista y como marcador permanente

### 3. **Buscar ubicaciones del mundo**
- Ingresa el nombre de una ciudad o país en la sección de búsqueda
- Selecciona una ubicación del spinner de resultados
- Ve la información detallada de la ubicación
- Toca "Ver en Mapa" para centrar el mapa en esa ubicación
- Toca "Registrar" para agregar la ubicación a tu lista

### 4. **Gestionar ubicaciones**
- **Buscar**: Usa la barra de búsqueda para filtrar ubicaciones
- **Ver en mapa**: Toca "Ver" para centrar el mapa en esa ubicación
- **Eliminar**: Toca "Eliminar" para quitar la ubicación

### 5. **Navegación del mapa**
- **Ubicación actual**: Toca el botón flotante para centrar en tu posición
- **Zoom**: Pellizca para hacer zoom in/out
- **Pan**: Arrastra para mover el mapa

## 🛠 Tecnologías utilizadas

- **Java** para Android
- **OpenStreetMap** (OSMDroid) para el mapa
- **Fragments** para arquitectura modular
- **Material Design** para interfaz moderna
- **RecyclerView** para listas eficientes
- **LocationManager** para GPS
- **SharedPreferences** para configuración

## 📱 Permisos requeridos

La aplicación solicita los siguientes permisos:
- `ACCESS_FINE_LOCATION`: Para ubicación GPS precisa
- `ACCESS_COARSE_LOCATION`: Para ubicación de red aproximada
- `INTERNET`: Para cargar tiles del mapa
- `WRITE_EXTERNAL_STORAGE`: Para cache del mapa
- `ACCESS_NETWORK_STATE`: Para verificar conectividad

## 📁 Estructura del proyecto

```
app/src/main/java/com/example/openstreetmappractica/
├── MainActivity.java              # Actividad principal coordinadora
├── LocationFormFragment.java      # Fragment del formulario de registro
├── MapFragment.java               # Fragment del mapa con GPS
├── LocationsListFragment.java     # Fragment de lista de ubicaciones
├── LocationSearchFragment.java    # Fragment de búsqueda global
├── LocationAdapter.java           # Adaptador para RecyclerView
├── LocationData.java              # Modelo de datos para ubicaciones
└── SearchLocation.java            # Modelo para ubicaciones de búsqueda

app/src/main/res/layout/
├── activity_main.xml              # Layout principal con 4 secciones
├── fragment_location_form.xml     # Layout del formulario mejorado
├── fragment_map.xml               # Layout del mapa con FAB
├── fragment_locations_list.xml    # Layout de lista con búsqueda
├── fragment_location_search.xml   # Layout de búsqueda global
└── item_location.xml              # Layout de item de ubicación

app/src/main/res/values/
├── colors.xml                     # Paleta de colores personalizada
└── strings.xml                    # Strings de la aplicación
```

## 🎨 Diseño Visual

### Paleta de colores
- **Primario**: Azul (#2196F3)
- **Secundario**: Naranja (#FF9800) 
- **Éxito**: Verde (#4CAF50)
- **Fondo**: Gris claro (#F5F5F5)
- **Texto**: Gris oscuro (#212121)

### Componentes Material Design
- **MaterialCardView** para contenedores
- **TextInputLayout** para campos de entrada
- **MaterialButton** para acciones
- **FloatingActionButton** para ubicación actual
- **RecyclerView** para listas eficientes

## 🔧 Instalación y ejecución

1. Abre el proyecto en Android Studio
2. Sincroniza las dependencias de Gradle
3. Ejecuta la aplicación en un dispositivo o emulador
4. Concede los permisos de ubicación cuando se soliciten

## 📋 Funcionalidades implementadas

✅ **Interfaz gráfica mejorada** con Material Design  
✅ **Pantalla scrolleable** con alturas optimizadas  
✅ **Sección de ubicaciones registradas** entre formulario y mapa  
✅ **Barra de búsqueda** para filtrar ubicaciones  
✅ **Ubicación actual por defecto** con GPS  
✅ **Comunicación entre fragments** completa  
✅ **Gestión de ubicaciones** (agregar, ver, eliminar)  
✅ **Diseño responsive** con scroll vertical  
✅ **Búsqueda de ubicaciones del mundo** con spinner  
✅ **Base de datos de ciudades** integrada  
✅ **Mapa funcional** con configuración mejorada  
✅ **Ubicación GPS** automática y manual  

¡La aplicación está completamente funcional y lista para usar! 🎉
