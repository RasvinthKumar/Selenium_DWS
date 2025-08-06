package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * @author Rasvinth
 */
public class FileUtility {
	/**
	 * This method will read data from property file and return value to caller
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String getDataFromProperty(String key) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/commondata.properties");
		Properties pop=new Properties();
		pop.load(fis);
		return pop.getProperty(key);
	}
}
