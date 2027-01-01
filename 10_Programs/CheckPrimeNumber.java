import java.util.*;
class CheckPrimeNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Val Buddy: ");
         
        int num = sc.nextInt();
        int cnt = 0;

        if(num <=1){
        	System.out.print(num + " Not Prime Boss");
        }else{

        	for(int i = 2; i<num; i++){
        	 if(num % i == 0){
        	 	 cnt++;
        	 }
        } 
        if(cnt == 0){
        	System.out.print(num + " is Prime Number");
        }else{
            System.out.print(num + " is Not Prime Number");
        }

        }
        
        
		

		sc.close();
	}
}