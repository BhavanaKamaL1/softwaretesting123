package basics;

public class FinallyPrgm {

	public static void main(String[] args) {
		System.out.println("Started");
		
		try {
			int i=10;
			System.out.println(i/0);					//Arithmetic Exception
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
		
		finally {
			System.out.println("This is finally");
		}
		
		System.out.println("Stopped");
	}

}
