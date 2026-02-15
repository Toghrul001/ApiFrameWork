package fileWork;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.Test;

import io.restassured.response.Response;

public class readFile2Tony {
	@Test
	public void readFile () throws IOException {
		String URL = "https://gorest.co.in/public/v2/users";
		String requestFile = "src/test/resources/testData/responseFile.json";
		File read = new File(requestFile);
		String body = FileUtils.readFileToString(read);
		
		Response post = given()
	                    .body(body)
	                    .header("Content-type","application/json")
	                    .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
	                    .when()
	                    .post(URL);
	                    post.then().statusCode(201);
	 
	 assertEquals(201,post.getStatusCode());
	 
     post.prettyPrint();
     System.out.println(post.getStatusCode());
			
	}

}
