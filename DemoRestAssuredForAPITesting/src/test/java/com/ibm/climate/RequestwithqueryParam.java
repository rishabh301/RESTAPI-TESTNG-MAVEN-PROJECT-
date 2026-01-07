package com.ibm.climate;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class RequestwithqueryParam {
  
	@Test
	public void queryparam() {
	    RestAssured.baseURI = "https://samples.openweathermap.org/data/2.5";
	    
	    RequestSpecification req = RestAssured.given();
	    
	    
	    
	    
	    Response resp = req.queryParam("q", "London,uk")
	                       .queryParam("appid", "2b1fd2d7f77ccf1b7de9b441571b39b8")
	                       .log().params()  
	                       .get("/weather");
	    
	    String jsonString = resp.asString();
	    Headers headers  = resp.getHeaders();
		  
//	  for(Header h:headers)
//	  {
//		  System.out.println("header name : "+h.getName()+" header value : "+h.getValue());
//	  }
	    System.out.println(resp.getStatusCode());
	    Assert.assertEquals(jsonString.contains("London"), true);
	}
	
	@Test
	public void Postrequest()
	{
//		RestAssured.baseURI="https://restapi.demoqa.com/customer";
//		
//		RequestSpecification req = RestAssured.given();
//		
//		//creatiung object of JsonObject  
//		JSONObject requestParams = new JSONObject();
//		
//		requestParams.put("FirstName", "Amit"); 
//		requestParams.put("LastName", "Gupta");
//		requestParams.put("UserName", "amit_user001");
//		requestParams.put("Password", "password1");
//		requestParams.put("Email",  "someuser@gmail.com");
//		
//		
//		// Add a header stating the Request body is a JSON
//		req.header("Content-Type", "application/json");
//
//		// Add the Json to the body of the request
//		req.body(requestParams.toString());
//
//		// Post the request and check the response
//		Response response = req.post("/register");
//		
//		int statusCode = response.getStatusCode();
//		Assert.assertEquals(statusCode, "201");
//		String successCode = response.jsonPath().get("SuccessCode");
//		Assert.assertEquals( "Correct Success code was returned", successCode, "OPERATION_SUCCESS");
RestAssured.baseURI = "https://demoqa.com";
        
        RequestSpecification req = RestAssured.given();
        
        // Creating object of JSONObject
        JSONObject requestParams = new JSONObject();
        requestParams.put("userName", "amit_user001");
        requestParams.put("password", "Password@123");
        
        // Add a header stating the Request body is a JSON
        req.header("Content-Type", "application/json");
        
        // Add the JSON to the body of the request
        req.body(requestParams.toString());
        
        // Post the request and check the response
        Response response = req.post("/Account/v1/User");
        
        // Print response for debugging
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        
        // Correct assertion (int to int comparison)
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 201);


		
	}
}
