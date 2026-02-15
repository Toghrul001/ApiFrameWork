package fileWork;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.Ignore;
import org.junit.Test;

import io.restassured.response.Response;

public class readFile {
	///home work. creat a class , have a post call by reading  from the file 
		//and validate status code with junit,validate status code restassure, print the  result response body on file. 
	 @Test 
		public void postUser() throws IOException {
		 String URL = "https://gorest.co.in/public/v2/users";
		////step 1 provide the path of the file we want to read from (copy from file.json properties )
		String bodyText = "{\r\n"
				+ "    \"name\": \"Tony Willsonson\",\r\n"
				+ "    \"email\": \"sasasadasda6@gmail.com\",\r\n"
				+ "    \"gender\": \"male\",\r\n"
				+ "    \"status\": \"active\"\r\n"
				+ "}";
	//	String requestFile= "src/test/resources/testData/requestFile.json";
		//step 2 creat File object for reading the file
	//	File readRequestFile= new File(requestFile); 
		//step 3 in order to read the file we have to use FileUtils class
	//	String bodyText=FileUtils.readFileToString(readRequestFile);
		
		Response postResult = given()
				              .body(bodyText)
				              .header("Content-type","application/json")
				              .header("Authorization","Bearer b17a7ff804db877b44232f57ebd0daeeb58ffe8b411b912c119abcb1dec27674")
				              .when()
				              .post(URL);
		postResult.prettyPrint();
		System.out.println(postResult.getStatusCode());
		
		}

	 
	 
}
