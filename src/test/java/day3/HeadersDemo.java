package day3;

import static io.restassured.RestAssured.given;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersDemo {
	
//	@Test
//	void testHeaders(){
//		
//		given()
//		
//		.when()
//		     .get("https://www.google.com/")
//		
//		.then()
//		     .header("Content-Type", "text/html; charset=ISO-8859-1")
//		     .header("Content-Encoding","gzip"
//		     		
//		     		)
//		
//		     .log().all();
//		
//	}
	
	@Test(priority=2)
	void testCookiesInfo(){
		
		Response res=given()
		
		.when()
		     .get("https://www.google.com/");
		
		//single header
//		String header_value=res.getHeader("Content-Type");
//		System.out.println("value is "+header_value);
		
		//get all headers
		Headers header_values=res.getHeaders();
		
		
		for(Header hd:header_values)
		{
			System.out.println(hd.getName()+" "+hd.getValue());
		}
		
		
		
	}	
	

}
