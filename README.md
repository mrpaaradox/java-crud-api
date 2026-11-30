# Java CRUD API

A Spring Boot REST API for creating, reading, updating, and deleting student records in MySQL. It supports both soft and permanent deletion.

## Run locally

Use Java 21 or newer, curl, and either MySQL or Docker with the Compose plugin. The Maven wrapper downloads the configured Maven version on first use.

### Start MySQL

If you already run MySQL locally, create the `student_crud_db` database. Start the application with credentials for an account that can create and update tables in that database.

```sql
CREATE DATABASE IF NOT EXISTS student_crud_db;
```

To run a separate MySQL instance in Docker, create a local `.env` file with values like these. Use your own passwords and keep this file private.

```dotenv
MYSQL_PORT=3307
MYSQL_PASSWORD=replace-with-a-local-app-password
MYSQL_ROOT_PASSWORD=replace-with-a-different-root-password
```

Then start the database and run the API with the same application password.

```sh
docker compose up -d --wait

. ./.env
export SPRING_DATASOURCE_URL="jdbc:mysql://127.0.0.1:${MYSQL_PORT:-3306}/student_crud_db"
export SPRING_DATASOURCE_USERNAME=student_app
export SPRING_DATASOURCE_PASSWORD="$MYSQL_PASSWORD"
./mvnw spring-boot:run
```

Docker stores the data in the `student_mysql_data` named volume. Set the passwords before creating the volume, since MySQL uses those settings when it initializes the database.

For an existing local MySQL instance, set the datasource variables as needed and run `./mvnw spring-boot:run`.

| Variable | Default |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:mysql://localhost:3306/student_crud_db` |
| `SPRING_DATASOURCE_USERNAME` | `root` |
| `SPRING_DATASOURCE_PASSWORD` | Empty |
| `SERVER_PORT` | `8080` |

## Use the API

In Postman, use the method and path from the table. For `POST` and `PUT`, select **Body → raw → JSON** and use the matching example. With curl, start by setting the base URL.

```sh
BASE_URL=http://localhost:8080
```

The VPS hostname is `v1-api.adityavyas.com`. Use the same paths with its HTTPS base URL once the public proxy is active.

| Method | Path | Success | Missing or unavailable |
| --- | --- | --- | --- |
| `GET` | `/` | `200` with the health status | |
| `POST` | `/api/students/create` | `201` with the new student and its generated `id` | |
| `GET` | `/api/students/get?id={id}` | `200` with one active student | `404` for a missing or soft-deleted student |
| `GET` | `/api/students/getAll` | `200` with a JSON array of active students | `404` when the list is empty |
| `PUT` | `/api/students/update?id={id}` | `200` with the updated student | `404` for a missing or soft-deleted student |
| `PATCH` | `/api/students/delete-soft/{id}` | `200` with `Record Deleted` | `404` for a missing or already soft-deleted student |
| `DELETE` | `/api/students/delete?id={id}` | `200` with `Record Deleted` | `404` for a missing student |

### Health check

```sh
curl -i "$BASE_URL/"
```

```json
{"status":"healthy"}
```

### Create a student

Send `name`, `email`, `age`, `rollNo`, and `subject`. The database assigns `id` and the service initializes `deleted` to `false`.

```sh
curl -i -X POST "$BASE_URL/api/students/create" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Asha Patel","email":"asha@example.test","age":20,"rollNo":101,"subject":"Spring Boot"}'
```

An example `201 Created` response follows.

```json
{
  "id": 1,
  "name": "Asha Patel",
  "age": 20,
  "email": "asha@example.test",
  "rollNo": 101,
  "subject": "Spring Boot",
  "deleted": false
}
```

### Read students

Set `STUDENT_ID` to the ID you received from the create response.

```sh
STUDENT_ID=1
curl -i "$BASE_URL/api/students/get?id=$STUDENT_ID"
curl -i "$BASE_URL/api/students/getAll"
```

### Update a student

The update endpoint writes `name`, `age`, `rollNo`, and `subject`. The student ID comes from the `id` query parameter.

```sh
curl -i -X PUT "$BASE_URL/api/students/update?id=$STUDENT_ID" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Asha Patel","age":21,"rollNo":101,"subject":"Spring MVC"}'
```

### Soft-delete a student

Soft deletion sets `deleted` to `true`. The row stays in MySQL and disappears from the read endpoints.

```sh
curl -i -X PATCH "$BASE_URL/api/students/delete-soft/$STUDENT_ID"
```

### Permanently delete a student

This removes the row from MySQL. It also works for a student that was soft-deleted earlier.

```sh
curl -i -X DELETE "$BASE_URL/api/students/delete?id=$STUDENT_ID"
```

## Build and test

The Spring context test uses the configured MySQL database. With MySQL running and the datasource variables set, run the tests and build the executable JAR.

```sh
./mvnw package
java -jar target/crudSpringBootDemo-0.0.1-SNAPSHOT.jar
```

## VPS deployment

Run MySQL with `docker compose up -d --wait` using a private `.env` file. Run the built JAR under PM2 and configure Nginx to proxy the API hostname to the application’s loopback port. Set the Spring datasource variables in the service environment.

```sh
docker compose ps
pm2 status java-crud-api
pm2 logs java-crud-api --lines 50
```
