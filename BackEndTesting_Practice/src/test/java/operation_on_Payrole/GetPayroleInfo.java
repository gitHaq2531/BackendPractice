package operation_on_Payrole;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GetPayroleInfo 
{
@Test
public void getPayrole()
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
	
	//API-2....get payroll info
	given()
		.auth().oauth2(token)
		.get("http://49.249.28.218:8091/admin/payrolls")
		.then().log().all();
}
}
