import java.util.*;
class Program10{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Q. Print all factors of a given number");
          
          System.out.print("Enter the Num:");
          long num = sc.nextInt();
           
           if(num < 1){
               System.out.print("Enter the val greater than 2");
           }else{
                System.out.print("Factors: ");
                for(int i =1; i<=num; i++){

                     if(num % i == 0){
                         System.out.print(i + " ");
                     }
                }
           }


		sc.close();
	}
}