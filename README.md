# Mini-Buscador de Productos con Duelo de Búsquedas en Java

---

**Asignatura:** Estructuras de Datos
**Actividad:** Proyecto Integrador en Clase (Cierre de Curso) 

**Alumnos:** 
- Garcia Lopez Mariem Cristina

- Mejía Mora Brayan

- Ortiz Morales Diego

---

## Descripción del Proyecto

Aplicación de consola en Java que implementa un mini-buscador de 10,000 productos de prueba utilizando arreglos tradicionales (`Producto[]`) y una **Tabla Hash con Exploración Lineal** (sin usar `HashMap`, `Hashtable` ni librerías de búsqueda integradas).

El programa permite comparar el rendimiento real en nanosegundos (`System.nanoTime()`) y el comportamiento de colisiones entre tres algoritmos de búsqueda:
- **Búsqueda Secuencial** sobre `Producto[]`
- **Búsqueda Binaria** sobre `Producto[]` ordenado por código
- **Búsqueda en Tabla Hash** mediante función módulo y exploración lineal circular

## Estructura de Archivos

- `Producto.java`: Modelo que representa cada producto con `codigo`, `nombre` y `precio`, junto con sus métodos *getter* y `toString()`.
- `TablaHash.java`: Implementa la tabla hash de tamaño primo `TAM` (`15013` por defecto en el enunciado; `10007` configurado actualmente para pruebas de colisiones), incluyendo `funcionHash`, `insertar` y `buscar` con exploración lineal y conteo de colisiones.
- `Main.java`: Contiene el menú interactivo en consola, la carga de los 10,000 productos, el duelo de velocidades con `System.nanoTime()`, el reporte de estadísticas y los métodos `busquedaSecuencial` y `busquedaBinaria`

## Implementación Realizada (`TODO 1` – `TODO 6`)

- **TODO 1 (`funcionHash`):** Calcula el índice con `Math.abs(codigo) % TAM`.
- **TODO 2 (`insertar`):** Aplica exploración lineal con un ciclo `while` mientras `tabla[indice] != null`, incrementando `totalColisiones` y avanzando circularmente con `(indice + 1) % TAM` antes de insertar el producto y sumar a `totalElementos`.
- **TODO 3 (`buscar`):** Inicia en `funcionHash(codigo)` y recorre con `while (tabla[indice] != null && intentos < TAM)` comparando códigos, avanzando circularmente y llevando el conteo de `intentos` para evitar ciclos infinitos}.
- **TODO 4 (`busquedaSecuencial`):** Recorre `Producto[]` de inicio a fin con un ciclo `for` y retorna el producto si coincide el código (o `null` si no se encuentra).
- **TODO 5 (`busquedaBinaria`):** Implementa la búsqueda binaria sobre el arreglo ordenado usando límites (`izq`/`inicio`, `der`/`fin`) y el punto medio para comparar con `arr[mid].getCodigo()`.
- **TODO 6 (`Duelo de Velocidad`):** Mide en nanosegundos con `System.nanoTime()` la ejecución de `busquedaBinaria` y `tablaHash.buscar`, sumándose al ejemplo ya provisto para `busquedaSecuencial` en la Opción 3 del menú.

## Uso en Consola

Al ejecutar `Main`, se despliega el menú principal:
1. **Cargar 10,000 productos de prueba:** Genera códigos crecientes mediante `codigoGenerado += (i % 5) + 1`, los guarda en `arregloProductos` y los inserta en `tablaHash`.
2. **Ver los primeros 15 productos:** Muestra los primeros 15 registros cargados para consultar códigos de ejemplo.
3. **Buscar producto (Duelo de Velocidad):** Solicita un código, ejecuta la búsqueda secuencial, binaria y por tabla hash, muestra el resultado y reporta los tiempos en nanosegundos (`ns`).
4. **Ver estadísticas de la Tabla Hash:** Imprime `TAM`, el total de productos guardados y el total de colisiones ocurridas.
5. **Salir:** Finaliza la ejecución del programa.

## Evidencia de Ejecución y Análisis de Resultados

Durante la prueba en consola se cargaron los **10,000 productos** (generando códigos crecientes hasta el **30000**), se consultó el código **36** (`Producto [Codigo=36, Nombre=Producto #13, Precio $18.0]`) y se revisaron las estadísticas de la tabla hash con `TAM = 10007`.

### Tiempos del Duelo de Búsqueda (Código `36`)

- **Tiempo Secuencial:** `29800 ns`
- **Tiempo Binaria:** `11300 ns`
- **Tiempo Tabla Hash:** `7400 ns`

**¿Por qué se dan estos tiempos?**
- La **Tabla Hash** fue la más rápida (`7400 ns`) porque calcula directamente el índice inicial (`36 % 10007 = 36`) y localiza el elemento sin recorrer gran parte del arreglo.
- La **Búsqueda Binaria** (`11300 ns`) es más rápida que la secuencial porque el arreglo está ordenado por código y en cada paso descarta aproximadamente la mitad del rango de búsqueda.
- La **Búsqueda Secuencial** (`29800 ns`) fue la más lenta en esta medición al avanzar elemento por elemento hasta encontrar la coincidencia.

### Estadísticas de la Tabla Hash (`TAM = 10007`)

- **Tamaño del arreglo (`TAM`):** `10007`
- **Productos guardados:** `10000`
- **Colisiones ocurridas:** `9982`

**¿Por qué ocurrieron `9982` colisiones?**
- Con `10000` elementos en un arreglo de tamaño `10007`, el **factor de carga** es cercano al **99.9%** (`10000 / 10007`), lo que significa que casi todas las casillas están ocupadas.
- Además, los códigos se generan de forma creciente (`codigoGenerado += (i % 5) + 1`), lo que favorece agrupamientos (*clustering*) al aplicar exploración lineal: cuando una casilla está ocupada, la inserción avanza circularmente `(indice + 1) % TAM` y suma colisiones hasta encontrar un espacio libre.

## Análisis del Cambio de `TAM` (`15013` vs. `10007`)

Al modificar `TAM` de `15013` a `10007` para 10,000 elementos:
- **Factor de carga:** Aumenta de ~66.6% (`10000 / 15013`) a ~99.9% (`10000 / 10007`), dejando muy pocas casillas libres.
- **Colisiones:** Se incrementan notablemente porque hay mayor probabilidad de caer en posiciones ocupadas y formarse agrupamientos (*clustering*) con exploración lineal.
- **Tiempos de búsqueda:** Al haber más colisiones y recorridos lineales más largos para localizar o descartar un código, el tiempo de búsqueda en la tabla hash tiende a crecer frente a un factor de carga menor, mientras que la búsqueda binaria mantiene su comportamiento logarítmico sobre el arreglo ordenado y la secuencial sigue siendo lineal.
