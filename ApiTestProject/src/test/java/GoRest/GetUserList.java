package GoRest;


import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.List;

import org.junit.Ignore;
import org.junit.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;
///status = active validation for homework
/// post call schema validation

public class GetUserList {

	@Test   // home work
	 public void statusActive() {
		 String Url = "https://gorest.co.in/public/v1/users";
		 Response res = given().param("status", "active")
				               .when()
				               .get(Url);
		 List<String>status = JsonPath.read(res.asString(),"$.data[*].status");	 
		 for(String statusActive:status) {
			 assertEquals("active",statusActive);		 
		 }
		 res.prettyPrint();
		 System.out.println(res.getStatusCode());
	 }
	@Test @Ignore
	public  void userList() {   /// ctl fn space for calling main menthod
	String URL = "https://gorest.co.in/public/v1/users";  
	Response GetResponse=given().param("gender", "male")
			                    .param("status", "active")
			                    .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
			                    .when()
			                    .get(URL);
		
	List <String> genderList=JsonPath.read(GetResponse.asString(),"$.data[*].gender");
	System.out.println(genderList);
	for (String eachGender:genderList) {
		assertEquals("male",eachGender);
	} 
		GetResponse.prettyPrint();
		System.out.println(GetResponse.getStatusCode());}
	
		@Test @Ignore
		public void postUserList() {
			String URL = "https://gorest.co.in/public/v1/users";
		String postBody = "{\r\n"
				+ "    \"name\": \"Tony Willson\",\r\n"
				+ "    \"email\": \"tonysop@gmail.com\",\r\n"
				+ "    \"gender\": \"male\",\r\n"
				+ "    \"status\": \"inactive\"\r\n"
				+ "}";
		Response postResponse = given()
				                .body(postBody)
				                .header("Content-Type","application/json")
				                .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
				                .when()
				                .post(URL);
		    postResponse.prettyPrint();
		System.out.println(postResponse.getStatusCode()); }
		@Test @Ignore
		public void deleteUserList() {
			String URL = "https://gorest.co.in/public/v1/users";
			int idNumber= 8345032;
		Response DeleteResponse = given()
                                 .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
				                 .when()
	                             .delete(URL+"/"+idNumber);
		System.out.println(DeleteResponse.getStatusCode());}
		@Test @Ignore
		public void userL () {
			String URL = "https://gorest.co.in/public/v1/users"; 
			Response gResponse = given()
					             .when()
					             .get(URL);
			int total = gResponse.then().extract().path("meta.pagination.limit");
			assertEquals(10,total);
			System.out.println(total);
		}
		@Test @Ignore
		public void userLinks() {
			String Url = "https://gorest.co.in/public/v1/users";
			Response lResponse = given()
					             .when()
					             .get(Url);
			int tony = lResponse.then().extract().path("meta.pagination.page");
			assertEquals(tony,1);
			System.out.println(tony);
			
		}
	}


