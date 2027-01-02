import java.util.Scanner;
class ShiftDigit{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("lets Shift the Digit to Last :");
		int num = sc.nextInt();
		int cnt = 1;
		int temp = num; // whole no as it is

		while(num > 9){
			 num = num / 10;
			 cnt = cnt * 10;
			 //here count  //1* 10 = 10 // 10 * 10 // 100 * 10 like that Buddy
		}
		 
		int rem = temp % cnt;
		System.out.println(rem + "  Previous opeartion");
		System.out.println("Shifted:" + (rem + "" +num));

		System.out.println("Now Lets shift digit to Last to first:");


		int num2 = sc.nextInt();
		
		int rem2 = num2 % 10;
		num2 = num2 / 10;
		System.out.println("Shifted: " + rem2 + "" + num2);
	}
}