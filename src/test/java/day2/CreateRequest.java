package day2;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class CreateRequest {
	
	String createdId ;
	
//	@Test
//	void testPostusingHashMap() {
//		
//		HashMap data=new HashMap();
//		data.put("name", "Scott");
//		data.put("location", "France");
//		data.put("phone", 123456);
//		String courseArr[]= {"C","C++"};
//		data.put("course", courseArr);
//		
//		
//		
//		given()
//		.contentType("application/json")
//		.body(data);
//		
//		when()
//		.post("http://localhost:3000/students")
//		
//		.then()
//		.statusCode(201)
//		.log().all();
//		
//	}
//	
//	@Test(priority=2)
//	void deleteuser() {
//		
//		given()
//		
//		.when()
//		.delete("http://localhost:3000/students/3")
//		
//		.then()
//		.statusCode(200);
//		
//	}
	
//	@Test
//	void testPostusingJSONLibrary() {
//		
//		JSONObject data=new JSONObject();
//		data.put("name", "Scott");
//		data.put("location", "France");
//		data.put("phone", 123456);
//		String courseArr[]= {"C","C++"};
//		data.put("course", courseArr);
//		
//		
//	
//		createdId=given()
//	        .contentType("application/json")
//		    .body(data.toString())
//	
//		.when()
//		   .post("http://localhost:3000/students")
//		   
//		   
//		
//	    .then()
//	        .statusCode(201)
//		    .log().all()
//		    .extract()
//		    .path("id");
//		System.out.println("Created student ID: " + createdId);
//	 
//	}
//	
//	@Test(priority=2)
//	void deleteuser() {
//		
//		given()
//		
//		.when()
//		.delete("http://localhost:3000/students/"+createdId)
//		
//		.then()
//		.statusCode(200);
//		
//	}
	
//	@Test
//	void testPostusingPOJO() {
//		
//		POJO data=new POJO();
//		data.setName("Scott");
//		data.setLoc("France");
//		data.setPh("123");
//		
//		String courseArr[]= {"C","C++"};
//		data.setCourses(courseArr);
//		
//		
//		
//		createdId=given()
//		.contentType("application/json")
//		.body(data)
//		
//		.when()
//		.post("http://localhost:3000/students")
//		
//		.then()
//		.statusCode(201)
//		.log().all()
//		.extract()
//        .path("id")
//        .toString();
//		
//	}
//	
//	@Test(priority=2)
//	void deleteuser() {
//		
//		given()
//		
//		.when()
//		.delete("http://localhost:3000/students/"+createdId)
//		
//		.then()
//		.statusCode(200);
//
//}
	
	@Test
	void testPostusingExtJSON() throws FileNotFoundException {
		
		File f=new File(".\\body.json");
		//import fro java.io
		FileReader fr=new FileReader(f);
		
		JSONTokener jt=new JSONTokener(fr);
		JSONObject data=new JSONObject(jt);
		
		
		
	
		createdId=given()
	        .contentType("application/json")
		    .body(data.toString())
	
		.when()
		   .post("http://localhost:3000/students")
		   
		   
		
	    .then()
	        .statusCode(201)
		    .log().all()
		    .extract()
		    .path("id");
		System.out.println("Created student ID: " + createdId);
	 
	}
	
	@Test(priority=2)
	void deleteuser() {
		
		given()
		
		.when()
		.delete("http://localhost:3000/students/"+createdId)
		
		.then()
		.statusCode(200);
		
	}
}
