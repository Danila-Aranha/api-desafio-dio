package tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ProductTests {

    @Test
    public void testGetProducts() {
        RestAssured.baseURI = "https://fakestoreapi.com";

        given()
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void testGetProductById() {
        RestAssured.baseURI = "https://fakestoreapi.com";

        given()
                .when()
                .get("/products/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .log().all();
    }
}
