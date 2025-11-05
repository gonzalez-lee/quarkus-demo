package com.example.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class BorrowResourceTest {

    @Test
    public void testBorrowAndReturnBook() {
        // 创建图书
        Long bookId = given()
            .contentType("application/json")
            .body("{\"title\":\"Borrow Test\",\"author\":\"Test Author\",\"isbn\":\"5556667778\"}")
        .when()
            .post("/api/books")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 创建学生
        Long studentId = given()
            .contentType("application/json")
            .body("{\"name\":\"Borrower\",\"studentId\":\"B12345\",\"email\":\"borrower@example.com\"}")
        .when()
            .post("/api/students")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 借阅图书
        Long borrowId = given()
            .contentType("application/json")
            .body(String.format("{\"book\":{\"id\":%d},\"student\":{\"id\":%d}}", bookId, studentId))
        .when()
            .post("/api/borrows")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("returned", is(false))
            .extract().body().jsonPath().getLong("id");

        // 验证图书已被借出
        given()
        .when()
            .get("/api/books/{id}", bookId)
        .then()
            .statusCode(200)
            .body("available", is(false));

        // 归还图书
        given()
        .when()
            .put("/api/borrows/{id}/return", borrowId)
        .then()
            .statusCode(200)
            .body("returned", is(true));

        // 验证图书已可用
        given()
        .when()
            .get("/api/books/{id}", bookId)
        .then()
            .statusCode(200)
            .body("available", is(true));
    }

    @Test
    public void testBorrowInvalidBook() {
        // 创建学生
        Long studentId = given()
            .contentType("application/json")
            .body("{\"name\":\"Test Student\",\"studentId\":\"S54321\",\"email\":\"test@example.com\"}")
        .when()
            .post("/api/students")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 尝试借阅不存在的图书
        given()
            .contentType("application/json")
            .body(String.format("{\"book\":{\"id\":99999},\"student\":{\"id\":%d}}", studentId))
        .when()
            .post("/api/borrows")
        .then()
            .statusCode(400)
            .body(is("Book not found"));
    }
}
