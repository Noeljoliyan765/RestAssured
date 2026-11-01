package day1;
import static io.restassured.RestAssured.*;
import io.restassured.matcher.RestAssuredMatchers.*;
import org.hamcrest.Matchers.*;
 
import org.testng.annotations.Test;
public class HTTPRequests {
	
	@Test
	void getUser() {
		
		given()
		
		.when()
		       .get("https://reqres.in/api/users/2")
		
		
		.then()
		       .statusCode(200)
		       .log().all();
	}

}
