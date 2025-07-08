package utilities;

import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;

public class JsonReader  {
	static String filePath = System.getProperty("user.dir") + "//src//test//resources//CarData.xml";
	
	public static String[] getCarData(){
		String[] carData = new String[5];
		try {
			File file = new File(filePath); 
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document doc = builder.parse(file);
			doc.getDocumentElement().normalize();
			
			
			carData[0] = doc.getElementsByTagName("city").item(0).getTextContent();
			carData[1] = doc.getElementsByTagName("carBrand").item(0).getTextContent();
			carData[2] = doc.getElementsByTagName("fuelType").item(0).getTextContent();
			carData[3] = doc.getElementsByTagName("name").item(0).getTextContent();
			carData[4] = doc.getElementsByTagName("mobileNumber").item(0).getTextContent();
			
			
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Data nreading from json is unsuccessful");
		}
		return carData;
		
	}
		

}
