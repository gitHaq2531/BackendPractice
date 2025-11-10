package responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;


public class TimeValidation 
{
@Test
public void verifyRespponseTime()
{
	 
	Response resp = given()
		.get("http://49.249.28.218:8091/projects");
	long timeTaken = resp.time();
	
	//to match response time less than....
	resp.then().assertThat().time(Matchers.lessThan(1900L));
	
	//to match response time more than...
	resp.then().assertThat().time(Matchers.greaterThan(300L));

	//to match response time less than and greater than conditions...
	resp.then().assertThat().time(Matchers.both(Matchers.lessThan(1900L)).and(Matchers.greaterThan(300L)));
	
	resp.then().log().all();
	System.out.println(timeTaken);
	
	
}
}
