package GoRest;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;

import org.junit.*;


import io.restassured.response.Response;

public class GetPostPutDeeleteList {
	
	
		@Test
		public void getUsers() {
		String URL = "https://gorest.co.in/public/v1/users";
		
		Response getResult = given()
	//			          .param("gender", "female")
	//			          .param("status", "inactive")
				          .when()
				          .get(URL);
	//	getResult.prettyPrint();
	//	String str = getResult.asPrettyString();
	//	System.out.println(str);
	//	System.out.println(getResult.asPrettyString());
	//	assertEquals(201,getResult.getStatusCode());
		int total=getResult.then().extract().path("meta.pagination.total");
		System.out.println(total);
		assertEquals(2919,total);  //// validation of key and value
		
		///// home work: to pull page . limit
		}
		
		 @Test @Ignore
		public void postUser() {
		String URL = "https://gorest.co.in/public/v2/users";
		String bodyText = "{\r\n"
				+ "        \"name\": \"Tony Willson\",\r\n"
				+ "        \"email\": \"tonywillas@gmail.com\",\r\n"
				+ "        \"gender\": \"male\",\r\n"
				+ "        \"status\": \"active\"\r\n"
				+ "    }";
		
		Response postResult = given()
				              .body(bodyText)
				              .header("Content-type","application/json")
				              .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
				              .when()
				              .post(URL);
		postResult.prettyPrint();
		System.out.println(postResult.getStatusCode());
		
		}
		 @Test @Ignore
		public void updateUser() {
		String URL = "https://gorest.co.in/public/v2/users";
		String bodyText = "{\r\n"
				+ "    \"name\": \"Tony Willson\",\r\n"
				+ "    \"email\": \"tonywill@gmail.com\",\r\n"
				+ "    \"gender\": \"male\",\r\n"
				+ "    \"status\": \"inactive\"\r\n"
				+ "}";
		
		int idNumber = 8339342;
		
		Response putResult = given()
				            .body(bodyText)
				            .header("Content-type","application/json")
	                        .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
				            .when()
				            .put(URL+"/"+idNumber);
		putResult.prettyPrint();
		System.out.println(putResult.getStatusCode());
		
		}
		@Test @Ignore
		public void deleteUser() {
		int idNum = 8339342;
		String URL = "https://gorest.co.in/public/v2/users";
		Response deleteResult = given()
				               .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
				               .when()
				               .delete(URL+"/"+idNum);
		
		System.out.println(deleteResult.getStatusCode());
		
		}
		
		
	
	
	
	

}
