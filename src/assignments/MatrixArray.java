package assignments;

public class MatrixArray {

	public static void main(String[] args) {
		int a[][] = {{1,2,3},{4,3,4,},{2,6,3}};
		
		System.out.println("3X3 matrix :");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}

	}

}
