import org.json.JSONObject;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class Metodos {
    public static String getClimaAtual(String cidade, String estado) throws Exception {
        String API_KEY = System.getenv("API_KEY");
        String local = cidade + ", " + estado;
        String localFormatado = URLEncoder.encode(local, StandardCharsets.UTF_8);

        String URL = "http://api.weatherapi.com/v1/current.json?key="
                + API_KEY + "&q=" + localFormatado;

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .build();

        HttpClient httpClient = HttpClient.newHttpClient();
        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    public static void imprimirClimaAtual(String dados) {
        JSONObject jsonObject = new JSONObject(dados);

        JSONObject location = jsonObject.getJSONObject("location");
        JSONObject current = jsonObject.getJSONObject("current");
        JSONObject condition = current.getJSONObject("condition");

        String cidade = location.getString("name");
        String estado = location.getString("region");
        String pais = location.getString("country");

        double temperaturaAtual = current.getDouble("temp_c");
        double sensasaoTermica = current.getDouble("feelslike_c");
        String condicao = condition.getString("text");
        int umidade = current.getInt("humidity");
        double vento = current.getDouble("wind_kph");

        System.out.println("=== Clima Atual ===");
        System.out.println("Local: " + cidade + ", " + estado + " - " + pais);
        System.out.println("Temperatura: " + temperaturaAtual + "°C");
        System.out.println("Sensção térmica: " + sensasaoTermica + "°C");
        System.out.println("Condição: " + condicao);
        System.out.println("Umidade: " + umidade + "%");
        System.out.println("Vento: " + vento + " km/h");
    }
}
