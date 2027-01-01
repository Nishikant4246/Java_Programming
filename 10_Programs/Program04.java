import java.util.*;
class Program04{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("|| Find the sum of digits of any number Program ||");
         System.out.println("Enter the Val Buddy: ");
         int num = sc.nextInt();

         if(num < 10){
         	 System.out.print("Bro you Entered the single digit so sum is : " + num);
         }else{

         	int sum = 0;


         while(num > 0){
              int rem = num % 10;
              sum = sum + rem;
              num = num / 10;
         }
         System.out.println("Sum is: " + sum);

          }     
         
     sc.close();

	 }
}