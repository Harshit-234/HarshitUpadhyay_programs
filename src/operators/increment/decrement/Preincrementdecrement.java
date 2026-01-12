package operators.increment.decrement;

public class Preincrementdecrement {
	public static void main(String[] args) {
		int a =3;
		int b= ++a + a++;
		int c = b++ + ++a + b++ + a++;  //same for decrement
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
	}

}
