package encription_Decription;

import java.util.Base64;

import org.testng.annotations.Test;

public class Encode_Decode_Data 
{
@Test
public void encodeAndDecode()
{
//encoding....(encriptioin)
	
	String data="rmgyantra:rmgy@9999";
	String encodedData=new String(Base64.getEncoder().encode(data.getBytes()));
	System.out.println(encodedData);
	
	
//decode....(decription)
	
	String decodedData=new String(Base64.getDecoder().decode(encodedData.getBytes()));
	System.out.println(decodedData);
}
}
