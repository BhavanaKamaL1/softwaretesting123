package methods;

public class BasicMethods {

	public static void main(String[] args) {

		String a="WElcome";
		System.out.println(a.length());   
		
		String s1="Hello";
		String s2="World";
		System.out.println(s1.concat(s2));
		
		// + operator to concatinate 2 strings
		
//		System.out.println(s1+s2);
//		System.out.println(s1+1+2);
//		System.out.println(1+2+s1);
		System.out.println();
		
		String d="WelCome";
		System.out.println(d.toLowerCase());
		System.out.println(d.toUpperCase());
		System.out.println(d.startsWith("h"));
		System.out.println(d.endsWith("w"));
		
		System.out.println();
		
		
		String x="Abcd";
		String y="abcd";
		System.out.println(x.equals(y));
		System.out.println(y.equalsIgnoreCase(y));
		
		System.out.println();
		
		String m="mother";
		System.out.println(m.contains("Mo")); //it is case sensitive
		System.out.println(m.contains("mo"));
		
		System.out.println();

		System.out.println(m.replace("mo", "sr"));
		System.out.println();

		
		String a1="  Bhavana";
		System.out.println(a1);
		System.out.println(a1.trim()); //trim white space
		
		System.out.println();
		
		String a2="abcdef";
		System.out.println(a2.charAt(3));
		String a3="Bhavana";
		System.out.println(a3.substring(3));  //Starting index 3
		System.out.println(a3.substring(1,4)); //staring and ending index given 
		
		System.out.println();
		
		System.out.println("using split function");
		String q1="welcome to lumainar";
		String word[]=q1.split(" ");
		
		for(String temp:word) {
			System.out.println(temp);
			
			
			
			
			System.out.println();
			System.out.println("using toCharArray ");
			
			String g1="Euphoria";
			char d1[]=g1.toCharArray();
			
			for(char e1:d1) {
				System.out.println(e1);
			}
		}
		
	}
	

}
