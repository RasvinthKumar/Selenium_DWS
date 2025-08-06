package genericUtility;

import java.time.LocalDateTime;
import java.util.Random;
/**
 * @author Rasvinth
 */
public class JavaUtility {
	/**
	 * This method  will read the system date and time in string format
	 * @ String
	 */
	public String getSystemTime() {
		return LocalDateTime.now().toString().replace(":", "-");
	}
	/**
	 * This method will return random number within 1000
	 * @return int
	 */
	public int getRandomNumber() {
		Random rd=new Random();
		return rd.nextInt(1000);
	}
}
