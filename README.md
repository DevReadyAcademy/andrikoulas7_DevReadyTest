# Java Spring Boot API

> 🚧 **Project in progress...**  
> This is a simple Java Spring Boot REST API for managing TODO items.

## Features

- RESTful API for TODO items
- Supports `GET` and `POST` requests
- Easy to run locally for development and testing

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.6+
- (Optional) [Postman](https://www.postman.com/) or [curl](https://curl.se/)

### Setup and Run

Clone the repository and start the application:

```bash
git clone https://github.com/andrikoulas7/DevReadyTest.git
cd DevReadyTest
mvn spring-boot:run
```

The server will start at `http://localhost:8080`.

### API Endpoints

#### Get all TODOs

```http
GET /todo
```

#### Add a new TODO

```http
POST /todo
Content-Type: application/json

{
  "title": "Sample task",
  "completed": false
}
```

### Testing the API

You can use [Postman](https://www.postman.com/) or `curl` to test the endpoints.  
Example using `curl`:

```bash
curl -X POST http://localhost:8080/todo \
  -H "Content-Type: application/json" \
  -d '{"title": "Learn Spring Boot", "completed": false}'
```

## License

This project is open source. See [LICENSE](LICENSE) for details.

---

_Still under development. Contributions are welcome!_
