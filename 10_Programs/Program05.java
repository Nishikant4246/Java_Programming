import java.util.*;
class Program05{
	 public static void main(String[] args) {
    
     Scanner sc = new Scanner(System.in);
         System.out.println("|| Find the Product of digits of any number Program ||");
         System.out.println("Enter the Val Buddy: ");
         int num = sc.nextInt();

         if(num < 10){
         	  int product = 1;
              num = num * -1;

              while(num > 0){
                int rem = num % 10;
                product = product * rem;
                num = num / 10;
         }
         System.out.println("Product is: " + "-"+ product);

         }else{

         	int product = 1;


         while(num > 0){
              int rem = num % 10;
              product = product * rem;
              num = num / 10;
         }
         System.out.println("Product is: " + product);

          }     
         
     sc.close();

	 }
}