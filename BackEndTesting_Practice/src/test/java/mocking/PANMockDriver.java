package mocking;

public class PANMockDriver 
{
public static void main(String[] args) 
{
	PANMock panMockObj = PANMock.getPanObject();
	System.out.println(panMockObj.isValidPan("AZTPH3864K"));
}
}
