package nimbbl_API;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GenerateToken 
{
@Test
public void generateNimbblToken()
{
	
	String reqBody= "{\r\n"
			+ "  \"access_key\": \"access_key_pKx7rWVgVpbXQvq2\",\r\n"
			+ "  \"access_secret\": \"access_secret_DX3w55VKAkXbx7aB\"\r\n"
			+ "}";
	Response resp = given()
		.contentType(ContentType.JSON)
		.body(reqBody)
	.when()
		.post("https://api.nimbbl.tech/api/v3/generate-token");
	String token = resp.jsonPath().get("token");
	System.out.println("TOKEN is : ==> "+token);
}
}
