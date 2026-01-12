package FlowcontrolStatement.decisionstmt;

public class Pattern4 {
	public static void main(String[] args) {
        int n =3;
		for(int i =1;i<=3;i++) {
			for(int j =1;j<=3;j++) {
				if(i+j==n+1) { // >= for above the diagonal and <= for below the diagonal
					System.out.print("*");
					
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}
}
	
