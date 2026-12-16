package com.jsonplaceholder.project.api.clients;

import com.jsonplaceholder.project.models.UserData;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient {

    public static Response getAllUsers(){
        return given()
                .when()
                .get("/users");
    }

    public static Response getUserById(int id){
        return given()
                .when()
                .get("/users/" + id);
    }

    public static Response createUser(UserData user){
        return given()
                .body(user)
                .when()
                .post("/users");
    }

    public static Response updateUser(UserData user){
        return given()
                .body(user)
                .when()
                .put("/users/1");
    }
}
