package problem;

public class Swapping_two_Number {
	
	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		
		System.out.println("Before Swapping");
		System.out.println("a is " + a);
		System.out.println("b is " + b);
		
		int temp = a;
		a=b;
		b=temp;
		
		System.out.println("After Swapping");
		System.out.println("a is " + a);
		System.out.println("b is " + b);
	}

}
