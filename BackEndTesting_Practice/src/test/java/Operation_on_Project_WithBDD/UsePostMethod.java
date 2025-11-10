package Operation_on_Project_WithBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class UsePostMethod 
{
@Test
public void createUser()
{
	JSONObject jobj=new JSONObject();
	jobj.put("name", "haque123");
	jobj.put("job", "STE2");
	
	given()
		.contentType(ContentType.JSON)
		.body(jobj)
	.when()
		.post("https://reqres.in/api/users")
	.then()
		.assertThat().statusCode(201)
		.log().all();
}
}
