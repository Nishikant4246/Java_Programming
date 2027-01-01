7-8import java.util.*;
class Program02{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("Find the first and last digit of any number Program");
         System.out.println("Enter the Val Buddy: ");
         int num = sc.nextInt();

         //edge Case 
         // if(num < 9){
         //    System.out.print(" Your First and Last Digit Remains same Buddy!" + num);
         // }



         int lastDigit = num % 10; // here we last one

         while( num > 9){
             num = num / 10;
         }
         int firstDigit = num; // here we get first one

         System.out.print("FirstDigit: " + firstDigit + " ");
         System.out.print("lastDigit: " + lastDigit);
        
         
         
     sc.close();

	 }
}