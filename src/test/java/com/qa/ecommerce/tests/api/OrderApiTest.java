package com.qa.ecommerce.tests.api;

import com.qa.ecommerce.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Order operations. DummyJSON models an order as a "cart"
 * (https://dummyjson.com/docs/carts), so carts stand in for orders here.
 */
public class OrderApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.get("api.base.url");
    }

    @Test(description = "TC_API_101 - GET /carts/{id} returns an order with line items")
    public void getOrder() {
        given()
        .when().get("/carts/1")
        .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("products", not(empty()))
                .body("total", greaterThan(0f))
                .body("totalProducts", greaterThan(0));
    }

    @Test(description = "TC_API_102 - POST /carts/add creates an order (simulated)")
    public void createOrder() {
        String body = "{\"userId\":1,\"products\":[{\"id\":144,\"quantity\":4},{\"id\":98,\"quantity\":1}]}";

        given().contentType(ContentType.JSON).body(body)
        .when().post("/carts/add")
        .then()
                .statusCode(201)
                .body("userId", equalTo(1))
                .body("products", hasSize(2))
                .body("totalProducts", equalTo(2))
                .body("totalQuantity", equalTo(5));
    }

    @Test(description = "TC_API_103 - PUT /carts/{id} updates an order (simulated)")
    public void updateOrder() {
        String body = "{\"merge\":true,\"products\":[{\"id\":1,\"quantity\":1}]}";

        given().contentType(ContentType.JSON).body(body)
        .when().put("/carts/1")
        .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("products", not(empty()));
    }

    @Test(description = "TC_API_104 - DELETE /carts/{id} cancels an order (simulated)")
    public void deleteOrder() {
        given()
        .when().delete("/carts/1")
        .then()
                .statusCode(200)
                .body("isDeleted", equalTo(true));
    }

    @Test(description = "TC_API_105 (negative) - Unknown order id returns 404")
    public void unknownOrderReturns404() {
        given()
        .when().get("/carts/999999")
        .then()
                .statusCode(404);
    }
}
