package org.example.Api;

import Utils.ApiManager;
import io.restassured.response.Response;
import org.example.login.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class ApiTest extends BaseTest {

    private final ApiManager api = new ApiManager("https://api.escuelajs.co/api/v1/");

    @Test
    public void getAllProducts() {

        Response response = ApiManager.getAllProducts("/products", 200);
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test
    public void getOneProduct() {

        Response response = ApiManager.getOneProduct("/products/{id}", 200, 15);
        Assert.assertEquals(response.statusCode(), 200);
        String title = response.jsonPath().getString("title");
        Assert.assertTrue(title.contains("Classic White Crew Neck T-Shirt"));
        System.out.println("producte title: " + title);

    }


    @Test
    public void createUser() {
        String body = "{\n" +
                "  \"name\": \"Nicolas\",\n" +
                "  \"email\": \"nico@gmail.com\",\n" +
                "  \"password\": \"1234\",\n" +
                "  \"avatar\": \"https://picsum.photos/800\"\n" +
                "}";
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        Response response = ApiManager.createPost("/users", body, headers, 201);
        Assert.assertEquals(response.statusCode(), 201);
        String email = response.jsonPath().getString("email");
        Assert.assertTrue(email.contains("nico@gmail.com"));
        System.out.println("user email " + email);
    }

    @Test
    public void updateUser() {
        String body = "{\n" +
                "\"email\": \"mariam@mail.com\",\n" +
                "\"name\": \"mariam\"\n" +
                "}";
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        Response response = ApiManager.putPost("/users/{id}", body, 116, headers, 200);
        Assert.assertEquals(response.statusCode(), 200);

        int id = response.jsonPath().getInt("id");
        Assert.assertEquals(id, 116);
        System.out.println("user id :" + id);

        String email = response.jsonPath().getString("email");
        Assert.assertTrue(email.contains("mariam@mail.com"));
        System.out.println("user email : " + email);

        String name = response.jsonPath().getString("name");
        Assert.assertTrue(name.contains("mariam"));
        System.out.println("user name :" + name);
    }

    @Test
    public void checkEmailAvailability() {
        String body = "{\n" +
                "\"email\": \"mariam@mail.com\"\n" +
                "}";
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        Response response = ApiManager.postEmailAvailability("/users/is-available", body, headers, 201);
        Assert.assertEquals(response.statusCode(), 201);

        Assert.assertFalse(response.jsonPath().getBoolean("isAvailable"));

    }

}
