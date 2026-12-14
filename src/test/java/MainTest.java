import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    @Test
    void buildsExpectedStatusCodesResponse() {
        String response = Main.statusCodesResponse();
        assertTrue(response.contains("200 OK"));
        assertTrue(response.contains("201 Created"));
        assertTrue(response.contains("400 Bad Request"));
        assertTrue(response.contains("404 Not Found"));
        assertTrue(response.contains("500 Internal Server Error"));
    }

    @Test
    void statusCodesEndpointReturnsAllFiveCodes() throws Exception {
        HttpServer server = Main.createServer(0);
        server.start();
        try {
            int port = server.getAddress().getPort();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:" + port + "/status-codes"))
                    .GET()
                    .build();
            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            assertEquals(200, response.statusCode());
            assertTrue(response.body().contains("200 OK"));
            assertTrue(response.body().contains("201 Created"));
            assertTrue(response.body().contains("400 Bad Request"));
            assertTrue(response.body().contains("404 Not Found"));
            assertTrue(response.body().contains("500 Internal Server Error"));
        } finally {
            server.stop(0);
        }
    }
}
