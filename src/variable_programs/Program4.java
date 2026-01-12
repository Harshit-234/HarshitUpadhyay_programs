package variable_programs;

public class Program4 {
	public static void main(String[] args) {
		//implicit typecasting or widening
		byte b=20;
		int b1 = b;
		System.out.println(b1);
		
		//explicit typecasting or narrowing
		int i1=20;//4 byte
		byte i2=i1;//1 byte
		
		System.out.println(i2);
	}

}
