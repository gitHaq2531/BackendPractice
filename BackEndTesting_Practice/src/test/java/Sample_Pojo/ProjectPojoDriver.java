package Sample_Pojo;

import java.util.ArrayList;

public class ProjectPojoDriver 
{
	public static void main(String[] args) 
	{
		ArrayList<String> teamMembers=new ArrayList<String>();
		teamMembers.add("haque");
		teamMembers.add("afzaul");
		
		ProjectManager pobj=new ProjectManager("deepak", "TYP1234");
		ProjectCl pObj=new ProjectCl("vTiger", "Created", 0, teamMembers, pobj);

	}
}
