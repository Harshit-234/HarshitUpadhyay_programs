package Programs;

public class Automorphic {
	
	public static void main(String[] args) {
		
		int n= 376;
		int square= n*n; 
		int temp=n; 
		int d= 1;
		
		while(temp>0) {
		
			d*=10;  //d= d*10;---> 1*10=10---> 10*10=100;
			temp/=10;// temp=temp/10;--> 25/10-->2--->2/10-->0
		}
		
		if(square%d==n) {
		System.out.println("Automorphic Number: " +n);
		} else {
			System.out.println("Not an automorphic number");
		}
		
	}

}
