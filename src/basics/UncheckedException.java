package basics;

public class UncheckedException {

	public static void main(String[] args) {
		
		//Arithmetic Exception
		int a=10,b=0;
		int c=a/b;
		System.out.println(c);
		System.out.println("stopped");
		
		//NullPointerException
		String name=null;
		System.out.println(name.length());
		
		//ArrayIndexOutOfBoundsException
		int d[]=new int[4];
		System.out.println(d[5]);
		

	}

}
