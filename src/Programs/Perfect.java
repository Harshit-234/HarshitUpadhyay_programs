package Programs;

public class Perfect {
	
	public static void main(String[] args) {
		int n =28;
		int sum = 0;
		int i=1;
			while(i<n) {
				if(n%i==0) {
					sum=sum+i;
					
					System.out.println("Factors: "+i);
				}	
				i++;
			}
			if(sum==n) {
				System.out.println("Perfect Number: "+sum);
			}
		
	}

}
