package operation_on_parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Path_Parameter
{
@Test
public void usingPathParam()
{
	given()
		.pathParam("projectId", "NH_PROJ_962").log().all()
	.when()
		.get("http://49.249.28.218:8091/project/{projectId}")
	.then()
		.log().all();
}
}