import java.util.*;
class FindLastDigit{
	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);

		  System.out.println("Hey Buddy404! Lets find all Digit from the Number:");
          //First Digit
		  {
			  System.out.println(" ▼ Enter the Val for Finding First Digit ▼  ");
			  int num = sc.nextInt();

	           while(num > 9){
	           	  num = num / 10;
	           }
	           System.out.println("First Digit is: " + num);
          }

          //Last Digit
          {
			  System.out.println("▼ Enter the Val Buddy for Finding Last Digit ▼ ");
			  int N = sc.nextInt();
			  System.out.println("LastDigit is : "+ N%10);
	          }

           //SecondLast Digit
           {
		   System.out.println("▼ Enter the Val Buddy for Finding Second LastDigit ▼ ");
		   int K = sc.nextInt();
		   K = K / 10;
		   K = K % 10;

		  System.out.println("SecondLastDigit is: "+(K));
           }

		  // Problem 4: Second Digit (From Left)
          {
		  System.out.println("▼ Find the Second Last Digit from Left ▼ ");

		  int num2 = sc.nextInt();
		  while(num2 > 99){
		  	 num2 = num2 / 10;
		  }
		  num2 = num2 % 10;

		  System.out.println("Second Last Digit From Left is: " + num2);
          }

		  // 🔢 Problem 6: Average of Digits
          {
		  System.out.println(" ▼ Find the Average of Digits ▼ ");
		  System.out.println("Enter The Digits without Spcace : ");

		  int num3 = sc.nextInt();
		  //1234
		  double sum = 0;
		  int cnt = 0;
		  while(num3 > 0){
             int rem = num3 % 10;
		  	 sum = sum + rem;
		  	 num3 = num3/10;
		  	 cnt++;
		  }

		  double avg = (sum / cnt);
		  System.out.println("Avg is : " + avg);
          }

		  System.out.println("--------------------------------------------------");

          {
		  System.out.println("Append the at Starting");
		  int num4 = sc.nextInt();
		  int temp = num4;

          int sum =0;
          while(num4 > 0){
          	 int rem = num4 % 10;
          	 sum = sum + rem;
          	 num4 = num4 / 10;
          }
          System.out.println("ANS: " +temp + sum); 
          }

		  System.out.println("--------------------------------------------------");

          {
          System.out.println("Append Sum of Digit at Starting");
          int num5 = sc.nextInt();
          int temp = num5;
          int sum =0;
          while(num5 > 0){
          	 int rem = num5 % 10;
          	 sum = sum + rem;
          	 num5 = num5 / 10; 
          }

          System.out.println("Ans: " + sum + temp);
          }

          {
		  System.out.println("Append one num to another");
		  System.out.print("Enter the first number:");
		  int num6 = sc.nextInt();
		  System.out.print("Enter the second Number:");
		  int num7 = sc.nextInt();

		  System.out.print(num6 + ""+ num7);
          }

          {
          System.out.print("Append the sum of 1st and last Digit sum at Starting and ending Bro:");
          }

		sc.close();

	}
}