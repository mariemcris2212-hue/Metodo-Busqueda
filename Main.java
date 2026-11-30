import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int TOTAL_PRODUCTOS = 10000;
        Producto[] arregloProductos = new Producto[TOTAL_PRODUCTOS];
        TablaHash tablaHash = new TablaHash();
        boolean datosCargados = false;
        int opcion = 0;

        do {
            System.out.println("\n=== MINI-BUSCADOR DE PRODUCTOS ===");
            System.out.println("1. Cargar 10,000 productos de prueba");
            System.out.println("2. Ver los primeros 15 productos (para ver códigos de ejemplo)");
            System.out.println("3. Buscar producto (Duelo de Velocidad)");
            System.out.println("4. Ver estadísticas de la Tabla Hash");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    tablaHash = new TablaHash();
                    int codigoGenerado = 0;
                    for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
                        // Genera códigos siempre crecientes (ordenados para la binaria)
                        // pero con saltos variables para provocar colisiones reales en la Tabla Hash
                        codigoGenerado += (i % 5) + 1;
                        Producto p = new Producto(codigoGenerado, "Producto #" + (i + 1), 15.0 + (i * 0.25));
                        arregloProductos[i] = p;
                        tablaHash.insertar(p);
                    }
                    datosCargados = true;
                    System.out.println("¡Se cargaron 10,000 productos correctamente!");
                    System.out.println("Último código generado: " + codigoGenerado);
                    break;

                case 2:
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opción 1).");
                        break;
                    }
                    System.out.println("\n--- PRIMEROS 15 PRODUCTOS ---");
                    for (int i = 0; i < 15; i++) {
                        System.out.println(arregloProductos[i]);
                    }
                    break;

                case 3:
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opción 1).");
                        break;
                    }
                    System.out.print("Ingresa el código a buscar (ej. 30000 - 99999): ");
                    int buscarCod = sc.nextInt();
                    sc.nextLine();

                    // 1. BÚSQUEDA SECUENCIAL (Ejemplo ya hecho)
                    long inicioSec = System.nanoTime();
                    Producto resSec = busquedaSecuencial(arregloProductos, buscarCod);
                    long finSec = System.nanoTime();
                    long tiempoSec = finSec - inicioSec;

                    // 2. BÚSQUEDA BINARIA
                    // TODO 6a: Mide el tiempo igual que en la secuencial llamando a busquedaBinaria(...)
                    long inicioBin = System.nanoTime();
                    Producto resBin = busquedaBinaria(arregloProductos, buscarCod);
                    long finBin = System.nanoTime();
                    long tiempoBin = finBin - inicioBin;

                    // 3. BÚSQUEDA POR TABLA HASH
                    // TODO 6b: Mide el tiempo igual que en la secuencial llamando a tablaHash.buscar(...)
                    long inicioHash = System.nanoTime();
                    Producto resHash = tablaHash.buscar(buscarCod);
                    long finHash = System.nanoTime();
                    long tiempoHash = finHash - inicioHash;

                    // Mostrar resultados
                    System.out.println("\n--- RESULTADOS DEL DUELO ---");
                    if (resSec != null) {
                        System.out.println("Encontrado: " + resSec);
                        System.out.println("Índice inicial en Tabla Hash: [" + tablaHash.funcionHash(buscarCod) + "]");
                    } else {
                        System.out.println("Producto NO encontrado.");
                    }
                    System.out.println("Tiempo Secuencial : " + tiempoSec + " ns");
                    System.out.println("Tiempo Binaria    : " + tiempoBin + " ns");
                    System.out.println("Tiempo Tabla Hash : " + tiempoHash + " ns");
                    break;

                case 4:
                    System.out.println("\n--- ESTADÍSTICAS TABLA HASH ---");
                    System.out.println("Tamaño del arreglo (TAM) : " + tablaHash.getTam());
                    System.out.println("Productos guardados      : " + tablaHash.getTotalElementos());
                    System.out.println("Colisiones ocurridas     : " + tablaHash.getTotalColisiones());
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);

        sc.close();
    }

    public static Producto busquedaSecuencial(Producto[] arr, int codigo) {
        // TODO 4: Recorre el arreglo 'arr' con un ciclo for
        // Si arr[i].getCodigo() == codigo, retorna arr[i].
        // Si termina el ciclo, retorna null.
        for(int i=0;i<arr.length;i++){
            if(arr[i].getCodigo() == codigo){
                return arr[i];
            }
        }
        return null;
    }

    public static Producto busquedaBinaria(Producto[] arr, int codigo) {
        // TODO 5: Implementa la búsqueda binaria usando inicio = 0, fin = arr.length - 1
        // Recuerda comparar con arr[medio].getCodigo()
        int izq = 0;               // inicio del rango
        int der = arr.length - 1;  // fin del rango

        while (izq <= der){
            int mid = (izq + der) / 2; // posición central

            if (arr[mid].getCodigo() == codigo){
                return arr[mid];        // encontrada
            }
            else if (arr[mid].getCodigo() < codigo){
                izq = mid + 1;     // buscar en la mitad derecha
            }
            else{
                der = mid - 1;     // buscar en la mitad izquierda
            }
        }

        return null;                 // no existe
    }
}