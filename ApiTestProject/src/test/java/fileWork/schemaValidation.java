package fileWork;
import static io.restassured.RestAssured.*;

import org.junit.Ignore;
import org.junit.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import io.restassured.response.Response;

public class schemaValidation {

	@Test @Ignore
	public void schemaValidation () {    //// json body validation
		String URL = "https://gorest.co.in/public/v2/users";
		Response res = given().when().get(URL);
		res.then().assertThat().body(matchesJsonSchemaInClasspath("testData/schema.json"));
	}
    @Test /// home work
    public void postUserList() {
		String URL = "https://gorest.co.in/public/v2/users";
	String Body = "{\r\n"
			+ "    \"name\": \"lily Willson\",\r\n"
			+ "    \"email\": \"lilytoghrulp@gmail.com\",\r\n"
			+ "    \"gender\": \"male\",\r\n"
			+ "    \"status\": \"active\"\r\n"
			+ "}";
	Response postResponse = given()
			                .body(Body)
			                .header("Content-Type","application/json")
			                .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
			                .when()
			                .post(URL);
	postResponse.then().assertThat().body(matchesJsonSchemaInClasspath("testData/postschema.json"));
	    postResponse.prettyPrint();
	System.out.println(postResponse.getStatusCode()); 
	}
   
}
