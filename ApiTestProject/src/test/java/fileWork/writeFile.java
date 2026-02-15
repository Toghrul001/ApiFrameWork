package fileWork;

import java.io.File;
import java.io.IOException;
import static io.restassured.RestAssured.*;
import org.apache.commons.io.FileUtils;
import org.junit.Test;

import io.restassured.response.Response;

public class writeFile {
     ///home work. creat a class , have a post call by reading the from file 
	//and validate status code with junit,validate status code restassure, print the  result response body on file. 
	
	  @Test 
	  public void writeDataIntoFile () throws IOException {
		  
		  String myData = "I am testing the file";
		  String filePath = "src/test/resources/testData/responseFile.json";
		  File file = new File(filePath);
		  FileUtils.write(file, myData);
		  
		  String Url = "https://gorest.co.in/public/v2/users";
		  Response response = given().when().get(Url);
		  File filer = new File(filePath);
		  FileUtils.writeStringToFile(filer, response.asPrettyString());
		  
	  }
	
	 
}
