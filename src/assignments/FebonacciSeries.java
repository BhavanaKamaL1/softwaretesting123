package assignments;

//0,1,1,2,3,5,8,13,21,34

public class FebonacciSeries {

	public static void main(String[] args) {
		int n= 10;
		int a = 0;
		int b = 1;
		int count = 1;
		
		System.out.println("fibonacci series of the number " +n+ " is");
		while(count<=n) {
			System.out.println(a+" ");
			int temp =a+b;
			a=b;
			b=temp;
			count++;
		}

	}

}
