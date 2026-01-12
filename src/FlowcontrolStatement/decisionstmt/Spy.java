package FlowcontrolStatement.decisionstmt;

public class Spy {
	public static void main(String[] args) {
		
		int num = 123;
		int sum=0,prod=1;
		int temp=num;
	    while(num!=0) {
	    	sum= sum+num%10;
	    	prod=prod*num%10;
	    	num= num/10;
	    }
	    System.out.println(sum);
	    System.out.println(prod);
	    
	    if(sum==prod) {
	    		System.out.println("Spy number: " +temp);
	    }
	    else {
	    	System.out.println("not a Spy number");
	    }
	}

}
