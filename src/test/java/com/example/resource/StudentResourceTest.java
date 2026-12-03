package com.example.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class StudentResourceTest {

    @Test
    public void testCreateAndGetStudent() {
        // 创建学生
        given()
            .contentType("application/json")
            .body("{\"name\":\"Test Student\",\"studentId\":\"S12345\",\"email\":\"test@example.com\"}")
        .when()
            .post("/api/students")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("name", is("Test Student"))
            .body("studentId", is("S12345"));

        // 获取所有学生
        given()
        .when()
            .get("/api/students")
        .then()
            .statusCode(200)
            .body("size()", is(1));
    }

    @Test
    public void testUpdateStudent() {
        // 创建学生
        Long id = given()
            .contentType("application/json")
            .body("{\"name\":\"Old Name\",\"studentId\":\"S00001\",\"email\":\"old@example.com\"}")
        .when()
            .post("/api/students")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 更新学生
        given()
            .contentType("application/json")
            .body("{\"name\":\"New Name\",\"studentId\":\"S00001\",\"email\":\"new@example.com\"}")
        .when()
            .put("/api/students/{id}", id)
        .then()
            .statusCode(200)
            .body("name", is("New Name"))
            .body("email", is("new@example.com"));
    }

    @Test
    public void testDeleteStudent() {
        // 创建学生
        Long id = given()
            .contentType("application/json")
            .body("{\"name\":\"Delete Me\",\"studentId\":\"S99999\",\"email\":\"delete@example.com\"}")
        .when()
            .post("/api/students")
        .then()
            .statusCode(201)
            .extract().body().jsonPath().getLong("id");

        // 删除学生
        given()
        .when()
            .delete("/api/students/{id}", id)
        .then()
            .statusCode(204);

        // 验证删除
        given()
        .when()
            .get("/api/students/{id}", id)
        .then()
            .statusCode(404);
    }
}
