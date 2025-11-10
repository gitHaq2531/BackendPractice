package serializationAndDeserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationHelper 
{
public static void main(String[] args) throws IOException 
{
	Serialization user1=new Serialization("haque", 10, 50000, 3);
	FileOutputStream fos=new FileOutputStream("./textFilen.txt");
	
	ObjectOutputStream objOS=new ObjectOutputStream(fos);
	objOS.writeObject(user1);
	System.out.println(objOS);
	System.out.println("done");
	
	Serialization user2=new Serialization("afzaul", 5, 25000, 2);
	FileOutputStream fo=new FileOutputStream("./textFile2.txt");
	ObjectOutputStream ob=new ObjectOutputStream(fo);
	ob.writeObject(user2);
	System.out.println(ob);
}
}
