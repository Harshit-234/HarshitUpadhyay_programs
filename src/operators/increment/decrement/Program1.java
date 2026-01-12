package operators.increment.decrement;

public class Program1 {
	public static void main(String[] args) {
		int a=10,b=30,c=40;
		//System.out.println(++a);--> 11
		//System.out.println(a++);//-->10
		//System.out.println(a);
		
		 b = a++ + b++;
		 c=  b++ + a++;
		System.out.println(b);
		System.out.println(a);
		System.out.println(c);
		
		
	}

}
