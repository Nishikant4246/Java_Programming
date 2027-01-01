import java.util.*;
class Program03{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("  Find the sum of the first and last digit of any number Program");
         System.out.println("Enter the Val Buddy: ");
         int num = sc.nextInt();

         if(num < 10){
         	 System.out.print("Bro you Entered the single digit so sum is : " + num);
         }else{
         	int lastDigit = num % 10; 


         while(num > 9){
              num = num / 10;
         }
         int firstDigit = num;

         int sum = firstDigit + lastDigit;
         System.out.print("Sum of F and L :" + sum);   
         }

               
         
     sc.close();

	 }
}