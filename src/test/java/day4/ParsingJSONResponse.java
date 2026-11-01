package day4;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;

import  io.restassured.http.ContentType;

public class ParsingJSONResponse {

    @Test
    void testJSONResponse() {
        
    	//Approach 1
        /*given()
            .contentType("application/json")
        
        .when()
            .get("http://localhost:3000/books")
        
        .then()
            .statusCode(200)
            .body("[2].title", equalTo("Clean Code"));*/// 3rd element in the array
    	
    	//Approach 2 (more useful,no then())
    	Response res=given()
    	       .contentType(ContentType.JSON)
    	      
        .when()
              .get("http://localhost:3000/books");
    	
    	Assert.assertEquals(res.getStatusCode(),200);
    	Assert.assertTrue(res.header("Content-Type").contains("application/json"));
    			
    	
    	String bookname=res.jsonPath().get("[2].title").toString();
        Assert.assertEquals(bookname, "Clean Code");
        
        
      
    
    }
    
    @Test
    void testJSONResponseBodyData() {
        
    	Response res=given()
    	       .contentType(ContentType.JSON)
    	      
        .when()
              .get("http://localhost:3000/books");
    	
//    	Assert.assertEquals(res.getStatusCode(),200);
//    	Assert.assertTrue(res.header("Content-Type").contains("application/json"));
//    			
//    	
//    	String bookname=res.jsonPath().get("[2].title").toString();
//        Assert.assertEquals(bookname, "Clean Code");
    	
    	
    	//JSONObject Class
    	
    	String responseBody = res.getBody().asString();

    	// ONLY change outside loop
    	JSONArray jo = new JSONArray(responseBody);

    	boolean status=false;
    	
    	for (int i = 0; i < jo.length(); i++) {
    	    JSONObject bookObj = jo.getJSONObject(i);
    	    String booktitle = bookObj.getString("title");
    	    System.out.println(booktitle);
    	    
    	    if(booktitle.equals("Clean Code")) {
    	    	
    	    	status=true;
    	    	break;
    	    }
    	}
    	
    	Assert.assertEquals(status, true);
    	
    	//validate total price
    	double totalprice=0;
    	for(int i=0;i<jo.length();i++) {
    		
    		JSONObject tprice = jo.getJSONObject(i);
    	    double toprice = tprice.getDouble("price");
    	    
    	    totalprice=totalprice+toprice;
    	}
    	
    	System.out.println(totalprice);
    	Assert.assertEquals(totalprice, 1449.49);
        
      
    
    }
}
