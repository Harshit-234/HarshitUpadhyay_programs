package FlowcontrolStatement.decisionstmt;

public class binary {
	
	//decimal to binary
	public static void main(String[] args) {
		int n= 45;
	    int rem=0, binary=0,place=1;  //place for place value
	   
	   while(n!=0) {
		   rem=n%2;
		   binary= binary+ rem*place;
		   place= place*10;
		   n= n/2;
		   
	   }
	   System.out.println("Binary number: "+binary);
	   
	}
	

}
