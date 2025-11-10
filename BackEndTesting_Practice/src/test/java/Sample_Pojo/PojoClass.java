package Sample_Pojo;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

class Project
{
	String projectName;
	String projectStatus;
	int teamSize;
	List<String> teammembers;
	ProjectManager projectManager;
		
	
	public Project(String projectName, String projectStatus, int teamSize, List<String> teammembers,
			ProjectManager projectManager) 
	{
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamSize = teamSize;
		this.teammembers = teammembers;
		this.projectManager = projectManager;
	}

	public String getProjectName() {
		return projectName;
	}

	public String getProjectStatus() {
		return projectStatus;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public List<String> getTeammembers() {
		return teammembers;
	}

	public ProjectManager getProjectManager() {
		return projectManager;
	}

	
}

class ProjectManager
{
	String name;
	String empId;
	public ProjectManager(String name,String empId)
	{
		super();
		this.name=name;
		this.empId=empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	
}

public class PojoClass 
{
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException 
	{	
	ArrayList<String> teammates = new ArrayList<String>();
	teammates.add("haque");
	teammates.add("atul");
	teammates.add("saif");
	
	Random r=new Random();
	int rNo = r.nextInt(500);
	
	ProjectManager projectManager=new ProjectManager("sachin", "sachin123");
	Project projectObject=new Project("shoProd"+rNo, "continue", 10, teammates,projectManager);
	ObjectMapper objM=new ObjectMapper();
	objM.writeValue(new File("./pojoPractice.json"), projectObject);
	
	}
}
