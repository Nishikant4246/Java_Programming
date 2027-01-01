import java.util.*;
class Program12{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("HCF of Two");
		System.out.print("Enter the Num 1: ");
		int num1= sc.nextInt();
		System.out.print("Enter thw Num 2: ");
		int num2 = sc.nextInt();
		int hcf =1;

		for (int i = 1; i <= num1 && i <= num2; i++) {
			if (num1 % i == 0 && num2 % i == 0) {
                hcf = i;
            }
        }

        System.out.println("HCF = " + hcf);

		sc.close();
		//for LCM Use LCM * HCF = Num1 * Num2 Buddy 
	}
}