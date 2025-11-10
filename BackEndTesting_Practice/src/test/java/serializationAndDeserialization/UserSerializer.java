package serializationAndDeserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class UserSerializer 
{
public static void main(String[] args) throws IOException 
{
	User userObj=new User("haque", 25, "TYP2947");
	FileOutputStream fos=new FileOutputStream("./UserBinaryObj.txt");
	
	ObjectOutputStream objOs=new ObjectOutputStream(fos);
	objOs.writeObject(userObj);
	System.out.println("serialization completed");
}
}
