package spotify;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Authorization 
{
@Test
public void getAuth()
{
	Response response = RestAssured.given()
		.queryParam("client_id", "f6c1f32ceb604c9187ccbd84fd2f521a")
		.queryParam("redirect_uri", "https://ShoProd.org/callback")
		.queryParam("response_type", "200")
	.when()
		.get("https://accounts.spotify.com/authorize");
	//response.then().log().all();
	response.then().log().all();
}
}
