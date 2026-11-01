package day5;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;

import  io.restassured.http.ContentType;

public class ParsingXMLResponse {
	
	@Test
	void testXMLResponse() {
		
		given()
		     .contentType("application/xml")
		
		.when()
		     .get("https://mocktarget.apigee.net/xml")
		     
		.then()
             .statusCode(200);		
		
		     
	}

}
