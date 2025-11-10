package serializationAndDeserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class User1
{
	private String name;
	private int age;
	private String userId;
	
	public User1() {}
	public User1(String name, int age, String userId)
	{
		this.name=name;
		this.age=age;
		this.userId=userId;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getUserId() {
		return userId;
	}
	
	
}
public class UserJackson_Serialization 
{

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException 
	{
		User1 user=new User1("afzaul", 26, "Haq123");
		File file=new File("./UserJacksonSerialization.json");
		ObjectMapper objM=new ObjectMapper();
		objM.writeValue(file, user);
		System.out.println("done===========");
	}
}
