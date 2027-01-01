import java.util.*;
class Program01{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("Enter the Val: ");
         int N = sc.nextInt();

         if(N < 0){
         	N = N * -1; // Number Becomes Positive here 
         }
         int cnt = 0;
         while(N > 0){
         	N = N / 10;
         	cnt++;

         }
         System.out.println("Count is: " + cnt);
     sc.close();

	 }
}