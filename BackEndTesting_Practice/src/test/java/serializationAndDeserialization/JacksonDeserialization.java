package serializationAndDeserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonDeserialization 
{
public static void main(String[] args) throws StreamReadException, DatabindException, IOException 
{
	ObjectMapper objMp=new ObjectMapper();
	File filePath = new File("./project2.json");
	Project pValue = objMp.readValue(filePath, Project.class);
	
	System.out.println(pValue.getProjectName());
	System.out.println(pValue.getCreatedBy());
	System.out.println(pValue.getStatus());
	System.out.println(pValue.getTeamSize());
}
}
