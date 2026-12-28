package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import genericUtility.PropertiesUtility;

public class WritingDataToPropertiesFile {

	public static void main(String[] args) throws IOException {
//		FileInputStream fis=new FileInputStream("C:\\\\Users\\\\saksh\\\\OneDrive\\\\Documents\\\\testdata.properties");
//		Properties prop=new Properties();
//		prop.load(fis);
//		prop.setProperty("name", "robin");
//		System.out.println(prop);
//		FileOutputStream fos=new FileOutputStream("C:\\\\Users\\\\saksh\\\\OneDrive\\\\Documents\\\\testdata.properties");
//		prop.store(fos, "name is added");
		PropertiesUtility putil=new PropertiesUtility();
		putil.writeDataToProperties("name", "Robin", "Adding name");
		
	}
}
