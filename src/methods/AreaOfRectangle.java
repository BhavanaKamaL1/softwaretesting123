package methods;

public class AreaOfRectangle {

	public static void main(String[] args) {

		AreaOfRectangle ar=new AreaOfRectangle();
		System.out.println("Area of Rectangle: " +ar.Rectangle(5, 12));
		
	}
	
	public int Rectangle(int l,int b) {
		
		int area=l*b;
		return area;
	}

}
