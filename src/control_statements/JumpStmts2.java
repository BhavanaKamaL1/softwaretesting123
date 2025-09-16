package control_statements;

public class JumpStmts2 {

	public static void main(String[] args) {


		for(int i=1;i<=10;i++) {
			if(i==5) {
				
				continue;			 //skip the mentioned value then continue
			}
			System.out.println(i);
		}
	}

}
