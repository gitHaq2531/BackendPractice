package responseValidation;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CaptureMultipleData 
{
@Test
public void multipleData()
{
	Response resp = given()
	.get("http://49.249.28.218:8091/projects-paginated");
	
	//resp.then().log().all();
	
	//capturing all projectId for all objects by using jsonPath...

	List<String> lst= JsonPath.read(resp.asString(),".content[2].projectId");
	for(String lt1:lst)
	{
	System.out.println(lt1);
	}
	
	
	System.out.println();
	//capturing all projectId for all objects...
	ArrayList<String> lst2 = resp.jsonPath().get("content.projectName");
	for(String lt:lst2)
	{
	System.out.println(lt);
	}
}
}
