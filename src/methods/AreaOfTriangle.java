package methods;

public class AreaOfTriangle {

	public static void main(String[] args) {

		AreaOfTriangle ar = new AreaOfTriangle();
		ar.Triangle(11, 10);
		
	}
	
	public void Triangle(int b,int h) {
		
		double area=0.5*b*h;
		System.out.println("Area of triangle: "+area);
		
	}

}
