import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void printsFiveBasicHttpStatusCodes() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String expected = String.join(System.lineSeparator(),
                "Пять базовых HTTP-кодов ответа:",
                "200 OK — запрос успешно обработан",
                "201 Created — ресурс создан",
                "400 Bad Request — некорректный запрос",
                "404 Not Found — ресурс не найден",
                "500 Internal Server Error — внутренняя ошибка сервера",
                "");
        assertEquals(expected, output.toString(StandardCharsets.UTF_8));
    }
}
