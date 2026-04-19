package Utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiManager {

    private static final Logger log = LoggerFactory.getLogger(ApiManager.class);

    public ApiManager(String baseURI) {
        RestAssured.baseURI = baseURI;
    }


    public static Response getAllProducts(String endpoint, int statuscode) {
        return given()
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .statusCode(statuscode)
                .log().all()
                .extract()
                .response();
    }

    public static Response getOneProduct(String endpoint, int statuscode, int id) {
        return given()
                .log().all()
                .pathParam("id", id)
                .when()
                .get(endpoint)
                .then()
                .statusCode(statuscode)
                .log().all()
                .extract()
                .response();
    }

    public static Response createPost(String endpoint, String body, Map<String, String> headers, int statusCode) {

        return given()
                .log().all()
                .headers(headers)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .statusCode(statusCode)
                .extract()
                .response();
    }

    public static Response putPost(String endpoint, String body,int id, Map<String, String> headers, int statuscode) {
        return given()
                .log().all()
                .headers(headers)
                .body(body)
                .pathParam("id",id)
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .statusCode(statuscode)
                .extract()
                .response();
    }

    public static Response postEmailAvailability(String endpoint, String body, Map<String, String> headers,int statuscode) {
        return given()
                .log().all()
                .headers(headers)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .statusCode(statuscode)
                .extract()
                .response();
    }
}
