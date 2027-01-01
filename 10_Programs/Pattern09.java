import java.util.*;
class Program09{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Find the power of any number using a for loop");
          
          System.out.print("Enter the Num:");
          long num = sc.nextInt();
          //Approach 1 for loop 
          System.out.print("Enter the Power:");
          long pow = sc.nextInt();
          long ans = 1;

          for(int i=1; i<=pow; i++){
          	   ans = ans * num;
          }
          System.out.print(ans);


		sc.close();
	}
}