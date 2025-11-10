package mocking;

import org.mockito.Mockito;

public class PANMock 
{

	public String isValidPan(String panNo)
	{
		if(panNo.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}"))
		{
			return "is valid";
		}
		else
		{
			return "is invalid";
		}
	}
	
	public static PANMock getPanObject()
	{
		PANMock panObj=Mockito.mock(PANMock.class);
		Mockito.when(panObj.isValidPan("AZTPH3864K")).thenReturn("valid pancard");
		Mockito.when(panObj.isValidPan("ABCDY8765Y")).thenReturn("invalid pan");
		return panObj;
	}
}
