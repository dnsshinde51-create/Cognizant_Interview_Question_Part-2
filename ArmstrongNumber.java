package problem;

public class ArmstrongNumber {
	
	public static void main(String[] args) {
	
		int num = 153;
		int temp = num;
		int sum = 0;
		
		while (num > 0) {
			int r = num % 10;
			sum = sum + r * r * r;
			num = num / 10;
		}
		
		if(sum == temp) {
			System.out.println("Armstrong Number");
		}else {
			System.out.println("Not an Armstrong Number");
		}
		
	}
	
	
	

}
