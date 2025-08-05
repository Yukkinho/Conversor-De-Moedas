import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaApi {

    public void consultarApi ( String moedaOrigem, String moedaDestino, float moedaQuantidade) {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/12c27b323c98daf1dc13fda7/pair/"
                        + moedaOrigem + "/" + moedaDestino + "/" + moedaQuantidade))
                .build();

        try {

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            ValoresConvertidos resultado = new Gson().fromJson(response.body(), ValoresConvertidos.class);

            System.out.println("Taxa de conversão: " + resultado.conversation_rate());
            System.out.println("Valor convertido: " + resultado.conversion_result());

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

    }

    }
