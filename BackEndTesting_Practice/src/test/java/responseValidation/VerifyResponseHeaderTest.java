package responseValidation;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class VerifyResponseHeaderTest 
{
@Test
public void verifyHeader()
{
	Response resp = given()
		.get("http://49.249.28.218:8091/projects-paginated");
	resp.then().log().all();
	
	//to validate any key value in response header...
	
	resp.then().header("Pragma", "no-cache");
	resp.then().header("Content-Type", "application/json");
	
	resp.then().assertThat().statusCode(200);
	
	resp.then().assertThat().contentType(ContentType.JSON);
	
}
}
