package mocking;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class MockingPaymentTest 
{
@Test
public void sampleTest()
{
	JSONObject jObj=new JSONObject();
	jObj.put("creditcard", "123456781234");
	jObj.put("cvv", "123");
	jObj.put("cardName", "deepak");


	given()
		.contentType(ContentType.JSON)
		.body(jObj)
	.when()
		.post("http://localhost:8889/credit-card")
	.then().log().all();
}
}
