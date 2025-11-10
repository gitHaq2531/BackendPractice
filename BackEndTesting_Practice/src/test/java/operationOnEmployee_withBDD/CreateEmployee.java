package operationOnEmployee_withBDD;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClassUtility.EmployeePojo;

import static io.restassured.RestAssured.*;

public class CreateEmployee 
{
@Test
public void createEmployeeTest()
{
	
	EmployeePojo empObject=new EmployeePojo("STE", "03-08-2000", "afzaulhaque1@gmail.com", "haque", 3, 6206861000l, "airtel1", "engineer", "haque123");
	
	given()
		.contentType(ContentType.JSON)
		.body(empObject)
	.when()
		.post("http://49.249.28.218:8091/employees")
	.then().log().all();
}
}
