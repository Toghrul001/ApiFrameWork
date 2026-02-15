package serDeser;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class testReqBuilder {
// creating json data
	@Test
	public void creatPostRequestData() throws JsonProcessingException {
		requestBuilder reqBuilder = new requestBuilder();
		reqBuilder.setName("Tony");
		reqBuilder.setEmail("tonyhgfjh5@gmail.com");
		reqBuilder.setGender("male");
		reqBuilder.setStatus("Active");
		
		//convert java object to String-->object mapper...
		ObjectMapper objMap = new ObjectMapper();
		String strObjMap = objMap.writerWithDefaultPrettyPrinter().writeValueAsString(reqBuilder);
		System.out.println(strObjMap);
	}
}
