package day3;

import static io.restassured.RestAssured.*;
import io.restassured.matcher.RestAssuredMatchers.*;
import org.hamcrest.Matchers.*;
 
import org.testng.annotations.Test;

public class PathandQueryParameters {
	
	 @Test
	 void pathandquery() {
		 
		 given()
		      .pathParam("mypath", "users")
		      .queryParam("page", 2)
		      //.queryParam("id", 7)
		      
		 .when()
		      .get("https://reqres.in/api/{mypath}")//dont add query params here
		      
		 .then()
		       .statusCode(200)
		       .log().all();
		 }
	     

}
