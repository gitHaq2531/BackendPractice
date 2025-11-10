package serializationAndDeserialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

@JsonPropertyOrder(
		value= {"createdBy","projectName","teamSize","status"}
		)

@JsonIgnoreProperties(
		value= {"teamSize"}
		)

//POJO class (plain old java object)....
class Project 
{
	@JsonProperty(value="project Name")
	private String projectName;
	private String createdBy;
	private int teamSize;
	private String status;
	
	//public Project() { }
	
	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
	}

	public String getProjectName() {
		return projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}


	public int getTeamSize() {
		return teamSize;
	}


	public String getStatus() {
		return status;
	}

	
	
}
public class jacksonSerialization1 
{
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException 
	{		
	Project obj=new Project("haque", "afzaul", 4, "open");
	File filePath = new File("./project2.json");
	
	ObjectMapper objMp = new ObjectMapper();
	objMp.writeValue(filePath, obj);
	System.out.println("===end===");
	}
}
