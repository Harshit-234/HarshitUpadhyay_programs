package operators.logical;

public class Logical_and_or_not {
	
	public static void main(String[] args) {
		int a = 5;
		System.out.println(a>10 && ++a>a);
		System.out.println(a);
		
		System.out.println(false || true || false);
		int b = 6;
		System.out.println(b>10 || ++b>10);
		System.out.println(b);
		
		System.out.println(!(b<10) && ++b>10);
		System.out.println(b);
		
		
		
	}

}
