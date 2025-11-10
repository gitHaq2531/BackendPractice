package Operation_on_Project_WithBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class UsePutMethod 
{
@Test
public void updateUser()
{
	JSONObject jobj=new JSONObject();
	jobj.put("name", "afzaul123");
	jobj.put("job", "STE123");
	
	
	given()
		.contentType(ContentType.JSON)
		.body(jobj.toJSONString())
	.when()
		.put("https://reqres.in/api/users/2")
	.then()
		.assertThat().statusCode(200)
		.log().all();
	
}
}
