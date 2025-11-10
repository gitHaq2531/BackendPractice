package mocking;

import org.mockito.Mockito;

class PANCard
{
	public String isValidPan(String panCardNo)
	{
		if(panCardNo.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}"))
		{
			return "is valid pan";
		}
		else
		{
			return "is invalid pan";
		}
	}
	
	//mock object...
	public static PANCard getMockObject()
	{
		PANCard mockObj = Mockito.mock(PANCard.class);
			Mockito.when(mockObj.isValidPan("AZTPH3864A")).thenReturn("valid pan card");
			Mockito.when(mockObj.isValidPan("AZTPH3864B")).thenReturn("valid pan card");
			Mockito.when(mockObj.isValidPan("AZTPH3864C")).thenReturn("invalid pan card");

		return mockObj;
	}
}

public class PanCardMock 
{
	public static void main(String[] args) 
	{
		PANCard mockObject = PANCard.getMockObject();
		System.out.println(mockObject.isValidPan("AZTPH3864B"));
	}
}
