package SamplePrograms;


public class FirstPracticeClass 
{
public static FirstPracticeClass given()
{
	System.out.println("execute given");
	return new FirstPracticeClass();
}

public static FirstPracticeClass when()
{
	System.out.println("execute when");
	return new FirstPracticeClass();
}

public static void then()
{
	System.out.println("execute then");
}
}
