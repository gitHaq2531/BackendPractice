package serializationAndDeserialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializationHelper
{
public static void main(String[] args) throws IOException, ClassNotFoundException 
{
	FileInputStream fis=new FileInputStream("./textFile.txt");
	ObjectInputStream objInS=new ObjectInputStream(fis);
	Serialization user = (Serialization)objInS.readObject();
	
	System.out.println(user.level);
	System.out.println(user.life);
	System.out.println(user.name);
	System.out.println(user.score);
}
}
