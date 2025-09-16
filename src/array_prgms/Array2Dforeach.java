package array_prgms;

public class Array2Dforeach {

	public static void main(String[] args) {

		int a[][]= {{10,9,30},{11,22,33},{16,23,66}};
		
		System.out.println("Print array");
		for(int i[]:a) {
			for(int j:i) {
				System.out.print(j+" ");
			}
			System.out.println(" ");
		}


	}

}
