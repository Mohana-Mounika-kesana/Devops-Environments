# Calculator

## Run the backend

Java 17 or newer and Maven are required. From the project root, start the HTTP API:

```powershell
mvn spring-boot:run
```

The API listens on `http://localhost:8080`. The calculator frontend can send a
`POST` request to `/api/calculator/calculate` with JSON such as:

```json
{"operand1": 5, "operator": "+", "operand2": 3}
```

The response contains the result, for example `{"result":8.0}`. Invalid
calculations return HTTP 400 with a JSON `message`.