import java.util.*;
class Program11{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Q. Calculate the factorial of a number");
          
          System.out.print("Enter the Num:");
          long num = sc.nextInt();

          long fact = 1;
           
           if (num < 0) {
                System.out.println("Factorial does not exist for negative numbers.");
           
            }else{
                
                for(long i = num; i>=1; i--){
                     fact = fact * i;
                }
                System.out.println("Fact: " + fact);
           }
           


		sc.close();
	}
}