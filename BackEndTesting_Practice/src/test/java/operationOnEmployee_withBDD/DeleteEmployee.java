package operationOnEmployee_withBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteEmployee 
{
@Test
public void deleteEmp()
{
	given()
		.delete("http://49.249.28.218:8091/employee/NH_00992")
		.then().log().all();
}
}
