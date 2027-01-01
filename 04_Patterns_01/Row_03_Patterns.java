class Row_03_Patterns{
	public static void main(String[] args) {
	{
         System.out.println("Pattern 01");

         int N = 5;
         for(int i = 1; i<= N; i++){

         	// spaces
            for(int sp=N-1; sp>=i; sp--){
            	System.out.print(" ");
            }
         	// stars
         	for(int j=1; j<= i; j++){
         		System.out.print("*");
         	}
         	System.out.println();
         }

    }
    {     
         System.out.println();
         System.out.println("Pattern 2");
           int A = 5;
         for(int i = 1; i<= 5; i++){

         	//spaces 
         	for (int sp = A-1; sp>=i; sp--){
         		System.out.print(" ");
         	}
         	for(int j=1; j<= i; j++){
         		System.out.print(i);
         	}
         	System.out.println();
         }
    }
    {

          System.out.println();
          System.out.println("Pattern 3");

          for (int i = 5; i>= 1; i-- ){
          	  
          	  // spaces
              for(int sp= 0; sp<=i-1; sp++){
              	System.out.print(" ");
              }
          	  // Values
          	  for (int j=1; j<= 6-i; j++){

          	  	  System.out.print(i);
          	  }

          	  System.out.println();
          }
     }

     {

             System.out.println();
             System.out.println("Pattern 4");

             for(int i =1; i<=5; i++){

             	// spaces 
             	
                for(int sp=4; sp>=i; sp--){
                	System.out.print(" ");
                }
             	// Values

             	for(int j =1; j<=i; j++){
             		System.out.print(j);
             	}
             	System.out.println();
             }
     }

     {

             System.out.println();
             System.out.println("Pattern 5");

             for(int i=1; i<=5; i++){

             	//spces
             	for(int sp=4; sp>=i; sp--){
             		System.out.print(" ");
             	}
                //Values
             	for(int j=i; j>=1; j--){
             		System.out.print(j);
             	}

             	System.out.println();
             }
     }


     {

             System.out.println();
             System.out.println("Pattern 6");

             for(int i=5; i>=1; i--){

             	//spaces
             	for(int sp=1; sp<= i-1; sp++){
             		System.out.print(" ");
             	}

             	//Values
             	for(int j=5; j>=i; j--){
             		System.out.print(j);
             	}

             	System.out.println();
             }
     }

     {

             System.out.println();
             System.out.println("Pattern 7");

             for(int i=5; i>=1; i--){

             	//spaces
             	for(int sp=1; sp<=i-1; sp++){
             		System.out.print(" ");
             	}
             	// Values
             	for(int j =i; j<=5; j++){
             		System.out.print(j);
             	}
             	System.out.println();
             }
     }
     {
        System.out.println();
        System.out.println("Pattern 9");

        for(int i = 5; i>=1; i--){
            //spaces
            for(int sp = 1; sp<i; sp++){
                System.out.print(" ");
            }
            //values
            for(int j = 5; j>= i; j--){
                System.out.print((char)(96 + i));
            }
            System.out.println();
        }
     }

     {
        System.out.println();
        System.out.println("Pattern 11");

        for(int i = 5; i>=1; i--){
            //spcaes
            for(int sp = 1; sp<i; sp++){
                System.out.print(" ");
            }
            // Values
            for(int j = 5; j>=i; j--){
                System.out.print((char)(64 + j));
            }
            System.out.println();
        }
     }


	}
}