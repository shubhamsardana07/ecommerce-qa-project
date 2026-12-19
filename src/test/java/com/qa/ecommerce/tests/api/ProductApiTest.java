package com.qa.ecommerce.tests.api;

import com.qa.ecommerce.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/** Product operations against the public DummyJSON API (https://dummyjson.com/docs/products). */
public class ProductApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.get("api.base.url");
    }

    @Test(description = "TC_API_001 - GET /products returns a product list")
    public void getAllProducts() {
        given().queryParam("limit", 10)
        .when().get("/products")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("products", hasSize(10))
                .body("total", greaterThan(0))
                .body("products[0].title", not(emptyOrNullString()));
    }

    @Test(description = "TC_API_002 - GET /products/{id} returns the right product")
    public void getSingleProduct() {
        given()
        .when().get("/products/1")
        .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", not(emptyOrNullString()))
                .body("price", greaterThan(0f))
                .body("stock", greaterThanOrEqualTo(0));
    }

    @Test(description = "TC_API_003 - Search returns matching products")
    public void searchProducts() {
        given().queryParam("q", "phone")
        .when().get("/products/search")
        .then()
                .statusCode(200)
                .body("total", greaterThan(0))
                .body("products", not(empty()));
    }

    @Test(description = "TC_API_004 - POST /products/add creates a product (simulated)")
    public void addProduct() {
        given().contentType(ContentType.JSON)
                .body("{\"title\":\"QA Test Product\",\"price\":19.99}")
        .when().post("/products/add")
        .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("QA Test Product"));
    }

    @Test(description = "TC_API_005 - PUT /products/{id} updates a product (simulated)")
    public void updateProduct() {
        given().contentType(ContentType.JSON)
                .body("{\"title\":\"Updated Title\"}")
        .when().put("/products/1")
        .then()
                .statusCode(200)
                .body("title", equalTo("Updated Title"));
    }

    @Test(description = "TC_API_006 - DELETE /products/{id} marks product deleted (simulated)")
    public void deleteProduct() {
        given()
        .when().delete("/products/1")
        .then()
                .statusCode(200)
                .body("isDeleted", equalTo(true));
    }

    @Test(description = "TC_API_007 (negative) - Unknown product id returns 404")
    public void unknownProductReturns404() {
        given()
        .when().get("/products/999999")
        .then()
                .statusCode(404)
                .body("message", containsString("not found"));
    }
}
