package Sample_Pojo;

import java.util.List;

public class ProjectCl 
{
	String projectName;
	String projectStatus;
	int teamSize;
	List<String> teammembers;
	ProjectManager projectManager;
		
	
	public ProjectCl(String projectName, String projectStatus, int teamSize, List<String> teammembers,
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