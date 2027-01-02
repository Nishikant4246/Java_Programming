
import java.util.*;
class ArmstrongNum{
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the Val:");
		 int num = sc.nextInt();

		 int temp = num;
		 int temp2 = temp;
		 int cnt = 0;
		 while(num > 0){
		 	 num = num / 10;
		 	 cnt++; // cnt calculated
		 }
		 System.out.println("cnt : " + cnt);
		 int result = 0;
		 while(temp > 0){
		 	int rem = temp % 10;
		 	result = result + (int)(Math.pow(rem, cnt));
		 	temp = temp / 10;
		 }
		 System.out.println("Result: " + result);

		 if(temp2 == result){
		 	System.out.println("ArmstrogNum");
		 }else{
		 	System.out.println("Not ArmstrongNum");
		 }

	} 
}