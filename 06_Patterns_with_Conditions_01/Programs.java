class Programs{
	public static void main(String[] args) {

	   {
	   	  // Write a Java program to print all natural numbers from 1 to n. - using while loop
	   	System.out.println("Program 1");
                
        int n = 99;

         int i= 1;
         while(i<=n){
         	System.out.print(i + " ");
         	i++;
         }

        
	   }	

	   {
	   	//Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop
	   	   System.out.println();
           System.out.println("Program 2");
            
            int n = 100;

           for(int i = 1; i<=n; i++){
           	System.out.print(i + " ");
           }

	   }
	   {
	     	System.out.println();
	     	System.out.println("Program 3");

	   	//    Write a Java program to print all even numbers between 1 to 100. - using while loop
           
             int n = 100;
             int i = 1;
             while(i <= n){
             	if(i % 2 == 0){ 
             	   System.out.print(i + " ");

               }
               i++;

             }


	   }
	   { 
	   	   // Odd numbers
	   	   System.out.println();
	   	   System.out.println("Program 4");

	   	   int N= 100;
	   	   for(int i =1; i<=N; i++){
	   	   	   if(i % 2 == 1){
	   	   	   	  System.out.print(i + " ");
	   	   	   }

	   	   }

	   }
	   {

	   	  //Calculate sum of all Natural Number
	   	  System.out.println();
	   	  System.out.println("Program 5");

	   	  int N = 10;
	   	  int sum = 0;
	   	  for(int i = 1; i<=N; i++){
	   	  	  sum = sum + i;
	   	  }
	   	  System.out.println("Sum is:" + sum);
	   }
	   {
	   	  System.out.println();
	   	  System.out.println("Program 6");

	   	   int N = 100;
	   	   int sum = 0;
	   	   for(int i = 1; i<=N; i++){
	   		   if(i % 2 == 0){
	   			   sum = sum + i;
	   		    }
	   	    }
	   	   System.out.println("Even Sum is: " + sum);
	   }
	   {
	   	   // Write a Java program to find the sum of all odd numbers between 1 to n.

	   	   System.out.println();
	   	   System.out.println("Program 7");

	   	   int N = 100; 
	   	   int oddsum = 0;

	   	   for(int i = 1; i<=N; i++){
	   	   	   if(i % 2 == 1){
	   	   	   	  oddsum = oddsum + i;
	   	   	   }

	   	   }
	   	   System.out.println("Odd Sum is: " + oddsum);

	   }
	   {
	   	  //Write a Java program to print a multiplication table of any number.
           System.out.println();
           System.out.println("Program 8");

           int N = 11;

           for(int i = 1; i<=10; i++){
           	 System.out.println((N * i) + " ");
           }
           System.out.println("Buddy");
           for (int i = 5; i <= 5 * 10; i += 5) {
            System.out.println(i);
        }
          
	   }
		

	}
}