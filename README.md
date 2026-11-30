# Java CRUD API

A Spring Boot REST API for managing students in MySQL. [Live API](https://v1-api.adityavyas.com/)

## Run locally

Install Docker with Compose, then run this from the project directory.

```sh
docker compose up
```

Compose builds the API, initializes MySQL, and starts Spring Boot once the database is ready. Open [http://localhost:8080](http://localhost:8080) or check it with curl.

```sh
curl http://localhost:8080/
# {"status":"healthy"}
```

MySQL uses a persistent Docker volume. The default ports are `8080` for the API and `3307` for MySQL. Set `API_PORT` or `MYSQL_PORT` if either port is in use, for example `API_PORT=8081 docker compose up`.

## Endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/` | Check API health |
| `POST` | `/api/students/create` | Create a student and return the generated ID |
| `GET` | `/api/students/get?id={id}` | Get an active student |
| `GET` | `/api/students/getAll` | List active students, with `[]` when empty |
| `PUT` | `/api/students/update?id={id}` | Update name, age, roll number, and subject |
| `PATCH` | `/api/students/delete-soft/{id}` | Mark a student as deleted |
| `DELETE` | `/api/students/delete?id={id}` | Permanently remove a student |

### Try it

```sh
BASE_URL=http://localhost:8080

curl -i -X POST "$BASE_URL/api/students/create" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Asha Patel","email":"asha@example.test","age":20,"rollNo":101,"subject":"Spring Boot"}'

curl "$BASE_URL/api/students/getAll"
```

Create returns `201 Created`. Use the returned `id` in the read, update, and delete URLs. In Postman, use **Body → raw → JSON** for create and update requests.
