package methods;

public class Task2 {

	public static void main(String[] args) {
		
		String s3="selenium webdriver is used for webapplication tesing";
		
		String s[]=s3.split(" ");
		for(String temp:s) {
			
			System.out.println(temp);
			if(temp.contains("webapplication")) {
				break;
			}
				
		}
		
	}

}
