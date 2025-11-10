package apiChaining;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClassUtility.projectPojo;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class CreateAndDelete 
{
	String projectId;
@Test
public void createAndDeleteUser()
{
	Random rnd=new Random();
	int random = rnd.nextInt(500);
	projectPojo pObject=new projectPojo("haque", "shoProd_"+random, "created",0);
	
	Response resp = given()
		.contentType(ContentType.JSON)
		.body(pObject)
	.when()
		.post("http://49.249.28.218:8091/addProject");
	resp.then()
		.assertThat().statusCode(201)
		
		.log().all();
	
	//capture data from response body...
	projectId = resp.jsonPath().get("projectId");
	
		
}

@Test
public void deleteProject()
{
	given()
	.delete("http://49.249.28.218:8091/project/"+projectId)
	.then().log().all();
}
}
