package operation_on_parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Query_Parameter 
{
@Test
public void usingQueryParam()
{
	given()
		.queryParam("projectName", "ProNew453").log().all()
		
		//we should use post method instead of using get method to hide the condition in URI.....
	.when()
		.post("http://49.249.28.218:8091/project")
	.then().log().all();
	
	System.out.println("==========================================");
	
	given()
	.pathParam("projectName", "ProNew453").log().all()
	
	//we should use post method instead of using get method to hide the condition in URI.....
.when()
	.get("http://49.249.28.218:8091/project")
.then().log().all();
	
	System.out.println("=================================");
	// parameter will not be visible along with URI
	given()
	.formParam("projectName", "ProNew453").log().all()
	
	//we should use post method instead of using get method to hide the condition in URI.....
.when()
	.post("http://49.249.28.218:8091/project")
.then().log().all();
}
}
