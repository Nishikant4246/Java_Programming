import java.util.*;
class Program_09{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Q. Find the power of any number using a for loop");
          
          System.out.print("Enter the Num:");
          long num = sc.nextInt();
          //Approach 1 for loop 
          System.out.print("Enter the Power:");
          long pow = sc.nextInt();
          if (pow < 0) {
               pow = pow * -1;
               long ans = 1;

             for(int i=1; i<=pow; i++){
                  ans = ans * num ;     
                }

                double newAns = 1.0/ans;
             System.out.print("-" + newAns);
                             
          }else{
               long ans = 1;

          for(int i=1; i<=pow; i++){
                  ans = ans * num;
          }
          System.out.print(ans);
          }


		sc.close();
	}
}