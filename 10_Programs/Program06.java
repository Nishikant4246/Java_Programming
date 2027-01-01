import java.util.*;
class Program06{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("|| Reverse a number Program ||");
         System.out.println("Enter the Val Buddy: ");
         int num = sc.nextInt();

         int revv = 0;
         while ( num > 0){
         	 int rem = num % 10;
         	 revv = revv * 10 + rem;
         	 num = num / 10;
         }    
         System.out.print("Revv: "+ revv);
         
     sc.close();

	 }
}