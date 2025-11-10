package practiceWithoutBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UsingGetMethod 
{
@Test
public void test1()
{
	Response response = get("https://reqres.in/api/users");
	response.then().assertThat().statusCode(200);
	System.out.println(response.prettyPrint());
	
	RequestSpecification req = given();
	req.contentType(ContentType.JSON);
	Response resp = req.get("https://reqres.in/api/users");
	resp.then().assertThat().statusCode(200);
	
	given()
		.contentType(ContentType.JSON)
	.when()
		.get("https://reqres.in/api/users")
	.then()
		.assertThat().statusCode(200);
}
}
