package responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class VerifyResponseBody_Via_JsonPath 
{
@Test
public void verifyBody()
{
	Response response = given()
		.get("http://49.249.28.218:8091/projects-paginated");
	response.then().log().all();
	String object = response.jsonPath().get("");
	response.then().assertThat().body("", Matchers.equalTo(""));
	
	
	Response resp = given()
		.get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		
		//capturing json data from json object... here no need to use dot (.) in the beginning
		String data = resp.jsonPath().get("content[0].projectId");
		System.out.println("projectId : "+data);
		
		//validating json data....
		resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("NH_PROJ_966"));
		resp.then().assertThat().body("numberOfElements", Matchers.equalTo(20));
		
}
}
