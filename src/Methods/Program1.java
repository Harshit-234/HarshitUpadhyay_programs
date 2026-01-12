package Methods;

public class Program1 {
	public static void main(String[] args) {
		
		demo();//no argument method
		
		test(10); //formal argument
		//actual argument
	}
	public static void demo() { //no argument method
		System.out.println("DEMO");
	}
	
	public static void test(int a) { //parameterized method
		System.out.println("test");
	}

}

//function and local variables are executed inside stack area
//stack overflow error/runtime error occurs since memory(stack area) is full.