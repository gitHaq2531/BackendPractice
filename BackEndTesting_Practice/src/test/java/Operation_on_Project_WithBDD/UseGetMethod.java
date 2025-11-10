package Operation_on_Project_WithBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UseGetMethod 
{
@Test
public void getUsers()
{
	given()
		.get("https://reqres.in/api/users")
	.then()
		.assertThat().statusCode(200)
	.log().all();
}
}
