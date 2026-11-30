package com.jsonplaceholder.project.api.tests;

import com.jsonplaceholder.project.api.spec.Specifications;
import com.jsonplaceholder.project.api.models.UserData;
import io.restassured.common.mapper.TypeRef;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("API тесты для ресурса /users")
public class UsersTest {

    @Test
    @DisplayName("Получение пользователя с ID = 1, возвращает корректные данные")
    public void shouldReturnUserById() {
        Specifications.installSpecification(Specifications.requestSpecification(), Specifications.responseSpecification(200));
        UserData user = given()
                .when()
                .get("/users/1")
                .then().log().all()
                .extract().as(UserData.class);


        assertAll("Проверка полей пользователя",
                () -> assertNotNull(user, "Объект пользователя не должен быть null"),
                () -> assertEquals(1, user.getId())
        );

    }

    @Test
    @DisplayName("Получение список пользователей, возвращает корректные данные")
    public void getUsers() {
        Specifications.installSpecification(Specifications.requestSpecification(), Specifications.responseSpecification(200));
        List<UserData> users = given()
                .when()
                .get("/users")
                .then().log().all()
                .extract().as(new TypeRef<List<UserData>>() {
                });


        assertAll("Проверка списка пользователей",
                () -> assertNotNull(users),
                () -> assertEquals(10, users.size(), "Ожидалось 10 пользователей"),
                () -> assertTrue(users.stream().allMatch(x -> x.getId() != null), "У всех пользователей должно быть id")
        );

    }
}
