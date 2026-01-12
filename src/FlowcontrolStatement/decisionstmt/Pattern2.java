package FlowcontrolStatement.decisionstmt;

public class Pattern2 {
	
	public static void main(String[] args) {
		
		for(int i =1;i<=3;i++) {
			for(int j =1;j<=3;j++) {
				if(i==j) { //rows and columns are equal
					System.out.print("*");
					}else {
				System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
