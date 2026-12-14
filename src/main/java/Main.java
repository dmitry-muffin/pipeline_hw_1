import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Main {
    static final String[] HTTP_STATUS_LINES = {
            "200 OK — запрос успешно обработан",
            "201 Created — ресурс создан",
            "400 Bad Request — некорректный запрос",
            "404 Not Found — ресурс не найден",
            "500 Internal Server Error — внутренняя ошибка сервера"
    };

    static String statusCodesResponse() {
        return "Пять базовых HTTP-кодов ответа:\n" + String.join("\n", HTTP_STATUS_LINES) + "\n";
    }

    static HttpServer createServer(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/status-codes", exchange -> {
            byte[] response = statusCodesResponse().getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
            exchange.sendResponseHeaders(200, response.length);
            try (var body = exchange.getResponseBody()) {
                body.write(response);
            }
        });
        server.createContext("/health", exchange -> {
            byte[] response = "OK\n".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
            exchange.sendResponseHeaders(200, response.length);
            try (var body = exchange.getResponseBody()) {
                body.write(response);
            }
        });
        return server;
    }

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = createServer(port);
        server.start();
        System.out.println("HTTP server started on port " + port);
    }
}
