import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {

     int port = Integer.parseInt(
    System.getenv().getOrDefault("PORT", "8080")
);

HttpServer server = HttpServer.create(
    new InetSocketAddress("0.0.0.0", port), 0
);
        server.createContext("/", exchange -> {
            byte[] page = Files.readAllBytes(Path.of("index.html"));

            exchange.getResponseHeaders().set(
                "Content-Type", "text/html; charset=utf-8"
            );

            exchange.sendResponseHeaders(200, page.length);

            try (var output = exchange.getResponseBody()) {
                output.write(page);
            }
        });
        server.createContext("/hello", exchange -> {
   String name = new String(
    exchange.getRequestBody().readAllBytes(),
    java.nio.charset.StandardCharsets.UTF_8
     );

     String message = "Hello, " + name + "!"; 

    byte[] reply = message.getBytes(
        java.nio.charset.StandardCharsets.UTF_8
    );

    exchange.getResponseHeaders().set(
        "Content-Type", "text/plain; charset=utf-8"
    );

    exchange.sendResponseHeaders(200, reply.length);

    try (var output = exchange.getResponseBody()) {
        output.write(reply);
    }
});
        server.start();

        System.out.println("Server running! Open http://127.0.0.1:8080");
    }
}