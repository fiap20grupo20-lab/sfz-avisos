# sfz-avisos

Sus Fila Zero - Notificações aos pacientes.

## Requisitos

- Java 21
- Maven 3.8+

## Executar

```bash
mvn spring-boot:run
```

## Endpoints

- `GET /health` — retorna `{"status":"UP"}` quando o servidor está disponível.
- Swagger UI: `http://localhost:8085/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8085/v3/api-docs`

## Testes

```bash
mvn test
```
