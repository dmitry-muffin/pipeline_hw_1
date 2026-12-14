public class Main {
    static final String[] HTTP_STATUS_LINES = {
            "200 OK — запрос успешно обработан",
            "201 Created — ресурс создан",
            "400 Bad Request — некорректный запрос",
            "404 Not Found — ресурс не найден",
            "500 Internal Server Error — внутренняя ошибка сервера"
    };

    public static void main(String[] args) {
        System.out.println("Пять базовых HTTP-кодов ответа:");
        for (String status : HTTP_STATUS_LINES) {
            System.out.println(status);
        }
    }
}
