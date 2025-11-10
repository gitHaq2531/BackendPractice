package practiceWithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class UsingPutMethod 
{
@Test
public void updateUser()
{
	JSONObject jobj=new JSONObject();
	jobj.put("name", "smith");
	jobj.put("job", "STE");
	
	RequestSpecification req = given();
	req.contentType(ContentType.JSON);
	req.body(jobj.toJSONString());
	
	//put method is used to modify entire object data.. need to pass all the keys and vlaues along with update.
	Response responce = req.put("https://reqres.in/api/users/2");
	responce.then().log().all();
	responce.then().assertThat().statusCode(200);
	

}
}
