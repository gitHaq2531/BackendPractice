package serializationAndDeserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UserJackson_Deserialization 
{

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException 
	{
		ObjectMapper objM=new ObjectMapper();
		File file=new File("./UserJacksonSerialization.json");
		User1 user = objM.readValue(file, User1.class);
		System.out.println(user.getName());
		System.out.println(user.getAge());
		System.out.println(user.getUserId());
	}
}
