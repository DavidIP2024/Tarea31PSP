
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Scanner;

public class InspectorHTTP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una URL: ");
        String url = sc.nextLine().trim();

        try {

            URI direccion = URI.create(url);

            if (!direccion.isAbsolute() ||
                    (!direccion.getScheme().equalsIgnoreCase("http")
                            && !direccion.getScheme().equalsIgnoreCase("https"))) {

                System.out.println("Error: la URL debe comenzar por http:// o https://");
                return;
            }

            HttpClient cliente = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(4))
                    .followRedirects(HttpClient.Redirect.NEVER)
                    .build();

            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(direccion)
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            HttpResponse<String> respuesta = cliente.send(
                    peticion,
                    HttpResponse.BodyHandlers.ofString()
            );

            int codigo = respuesta.statusCode();

            System.out.println("\n--- RESULTADO DE LA PETICIÓN ---");

            System.out.println("Código de estado: " + codigo);

            if (codigo >= 200 && codigo < 300) {
                System.out.println("Significado: Éxito");

            } else if (codigo >= 300 && codigo < 400) {
                System.out.println("Significado: Redirección");

            } else if (codigo >= 400 && codigo < 500) {
                System.out.println("Significado: Error del cliente");

            } else if (codigo >= 500 && codigo < 600) {
                System.out.println("Significado: Error del servidor");

            } else {
                System.out.println("Significado: Código no clasificado");
            }

            String cuerpo = respuesta.body();

            System.out.println("Número de caracteres: " + cuerpo.length());

            if (codigo == 200) {

                Files.writeString(
                        Path.of("pagina.html"),
                        cuerpo,
                        StandardCharsets.UTF_8
                );

                System.out.println("HTML guardado en pagina.html");
            }

        } catch (HttpTimeoutException e) {

            System.out.println("Error: la petición ha superado el tiempo límite de 4 segundos.");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: la URL está mal escrita o no es válida.");

        } catch (IOException e) {

            System.out.println("Error: no se ha podido establecer la conexión o guardar la respuesta.");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Error: la petición ha sido interrumpida.");

        }

        sc.close();
    }
}
