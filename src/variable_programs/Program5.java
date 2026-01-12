package variable_programs;

public class Program5 {
	public static void main(String[] args) {
		double d=40.5;
		//typecast operator
		//narrowing process leads to data loss
		int i=(int)40.5;
		System.out.println(i);
		/*
		 * or
		 * System.out.println((int)40.5);
		 */
		byte b= (byte)128;
		System.out.println(b);
		
		/*
		 * 128-->-128
		 * 129-->-127
		 * 130-->-126.......
		 */
		int k= 1_4_0;
		System.out.println(k); 
	}

}
