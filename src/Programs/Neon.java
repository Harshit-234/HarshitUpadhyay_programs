package Programs;

public class Neon {
	public static void main(String[] args) {
		
		int n= 9,temp=n, sum=0;
		
		int num= n*n;
		
		while(num!=0) {
			sum= sum + num%10;
			num = num/10;
		}
		
		if(sum==n) {
		System.out.println("Neon number: "+temp);
		} else {
			System.out.println("Not a neon number");
		}
	}

}
