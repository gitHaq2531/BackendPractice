package tokenGeneration;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class Generate_Token 
{
@Test
public void getToken()
{
//API-1.. generate token...
	
		Response resp1 = given()
			.formParam("client_id", "ninza-client")
			.formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
			.formParam("grant_type", "client_credentials")
		.when()
			.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp1.then().log().all();
		
		
//capture the token from rersponse...
		
		String token = resp1.jsonPath().get("access_token");
		System.out.println(token);
}
}
