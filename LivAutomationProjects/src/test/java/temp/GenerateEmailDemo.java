package temp;

import java.util.Date;

public class GenerateEmailDemo {
	
	public static void main(String[] args) {
		Date date = new Date();
		String dateString = date.toString();
		String noSpaceString = dateString.replaceAll(" ", "");
		String noColonandSpace = noSpaceString.replaceAll(":", "");
		String timestampemail = noColonandSpace+"@gmail.com";
		System.out.println(timestampemail);
	}

}
