import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Para una mejor experiencia, presiona las teclas Ctrl+Shift+comilla.");
        Scanner lectura = new Scanner(System.in);
        Tipos_de_Cambio consulta = new Tipos_de_Cambio();
        while (true) {
            // Simulación de limpiar pantalla (muchos saltos de línea)
            for (int i = 0; i < 10; i++) System.out.println();
            System.out.println("\u001B[36m╔══════════════════════════════════════╗\u001B[0m");
            System.out.println("\u001B[33m║      CONVERSOR DE MONEDAS ALURA      ║\u001B[0m");
            System.out.println("\u001B[36m╚══════════════════════════════════════╝\u001B[0m");
            System.out.println("\u001B[32mSeleccione una opción (o escriba 'salir' para terminar):\u001B[0m");
            System.out.println("\u001B[35m  1. Dólar USD → Peso Chileno\u001B[0m");
            System.out.println("\u001B[35m  2. Peso Chileno → Dólar USD\u001B[0m");
            System.out.println("\u001B[35m  3. Dólar USD → Peso Brasileño\u001B[0m");
            System.out.println("\u001B[35m  4. Peso Brasileño → Dólar USD\u001B[0m");
            System.out.println("\u001B[35m  5. Dólar USD → Peso Colombiano\u001B[0m");
            System.out.println("\u001B[35m  6. Peso Colombiano → Dólar USD\u001B[0m");
            System.out.println("\u001B[35m  7. Dólar USD → Peso Argentino\u001B[0m");
            System.out.println("\u001B[35m  8. Peso Argentino → Dólar USD\u001B[0m");
            System.out.println("\u001B[35m  9. ***Administrar archivos JSON generados\u001B[0m");
            System.out.println("\u001B[36m════════════════════════════════════════\u001B[0m");
            System.out.println("\u001B[32mEscriba el número de opción y presione Enter.\u001B[0m");
            try {
                String opcion = lectura.nextLine();

                if (opcion.equalsIgnoreCase("salir")) {
                    System.out.println("\u001B[31mSaliendo de la aplicación. ¡Gracias por usar el conversor!\u001B[0m");
                    break;
                }

                int numeroDeOpcion = Integer.parseInt(opcion);
                String MonedaDestino;
                String MonedaOrigen;

                if (numeroDeOpcion == 9) {
                    administrarArchivosJson(lectura);
                    continue;
                } else if (numeroDeOpcion == 1) {
                    MonedaOrigen = "USD";
                    MonedaDestino = "CLP";
                } else if (numeroDeOpcion == 2) {
                    MonedaOrigen = "CLP";
                    MonedaDestino = "USD";
                } else if (numeroDeOpcion == 3) {
                    MonedaOrigen = "USD";
                    MonedaDestino = "BRL";
                } else if (numeroDeOpcion == 4) {
                    MonedaOrigen = "BRL";
                    MonedaDestino = "USD";
                } else if (numeroDeOpcion == 5) {
                    MonedaOrigen = "USD";
                    MonedaDestino = "COP";
                } else if (numeroDeOpcion == 6) {
                    MonedaOrigen = "COP";
                    MonedaDestino = "USD";
                } else if (numeroDeOpcion == 7) {
                    MonedaOrigen = "USD";
                    MonedaDestino = "ARS";
                } else if (numeroDeOpcion == 8) {
                    MonedaOrigen = "ARS";
                    MonedaDestino = "USD";
                } else
                    throw new RuntimeException("Opción no válida");

                System.out.println("Ingrese el monto que desea transformar:");
                double montoCambio = Double.parseDouble(lectura.nextLine());


                Cambio cambio = consulta.buscaCambio(MonedaOrigen, MonedaDestino, montoCambio);
                // Mostrar el resultado en color y con formato
                System.out.println("\u001B[34m------------------------------------------\u001B[0m");
                System.out.printf("\u001B[36m%.2f %s equivalen a %.2f %s\u001B[0m\n",
                    montoCambio, MonedaOrigen, cambio.getResult(), MonedaDestino);
                System.out.println("\u001B[34m------------------------------------------\u001B[0m");

            } catch (NumberFormatException e) {
                System.out.println("\u001B[31mNúmero no encontrado. Por favor, ingrese una opción válida.\u001B[0m");
            } catch (RuntimeException e) {
                System.out.println("\u001B[31m" + e.getMessage() + "\u001B[0m");
                System.out.println("\u001B[33mEscoja otra opción válida.\u001B[0m");
            }
        }
    }

    // Método para administrar archivos JSON generados
    private static void administrarArchivosJson(Scanner lectura) {
        while (true) {
            System.out.println("\u001B[36m════════════════════════════════════════\u001B[0m");
            System.out.println("\u001B[33mADMINISTRACIÓN DE ARCHIVOS JSON\u001B[0m");
            System.out.println("\u001B[36m════════════════════════════════════════\u001B[0m");
            System.out.println("\u001B[35m  1. Listar archivos JSON generados\u001B[0m");
            System.out.println("\u001B[35m  2. Mostrar contenido de un archivo JSON\u001B[0m");
            System.out.println("\u001B[35m  3. Eliminar un archivo JSON\u001B[0m");
            System.out.println("\u001B[35m  4. Exportar archivo JSON a TXT\u001B[0m");
            System.out.println("\u001B[35m  5. Volver al menú principal\u001B[0m");
            System.out.println("\u001B[36m════════════════════════════════════════\u001B[0m");
            System.out.println("\u001B[32mSeleccione una opción y presione Enter:\u001B[0m");
            String opcion = lectura.nextLine();
            if (opcion.equals("5")) break;
            switch (opcion) {
                case "1":
                    listarArchivosJson();
                    break;
                case "2":
                    mostrarArchivoJson(lectura);
                    break;
                case "3":
                    eliminarArchivoJson(lectura);
                    break;
                case "4":
                    exportarJsonATxt(lectura);
                    break;
                default:
                    System.out.println("\u001B[31mOpción no válida.\u001B[0m");
            }
        }
    }

    private static void listarArchivosJson() {
        java.io.File carpeta = new java.io.File(".");
        String[] archivos = carpeta.list((dir, name) -> name.endsWith(".json"));
        System.out.println("\u001B[34mArchivos JSON generados:\u001B[0m");
        if (archivos == null || archivos.length == 0) {
            System.out.println("\u001B[33mNo hay archivos JSON generados.\u001B[0m");
        } else {
            for (String archivo : archivos) {
                System.out.println("  - " + archivo);
            }
        }
    }

    private static void mostrarArchivoJson(Scanner lectura) {
        java.io.File carpeta = new java.io.File(".");
        String[] archivos = carpeta.list((dir, name) -> name.endsWith(".json"));
        if (archivos == null || archivos.length == 0) {
            System.out.println("\u001B[33mNo hay archivos JSON generados para mostrar.\u001B[0m");
            return;
        }
        System.out.println("\u001B[34mArchivos JSON disponibles para mostrar:\u001B[0m");
        for (int i = 0; i < archivos.length; i++) {
            System.out.println("  " + (i + 1) + ". " + archivos[i]);
        }
        System.out.println("\u001B[32mIngrese el número del archivo que desea mostrar:\u001B[0m");
        try {
            int seleccion = Integer.parseInt(lectura.nextLine());
            if (seleccion < 1 || seleccion > archivos.length) {
                System.out.println("\u001B[31mSelección inválida.\u001B[0m");
                return;
            }
            String nombre = archivos[seleccion - 1];
            java.io.File archivo = new java.io.File(nombre);
            try (java.util.Scanner fileScanner = new java.util.Scanner(archivo)) {
                System.out.println("\u001B[34mContenido de " + nombre + ":\u001B[0m");
                while (fileScanner.hasNextLine()) {
                    System.out.println(fileScanner.nextLine());
                }
            } catch (Exception e) {
                System.out.println("\u001B[31mNo se pudo leer el archivo.\u001B[0m");
            }
        } catch (NumberFormatException e) {
            System.out.println("\u001B[31mEntrada inválida. Debe ingresar un número.\u001B[0m");
        }
    }

    private static void eliminarArchivoJson(Scanner lectura) {
        java.io.File carpeta = new java.io.File(".");
        String[] archivos = carpeta.list((dir, name) -> name.endsWith(".json"));
        if (archivos == null || archivos.length == 0) {
            System.out.println("\u001B[33mNo hay archivos JSON generados para eliminar.\u001B[0m");
            return;
        }
        System.out.println("\u001B[34mArchivos JSON disponibles para eliminar:\u001B[0m");
        for (int i = 0; i < archivos.length; i++) {
            System.out.println("  " + (i + 1) + ". " + archivos[i]);
        }
        System.out.println("\u001B[32mIngrese el número del archivo que desea eliminar, o escriba 'todos' para eliminar todos los archivos JSON:\u001B[0m");
        String entrada = lectura.nextLine();
        if (entrada.equalsIgnoreCase("todos")) {
            int eliminados = 0;
            for (String nombre : archivos) {
                java.io.File archivo = new java.io.File(nombre);
                if (archivo.delete()) eliminados++;
            }
            System.out.println("\u001B[33mSe eliminaron " + eliminados + " archivos JSON.\u001B[0m");
            return;
        }
        try {
            int seleccion = Integer.parseInt(entrada);
            if (seleccion < 1 || seleccion > archivos.length) {
                System.out.println("\u001B[31mSelección inválida.\u001B[0m");
                return;
            }
            String nombre = archivos[seleccion - 1];
            java.io.File archivo = new java.io.File(nombre);
            if (archivo.delete()) {
                System.out.println("\u001B[33mArchivo eliminado correctamente: " + nombre + "\u001B[0m");
            } else {
                System.out.println("\u001B[31mNo se pudo eliminar el archivo: " + nombre + "\u001B[0m");
            }
        } catch (NumberFormatException e) {
            System.out.println("\u001B[31mEntrada inválida. Debe ingresar un número o 'todos'.\u001B[0m");
        }
    }

    // Exportar archivo JSON a TXT
    private static void exportarJsonATxt(Scanner lectura) {
        System.out.println("\u001B[32mIngrese el nombre del archivo JSON a exportar (ejemplo: cambio_123456789.json):\u001B[0m");
        String nombreJson = lectura.nextLine();
        java.io.File archivoJson = new java.io.File(nombreJson);
        if (!archivoJson.exists()) {
            System.out.println("\u001B[31mEl archivo no existe.\u001B[0m");
            return;
        }
        String nombreTxt = nombreJson.replace(".json", ".txt");
        try (
            java.util.Scanner fileScanner = new java.util.Scanner(archivoJson);
            java.io.FileWriter writer = new java.io.FileWriter(nombreTxt)
        ) {
            while (fileScanner.hasNextLine()) {
                writer.write(fileScanner.nextLine() + System.lineSeparator());
            }
            System.out.println("\u001B[33mArchivo exportado correctamente como " + nombreTxt + "\u001B[0m");
        } catch (Exception e) {
            System.out.println("\u001B[31mNo se pudo exportar el archivo.\u001B[0m");
        }
    }
}