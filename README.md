# Llanquihue Tour App 🏔️🌊

Sistema desarrollado en Java para digitalizar y gestionar la operación de la agencia de turismo **Llanquihue Tour**. El proyecto permite administrar el catálogo de tours, el registro de colaboradores (guías y operadores) y los distintos tipos de servicios turísticos ofrecidos.

---

Actualización Semana 7: Polimorfismo y Colecciones Genéricas
En esta iteración, el sistema fue actualizado para dejar atrás los arreglos estáticos y dar paso a estructuras de datos dinámicas, aplicando el pilar del **polimorfismo**.

**Mejoras implementadas:**
* **Colecciones Genéricas:** Se reemplazó el uso de arreglos tradicionales por un `ArrayList<ServicioTuristico>` en la clase `GestorServicios`, permitiendo almacenar dinámicamente cualquier tipo de servicio turístico.
* **Comportamiento Polimórfico:** Se implementó el método `mostrarInformacion()` en la superclase y se sobrescribió (`@Override`) en cada subclase (`RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`) para concatenar atributos específicos.
* **Recorrido Dinámico:** En la clase `Main`, se aplicó un bucle `for-each` para recorrer la colección. Al invocar el método mediante la referencia de la superclase, Java determina en tiempo de ejecución (Late Binding) qué versión del método ejecutar, demostrando el polimorfismo en acción.

## 🏗️ Estructura del Proyecto y Clases Creadas

El proyecto está organizado lógicamente bajo un patrón de responsabilidades separado por paquetes:

### 1. Paquete `model` (Lógica de Negocio y Entidades)
**Clases nuevas (Jerarquía de Servicios):**
* `ServicioTuristico` *(Superclase)*: Contiene los atributos comunes `nombre` y `duracionHoras`.
* `RutaGastronomica` *(Subclase)*: Extiende de ServicioTuristico y añade `numeroDeParadas`.
* `PaseoLacustre` *(Subclase)*: Extiende de ServicioTuristico y añade `tipoEmbarcacion`.
* `ExcursionCultural` *(Subclase)*: Extiende de ServicioTuristico y añade `lugarHistorico`.

**Clases de iteraciones anteriores:**
* `Tour`: Representa el catálogo general de tours con su nombre, tipo y precio.
* `Colaborador`: Almacena la información del personal (nombre y rol), aplicando composición con la clase Dirección.
* `Direccion`: Componente que guarda la calle y ciudad del colaborador.

### 2. Paquete `data` (Gestión de Datos y Pruebas)
* **`GestorServicios` (Nueva):** Encargada de instanciar arreglos de prueba con las nuevas subclases de servicios turísticos para ser enviados a la vista.
* `GestorDatos`: Se encarga de la lectura del archivo plano (`tours.txt`) para poblar el catálogo de tours.
* `GestorPersonas`: Se encarga de la lectura del archivo plano (`colaboradores.txt`) aplicando validaciones de datos.

### 3. Paquete `ui` (Interfaz de Usuario / Consola)
* `Main`: Clase principal que orquesta el flujo del programa. Inicializa los gestores, lee los datos, aplica filtros de búsqueda y muestra todos los resultados (tours, colaboradores y los nuevos servicios turísticos) a través de la consola.

### 4. Paquete `util` (Utilidades)
* `Validador`: Contiene métodos estáticos que manejan el lanzamiento de excepciones (`throws Exception`) en caso de que los datos leídos de los archivos vengan incompletos o nulos.

---

## 🚀 Instrucciones para ejecutar `Main`

Para compilar y ejecutar este proyecto en tu entorno local, sigue estos pasos:

1. **Clonar el repositorio:** Descarga este proyecto en tu máquina local.
2. **Estructura de archivos:** Asegúrate de que la carpeta `resources` (que contiene `tours.txt` y `colaboradores.txt`) esté ubicada en la raíz del proyecto, al mismo nivel que la carpeta `src`.
3. **IDE (IntelliJ IDEA, Eclipse o NetBeans):** * Abre el proyecto en tu IDE favorito.
    * Navega hasta el paquete `ui` y abre el archivo `Main.java`.
    * Haz clic derecho sobre el archivo o en el botón de "Play" y selecciona **Run 'Main.main()'**.
4. **Terminal:** Si usas la terminal, navega a la carpeta `src`, compila usando `javac ui/Main.java` (asegurándote de compilar también las dependencias) y ejecuta con `java ui.Main`.
5. **Resultados:** Observa la consola, donde se imprimirán los catálogos de tours filtrados, la lista de colaboradores por rol y los nuevos servicios turísticos generados por la jerarquía de herencia.