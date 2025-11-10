package serializationAndDeserialization;

import java.io.Serializable;

public class User implements Serializable
{

	String name;
	int age;
	String UserID;
	
	public User(String name, int age, String UserID)
	{
		this.name=name;
		this.age=age;
		this.UserID=UserID;
	}
}
