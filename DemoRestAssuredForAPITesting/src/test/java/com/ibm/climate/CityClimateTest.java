package com.ibm.climate;

import java.util.HashMap;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CityClimateTest {
  
  @BeforeClass
  public void setup() {
    RestAssured.baseURI = "http://localhost:3000";
  }
  
  @Test(priority = 1)
  public void testPostStock() {
    HashMap<String, String> stockData = new HashMap<>();
    stockData.put("id", "101");
    stockData.put("name", "kunal");
    stockData.put("price", "4000");
    
    RestAssured.given()
      .contentType(ContentType.JSON)
      .body(stockData)
    .when()
      .post("/stocks")
    .then()
      .assertThat()
      .statusCode(201)
      .log().body();
    
    System.out.println("Stock created successfully");
  }
  
  @Test(priority = 2)
  public void testGetAllStocks() {
    RestAssured.given()
    .when()
      .get("/stocks")
    .then()
      .assertThat()
      .statusCode(200)
      .log().body();
    
    System.out.println("Retrieved all stocks");
  }
  
  @Test(priority = 3)
  public void testGetStockById() {
    RestAssured.given()
    .when()
      .get("/stocks/101")
    .then()
      .assertThat()
      .statusCode(200)
      .log().body();
    
    System.out.println("etrieved stock with id 101");
  }
  
  @Test(priority = 4)
  public void testPatchStock() {
    HashMap<String, String> updateData = new HashMap<>();
    updateData.put("name", "vishal");
    updateData.put("price", "2000");
    
    RestAssured.given()
      .contentType(ContentType.JSON)
      .body(updateData)
    .when()
      .patch("/stocks/101")
    .then()
      .assertThat()
      .statusCode(200)
      .log().body();
    
    System.out.println("Stock updated successfully");
  }
  
  @Test(priority = 5)
  public void testPutStock() {
    // First create stock with id 100
    HashMap<String, String> initialStock = new HashMap<>();
    initialStock.put("id", "100");
    initialStock.put("name", "initial-name");
    initialStock.put("price", "1000");
    
    RestAssured.given()
      .contentType(ContentType.JSON)
      .body(initialStock)
    .when()
      .post("/stocks")
    .then()
      .assertThat()
      .statusCode(201);
    
    // Now update it with PUT
    HashMap<String, String> updatedStock = new HashMap<>();
    updatedStock.put("id", "100");
    updatedStock.put("name", "kailash");
    updatedStock.put("price", "2500");
    
    RestAssured.given()
      .contentType(ContentType.JSON)
      .body(updatedStock)
    .when()
      .put("/stocks/100")
    .then()
      .assertThat()
      .statusCode(200)
      .log().body();
    
    System.out.println("Stock replaced successfully");
  }
  
  @Test(priority = 6)
  public void testDeleteStock() {
    RestAssured.given()
    .when()
      .delete("/stocks/101")
    .then()
      .assertThat()
      .statusCode(200)
      .log().body();
    
    System.out.println("Stock deleted successfully");
  }
}