# HTTP status codes

Небольшое Java-приложение предоставляет HTTP API с пятью распространёнными кодами ответа.

- `200 OK` — запрос успешно обработан;
- `201 Created` — ресурс создан;
- `400 Bad Request` — некорректный запрос;
- `404 Not Found` — ресурс не найден;
- `500 Internal Server Error` — внутренняя ошибка сервера.

## Запуск приложения

Требуются JDK 17 или новее и Maven.

```bash
mvn package
java -jar target/pipeline_hw_1-1.0-SNAPSHOT.jar
```

Проверка API: `curl http://localhost:8080/status-codes`. Endpoint `/health` отвечает `OK`.

## Docker

Dockerfile использует многоэтапную сборку: на первом этапе Maven собирает приложение и запускает тесты, а в итоговом образе остаются только JRE и исполняемый JAR.

После публикации workflow в GHCR скачайте и запустите образ:

```bash
docker pull ghcr.io/dmitry-muffin/pipeline_hw_1:latest
docker run --rm ghcr.io/dmitry-muffin/pipeline_hw_1:latest
```

API будет доступно на `http://localhost:8080/status-codes`.

При необходимости пакет в GHCR нужно сделать общедоступным в настройках пакета. Для сборки локально из корня проекта:

```bash
docker build -t http-status-codes:local .
docker run --rm http-status-codes:local
```

## GitHub Actions и деплой

Workflow `.github/workflows/ci-cd.yml` запускается на `push` и `pull_request` и выполняет проверки Gitleaks, CodeQL (SAST), Trivy (SCA), unit-тесты и E2E-проверку собранного контейнера. После успешной проверки на `push` публикует образ в GHCR с тегами ветки, полного SHA коммита и `latest` для ветки по умолчанию. В `main` после публикации запускается Ansible-деплой на сервер и проверка HTTP endpoint. Второй запуск playbook проверяет идемпотентность.

Для деплоя в GitHub Actions Secrets должны быть заданы `DEPLOY_HOST`, `DEPLOY_USER`, `DEPLOY_SSH_KEY` и `DEPLOY_KNOWN_HOSTS`; `DEPLOY_PORT` необязателен и по умолчанию равен `22`. Приватный ключ должен быть без passphrase, поскольку workflow использует его в автоматическом SSH-подключении. Сервер должен работать под Ubuntu/Debian с systemd и Python 3; playbook устанавливает Docker Engine и SDK, если они отсутствуют, затем включает и запускает службу Docker. Пользователю деплоя нужны права `sudo` без запроса пароля. Из GitHub Actions должны быть доступны SSH-порт и порт 8080 для HTTP smoke test. Не храните приватный ключ или пароль в репозитории.

Playbook и безопасный inventory-шаблон находятся в `ansible/`. Настройка требует SSH-ключа, а не пароля.
