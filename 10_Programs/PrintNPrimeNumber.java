import java.util.*;
class PrintNPrimeNumber{
	public static void main(String[] args) {
		  

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Val Buddy: ");
         
        int num = sc.nextInt();
        
        if(num <=1){
        	System.out.print(num + " Not Prime Boss");
        }else{

        	for(int i =2; i<num;){
        		  for(int j =2; j < i; j++){
                        if(i % j == 0){
                           break;
                        }else{
                        	System.out.print(" "+ num);
                               i++;
                        }
                   
        		  }
        	}

        }
        
        
		

		sc.close();
	}
}