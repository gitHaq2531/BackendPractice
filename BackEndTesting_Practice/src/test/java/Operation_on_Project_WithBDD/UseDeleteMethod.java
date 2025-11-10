package Operation_on_Project_WithBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UseDeleteMethod 
{
@Test
public void deleteUser()
{
	given()
	
	.when()
		.delete("http://49.249.28.218:8091/project/{projectId}")
	.then()
		.assertThat().statusCode(204)
		.log().all();
}
}
