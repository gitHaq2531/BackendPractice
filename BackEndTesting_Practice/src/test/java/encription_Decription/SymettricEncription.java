package encription_Decription;

import org.testng.annotations.Test;

public class SymettricEncription 
{
@Test
public void encryptTest() throws Exception
{
	String privateKey="Ac03tEam@j!tu_#1";
	String data="Afzaul";
	
	EncryptAndDecriptUtility ed=new EncryptAndDecriptUtility();
	String encryptedData = ed.encrypt(data, privateKey);
	
	String decryptedData = ed.decrypt(encryptedData, privateKey);
	
	System.out.println(encryptedData);
	System.out.println(decryptedData);
	
}
}
