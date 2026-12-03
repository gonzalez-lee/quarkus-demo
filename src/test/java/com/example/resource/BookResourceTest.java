package com.example.resource;

import com.example.entity.Book;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class BookResourceTest {

    @Test
    public void testCreateAndGetBook() {
        // 创建图书
        given()
            .contentType("application/json")
            .body("{\"title\":\"Test Book\",\"author\":\"Test Author\",\"isbn\":\"1234567890\"}")
        .when()
            .post("/api/books")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("title", is("Test Book"))
            .body("available", is(true));

        // 获取所有图书
        given()
        .when()
            .get("/api/books")
        .then()
            .statusCode(200)
            .body("size()", is(1));
    }

    @Test
    public void testUpdateBook() {
        // 创建图书
        Long id = given()
            .contentType("application/json")
            .body("{\"title\":\"Old Title\",\"author\":\"Old Author\",\"isbn\":\"0987654321\"}")
        .when()
            .post("/api/books")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 更新图书
        given()
            .contentType("application/json")
            .body("{\"title\":\"New Title\",\"author\":\"New Author\",\"isbn\":\"0987654321\",\"available\":false}")
        .when()
            .put("/api/books/{id}", id)
        .then()
            .statusCode(200)
            .body("title", is("New Title"))
            .body("available", is(false));
    }

    @Test
    public void testDeleteBook() {
        // 创建图书
        Long id = given()
            .contentType("application/json")
            .body("{\"title\":\"Delete Me\",\"author\":\"Test Author\",\"isbn\":\"1112223334\"}")
        .when()
            .post("/api/books")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 删除图书
        given()
        .when()
            .delete("/api/books/{id}", id)
        .then()
            .statusCode(204);

        // 验证删除
        given()
        .when()
            .get("/api/books/{id}", id)
        .then()
            .statusCode(404);
    }
}
