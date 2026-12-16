package com.jsonplaceholder.project.tests;

import com.jsonplaceholder.project.api.clients.UserClient;
import com.jsonplaceholder.project.api.spec.Specifications;
import com.jsonplaceholder.project.models.AddressData;
import com.jsonplaceholder.project.models.CompanyData;
import com.jsonplaceholder.project.models.GeoData;
import com.jsonplaceholder.project.models.UserData;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("API тесты для ресурса /users")
public class UsersTest {

    @Test
    @DisplayName("Получение пользователя с ID = 1, возвращает корректные данные")
    public void shouldReturnUserById() {
        Specifications.installSpecification(Specifications.requestSpecification(), Specifications.responseSpecification(200));
        Response response = UserClient.getUserById(1);
        UserData user = response.then()
                .extract().as(UserData.class);

        assertAll("Проверка полей пользователя",
                () -> assertNotNull(user, "Объект пользователя не должен быть null"),
                () -> assertEquals(1, user.getId()),
                () -> assertEquals("Leanne Graham",user.getName()),
                () -> assertEquals("Bret", user.getUsername()),
                () -> assertEquals("Sincere@april.biz", user.getEmail()),
                () -> assertNotNull(user.getAddress()),
                () -> assertNotNull(user.getCompany())
        );

    }

    @Test
    @DisplayName("Получение список пользователей, возвращает корректные данные")
    public void getUsers() {
        Specifications.installSpecification(Specifications.requestSpecification(), Specifications.responseSpecification(200));
        List<UserData> users = UserClient.getAllUsers()
                .then()
                .extract().as(new TypeRef<List<UserData>>() {
                });


        assertAll("Проверка списка пользователей",
                () -> assertNotNull(users),
                () -> assertEquals(10, users.size(), "Ожидалось 10 пользователей"),
                () -> assertTrue(users.stream().allMatch(x -> x.getId() != null), "У всех пользователей должно быть id"),
                () -> assertTrue(users.stream().allMatch(x -> x.getName() != null), "У всех пользователей должно быть имя"),
                () -> assertTrue(users.stream().allMatch(x -> x.getEmail() != null), "У всех пользователей должен быть email"),
                () -> assertEquals(10, users.stream().map(UserData::getId).distinct().count(), "У всех пользователей должен быть уникальный id")
        );
    }

    @Test
    @DisplayName("Проврека несуществующего пользователя")
    public void getNotExistentUser(){
        Specifications.installSpecification(Specifications.requestSpecification(), Specifications.responseSpecification(404));

        UserData user = UserClient.getUserById(-1)
                .then().extract().as(UserData.class);

        assertAll("Проверка несуществующего пользователя",
                () -> assertNull(user.getName()),
                () -> assertNull(user.getId()),
                () -> assertNull(user.getEmail())
        );
    }

    @Test
    @DisplayName("Проверка создания юзера")
    public void createUser(){
        Specifications.installSpecification(Specifications.requestSpecification(), Specifications.responseSpecification(201));
        UserData user = new UserData(220,"Danil","silius","silius@mail.com", new AddressData("dqdqdwqdq","wwdq", "efwfew", "fewefew", new GeoData("4342434","3432434")), "89081983833", "-", new CompanyData("efefw", "fwefewf", "fewfwew"));

        UserData userResponse =  UserClient.createUser(user).then().extract().as(UserData.class);

        assertAll("Проверка созданного пользователя",
                () -> assertEquals(user.getName(), userResponse.getName()),
                () -> assertEquals(user.getUsername(), userResponse.getUsername()),
                () -> assertEquals(user.getEmail(), userResponse.getEmail()),
                () -> assertEquals(user.getAddress().getCity(), userResponse.getAddress().getCity())
        );
    }
}
