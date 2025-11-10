package authentication;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Auth2 
{
@Test
public void useAuth2()
{
//first hit URI to generate latest token_Id
	
	Response resp1 = given()
			.formParam("client_id", "ninza-client")
			.formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
			.formParam("grant_type", "client_credentials").log().all()
		.when()
			.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp1.then().log().all();
		
	//capture the token from the body...
		String token = resp1.jsonPath().get("access_token");
		System.out.println(token);
//		given()
//			.auth().oauth2(token)
//		.when()
//			.post("===uri===")
//		.then()
//			.log().all();
}

@Test
public void a()
{
	String s="12,34";
	int int1 = Integer.parseInt(s.replaceFirst(",", ""));
	System.out.println(s+123);
	System.out.println(int1+123);
}
}
