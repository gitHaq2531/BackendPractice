package practiceWithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class UsingPostMethod 
{
@Test
public void createUser()
{
	//to create the payload... we are using JSONObject class from json.simple
	JSONObject jobj=new JSONObject();
	jobj.put("name", "haque1");
	jobj.put("job", "STE");
	
	RequestSpecification given = given();
	given.contentType(ContentType.JSON);
	
	//
	given.body(jobj.toJSONString());
	Response response = given.post("https://reqres.in/api/users");
	
	response.then().log().all();
}
}