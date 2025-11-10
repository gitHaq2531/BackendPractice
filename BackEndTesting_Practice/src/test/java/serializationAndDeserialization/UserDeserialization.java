package serializationAndDeserialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class UserDeserialization 
{

	public static void main(String[] args) throws IOException, ClassNotFoundException 
	{
		FileInputStream fis=new FileInputStream("./UserBinaryObj.txt");
		ObjectInputStream objIn=new ObjectInputStream(fis);
		
		User user = (User)objIn.readObject();
		System.out.println("name : "+user.name);
		System.out.println("age : "+user.age);
		System.out.println("UserID : "+user.UserID);
	}
}
