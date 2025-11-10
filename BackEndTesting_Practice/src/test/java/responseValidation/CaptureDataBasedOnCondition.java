package responseValidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class CaptureDataBasedOnCondition 
{
@Test
public void conditionaldata()
{
	Response resp = given()
			.get("http://49.249.28.218:8091/projects-paginated");
	resp.then().log().all();
	
	//capture data if other data is present for that object....
	List<String> lst= JsonPath.read(resp.asString(),".content[*].[?(@.projectName=='AMR0099')].projectId");
	for(String lt1:lst)
	{
	System.out.println(lt1);
	}
}
}
