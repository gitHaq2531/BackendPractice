package operation_on_parameters;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Param_Parameter 
{
@Test
public void usingFormParam()
{
	//using param() to search based on criteria.... here no need to use condition along with the URI...
	//using get() will attach condition along with URI...
	given()
	.contentType(ContentType.JSON)
		.param("projectId", "NH_PROJ_962").log().all()
	.when()
		.get("http://49.249.28.218:8091/project")
	.then().log().all();
	
	System.out.println("===========param=post===========");
	//using post() will not attach condition along with URI...
		given()
		.contentType(ContentType.JSON)
			.param("projectName", "ProNew413").log().all()
		.when()
			.post("http://49.249.28.218:8091/project")
		.then().log().all();
}
}