package authentication;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class BearerToken 
{
@Test
public void useBearerToken()
{
	
//you can use token n-number of times...
	given()
		.auth().oauth2("====token====")
		.log().all()
	.when()
		.get("===URI===")
	.then()
		.log().all();
}
}
