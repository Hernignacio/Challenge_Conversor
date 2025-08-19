import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Tipos_de_Cambio {
    public Cambio buscaCambio(String MonedaOrigen, String MonedaDestino, double montoCambio) {

        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/b550b7ac4fd8f0729eddbc08/pair/" + MonedaOrigen + "/" + MonedaDestino + "/" + montoCambio);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            Gson gson = new GsonBuilder().create();
            // Validar si la respuesta es un objeto JSON
            if (!json.trim().startsWith("{")) {
                if (json.toLowerCase().contains("amount") || json.toLowerCase().contains("limit") || json.toLowerCase().contains("too large") || json.toLowerCase().contains("exceeds")) {
                    throw new RuntimeException("monto superior al limite");
                } else if (json.toLowerCase().contains("404") || json.toLowerCase().contains("not found") || json.toLowerCase().contains("<html>")) {
                    throw new RuntimeException("No se pudo obtener el tipo de cambio. Intente con un monto menor o verifique la conexión.");
                } else {
                    throw new RuntimeException("No se pudo obtener el tipo de cambio.");
                }
            }
            CambioOmdb miCambioOmdb = gson.fromJson(json, CambioOmdb.class);
            Cambio cambio = new Cambio(miCambioOmdb, montoCambio);
            double LIMITE_MAXIMO = 9999999999999.9; // Limite aumentado para permitir montos mucho mayores
            double montoTransformado = cambio.getResult();

            if (montoTransformado > LIMITE_MAXIMO) {
                throw new IllegalArgumentException("El monto es demasiado grande. El límite es " + LIMITE_MAXIMO + ".");
            }

            Generador generador = new Generador();
            generador.guardarJson(cambio);

            return cambio; // Retornar el objeto Cambio correctamente
        } catch (Exception e) {
            // Si el mensaje de la excepción es el error genérico de la API, mostrar solo el mensaje amigable
            if (e.getMessage() != null && e.getMessage().contains("No se pudo obtener el tipo de cambio. Intente con un monto menor o verifique la conexión.")) {
                throw new RuntimeException("No se pudo obtener el tipo de cambio. Intente con un monto menor o verifique la conexión.");
            }
            // Para otros errores, mostrar el mensaje real
            throw new RuntimeException("No se pudo obtener el tipo de cambio: " + e.getMessage());
        }
    }
}
