package day3;

import static io.restassured.RestAssured.given;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookiesDemo {
	
//	@Test
//	void testCookies(){
//		
//		given()
//		
//		.when()
//		     .get("https://www.google.com/")
//		
//		.then()
//		     .cookie("AEC","\r\n"
//		     		+ "\r\n"
//		     		+ "AVh_V2i3FjJNrLvTUomXlWeGcWCPwXhjfeoifAq6rA1Pp_mpo-JddHnwSg")
//		
//		     .log().all();
//		
//	}
	
	@Test(priority=2)
	void testCookiesInfo(){
		
		Response res=given()
		
		.when()
		     .get("https://www.google.com/");
		
		//single cookie
//		String cookie_value=res.getCookie("AEC");
//		System.out.println("value is "+cookie_value);
		
		Map<String,String> cookie_values=res.getCookies();
		System.out.println(cookie_values.keySet());
		
		for(String k:cookie_values.keySet())
		{
			String cookie_value=res.getCookie(k);
			System.out.println(cookie_value);
		}
		
		
		
		
	}

}
