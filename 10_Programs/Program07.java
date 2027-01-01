import java.util.*;
class Program07{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("|| Check Palimdome of a number Program ||");
         System.out.println("Enter the Val Buddy: ");
         int num = sc.nextInt();

         int temp = num;

         int revv = 0;
         while ( num > 0){
         	 int rem = num % 10;
         	 revv = revv * 10 + rem;
         	 num = num / 10;
         }    
         if( temp == revv){
            System.out.print("Given Num is Palindrome " + temp);
         }else{
             System.out.print("Given Num is not Palindrome "+ temp + " != " + revv );
         }
         
     sc.close();

	 }
}