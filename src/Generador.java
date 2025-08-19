import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;


public class Generador {

        public void guardarJson(Cambio cambio) throws IOException {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String nombreArchivo = "cambio_" + System.currentTimeMillis(); // Genera un nombre único basado en la hora actual
            // Asegúrate de que el nombre del archivo no contenga caracteres no válidos
            nombreArchivo = nombreArchivo.replaceAll("[^a-zA-Z0-9_]","_"); // Reemplaza caracteres no válidos por guiones bajos
            nombreArchivo += ".json";
            FileWriter escritura = new FileWriter(nombreArchivo);
            // Estructura mejorada para el JSON
            escritura.write(gson.toJson(new JsonCambio(cambio, nombreArchivo)));
            escritura.close();
        }

        // Clase interna para estructurar el JSON
        private static class JsonCambio {
            String Bienvenida;
            String id;
            String fecha;
            String estado;
            Double montoOriginal;
            String monedaOrigen;
            String monedaDestino;
            Double tasaCambio;
            Double resultado;

            public JsonCambio(Cambio cambio, String id) {
                this.Bienvenida = "¡Gracias por usar el conversor de monedas Alura! Has convertido " + cambio.getMontoOriginal() + " " + cambio.getBaseCode() + " a " + cambio.getTargetCode() + " el " + cambio.getFecha().substring(0,10) + ".";
                this.id = id.replace(".json", "");
                this.fecha = cambio.getFecha();
                this.estado = cambio.getEstado();
                this.montoOriginal = cambio.getMontoOriginal();
                this.monedaOrigen = cambio.getBaseCode();
                this.monedaDestino = cambio.getTargetCode();
                this.tasaCambio = cambio.getRateDouble();
                this.resultado = cambio.getResult();
            }
        }
    }
