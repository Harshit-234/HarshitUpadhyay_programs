package FlowcontrolStatement.decisionstmt;

public class Program3 {
	
	public static void main(String[] args) {
		//special 2 digit number
		//29--> (2+9) + (2*9)-->11+18-->29
		
		int n=29;
		int temp=n;
		int last=n%10;
		int first=n/10;
		int sum=last+first;
		int product=last*first;
		if(temp==(sum+product)) {
			System.out.println("Special 2 digit number");
		}
		else {
			System.out.println("Not a special 2 digit number");
		}
		
		
		
		
		
	}

}
