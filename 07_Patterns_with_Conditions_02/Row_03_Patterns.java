class Row_03_Patterns{
	public static void main(String[] args) {
		   {    
		   	    System.out.println("Pattern 01");


		        int N = 5;

		        for (int i = 1; i <= 2 * N - 1; i++) {

		            if (i <= N) {

		                // Spaces
		                for (int j = N; j > i; j--) {
		                    System.out.print(" ");
		                }

		                // Stars
		                for (int j = 1; j <= i; j++) {
		                    System.out.print("*");
		                }

		                System.out.println();

		            } else {

		                // Spaces
		                for (int j = 1; j <= i - N; j++) {
		                    System.out.print(" ");
		                }

		                // Stars
		                for (int j = 1; j <= (2 * N - i); j++) {
		                    System.out.print("*");
		                }

		                System.out.println();
		            }
		        }
    
		   }
		   {
		   	    System.out.println();
		   	    System.out.println("Pattern 02");

		   	    int N = 5; 
		   	    for(int i =1; i<2*N; i++){
		   	    	 if(i<=N){
		   	    	 	  //spcaes
		   	    	 	  for(int sp = N; sp>i; sp--){
		   	    	 	  	     System.out.print("_");
		   	    	 	  }
		   	    	 	  //Values
		   	    	 	  for(int j =1; j<=i; j++){
		   	    	 	  	   System.out.print((i));
		   	    	 	  }
		   	    	 	  System.out.println();
		   	    	 }else{
		   	    	 	  // spcaes
		   	    	 	   for(int sp=1; sp<=(i-N); sp++){
		   	    	 	   	 System.out.print("_");
		   	    	 	   }
		   	    	 	   //Values
		   	    	 	   for(int j =1; j<=(N*2 - i); j++){
		   	    	 	   	  System.out.print((N*2 - i));
		   	    	 	   }
		   	    	 	   System.out.println();
		   	    	 }
		   	    }

		   }

		   {

		   	   System.out.println();
		   	   System.out.println("Pattern 03");

		   	   int N = 5;
		   	   for(int i = 1; i<2*N; i++){
		   	   	  if(i<=N){
		   	   	  	  //spces
		   	   	  	   for(int sp = N; sp>i; sp--){
		   	   	  	   	   System.out.print("_");
		   	   	  	   }
		   	   	  	  //Values
		   	   	  	  for(int j = 1; j<=i; j++){
		   	   	  	  	 System.out.print(N-i+1);
		   	   	  	  } 
		   	   	  	  System.out.println();
		   	   	  }else{
		   	   	  	  //spcaes
		   	   	  	   for(int sp = 1; sp<=i-N; sp++){
		   	   	  	   	 System.out.print("_");
		   	   	  	   }
		   	   	  	  //values
		   	   	  	   for(int j = i; j<=(2*N-1); j++){
		   	   	  	   	  System.out.print(i-N+1);
		   	   	  	   } 
		   	   	  	   System.out.println();
		   	   	  }
		   	   }
		   }

		   {
		   	   System.out.println();
               System.out.println("Position 04");

               int N = 5;
               for(int i =1; i<2*N; i++){
               	   if(i<=5){
               	   	   //spcaes 
               	   	    for(int sp =N; sp>i; sp--){
               	   	    	 System.out.print("_");
               	   	    }
               	   	   //val
               	   	   for(int j = 1; j<=i; j++){
               	   	   	  System.out.print(j);
               	   	   } 
               	   	   System.out.println();
               	   }else{
               	   	  //spcaes
               	   	   for(int sp = 1; sp<=(i-N); sp++){
               	   	   	  System.out.print("_");
               	   	   }
               	   	   //values
               	   	   for(int j=1; j<=(2*N-i); j++){
               	   	   	  System.out.print(j);
               	   	   }
               	   	   System.out.println();
               	   }
               }
		   }

		   {
		   	   System.out.println();
		   	   System.out.println("Pattern 05");

		   	   int N = 5; 
		   	   for(int i =1; i<2*N; i++){
		   	   	   if(i<=N){
		   	   	   	   //spaces
		   	   	   	    for(int sp=N; sp>i; sp--){
		   	   	   	    	 System.out.print("_");
		   	   	   	    }
		   	   	   	    //values
		   	   	   	    for(int j =i; j>=1; j--){
		   	   	   	    	 System.out.print(j);
		   	   	   	    }
		   	   	   	    System.out.println();
		   	   	   }else{
		   	   	   	  //spcaes
		   	   	   	    for(int sp=1; sp<=(i-N); sp++){
		   	   	   	    	 System.out.print("_");
		   	   	   	    }
		   	   	   	  //values
		   	   	   	    for(int j = (2*N-i); j>=1; j--){
		   	   	   	    	System.out.print(j);
		   	   	   	    }  
		   	   	   	    System.out.println();
		   	   	   }
		   	   }
		   }

		   {

		   	   System.out.println();
		   	   System.out.println("Pattern 06");
		   	   int N = 5;
		   	   for(int i = 1; i<2*N; i++){
		   	   	    if(i<=5){
		   	   	    	//spcaes
		   	   	    	 for(int sp = N; sp>i; sp--){
		   	   	    	 	 System.out.print("_");
		   	   	    	 }
		   	   	    	//values
		   	   	    	for(int j = 5; j>=(N-i+1); j--){
		   	   	    		 System.out.print(j);
		   	   	    	} 
		   	   	    	System.out.println();
		   	   	    }else{
		   	   	    	//spcaes
		   	   	    	 for(int sp = 1; sp<=(i-N); sp++){
		   	   	    	 	 System.out.print("_");
		   	   	    	 }
		   	   	    	//values
		   	   	    	 for(int j = 5; j>=(i-N+1); j--){
		   	   	    	 	 System.out.print(j);
		   	   	    	 } 
		   	   	    	 System.out.println();
		   	   	    }
		   	   }
		   }
		   {
		   	   System.out.println();
		   	   System.out.println("Pattern 08");
		   	   int N =5; 
		   	   for(int i =1; i<2*N; i++){
		   	   	   if(i<=5){
		   	   	   	   //spaces
		   	   	   	   for(int sp =N; sp>i; sp--){
                            System.out.print("_");
		   	   	   	   }
		   	   	   	   //values
		   	   	   	   for(int j = 1; j<=i; j++){
		   	   	   	   	   if(i%2 == 1){
		   	   	   	   	   	  System.out.print((char)(64 + (N-i+1)));
		   	   	   	   	   }else{
                              System.out.print((char)( 96 + (N-i+1)));
		   	   	   	   	   }
		   	   	   	   }
		   	   	   	   System.out.println();
		   	   	   }else{
		   	   	   	   //spcaes
		   	   	   	   for(int sp = 1; sp<=(i-N); sp++){
		   	   	   	   	   System.out.print("_");
		   	   	   	   }
		   	   	   	   //values
		   	   	   	   for(int j = (2*N - i); j>=1; j--){
		   	   	   	   	   if(i % 2 == 1){
		   	   	   	   	   	   System.out.print((char)(64 + (i-N+1)));
		   	   	   	   	   }else{
		   	   	   	   	   	   System.out.print((char)(96+ (i-N+1)));
		   	   	   	   	   }
		   	   	   	   }
		   	   	   	   System.out.println();
		   	   	   }
		   	   }



		   }


		   {

              System.out.println();
              System.out.println("Pattern 11");

              int N = 5;
              for(int i = 1; i<2*N; i++){
              	   if(i<=5){
              	   	   //spcaes
              	   	   for(int sp =N; sp>i; sp--){
              	   	   	     System.out.print("_");
              	   	   }
              	   	   //values
              	   	   for(int j = i; j>=1; j--){
              	   	   	   System.out.print((char)(64 + j));
              	   	   }
              	   	   System.out.println();
              	   }else{
              	   	  //spcaes
              	   	   for(int sp = 1; sp<=(i-N); sp++){
              	   	   	   System.out.print("_");
              	   	   }
              	   	   //val
              	   	   for(int j = (2*N-i); j>=1; j--){
              	   	   	    if(j % 2 == 1){
              	   	   	    	 System.out.print((char)(64 + j));
              	   	   	    }else{
              	   	   	    	 System.out.print((char)(96 + j));
              	   	   	    }
              	   	   }
              	   	   System.out.println();
              	   }
              }

		   }

		   {

		   	  System.out.println();
		   	  System.out.println("Pattern 13");

		   	  int N = 5;
		   	  for(int i = 1; i<2*N; i++){
		   	  	  if(i<=5){
		   	  	  	  //spaces
		   	  	  	  for(int sp = N; sp>i; sp--){
		   	  	  	  	  System.out.print("_");
		   	  	  	  }
		   	  	  	  //values
		   	  	  	  for(int j = (N-i+1); j<=5; j++){
		   	  	  	  	    if(j%2 == 1){
		   	  	  	  	    	System.out.print((char)(64 + j));
		   	  	  	  	    }else{
		   	  	  	  	    	System.out.print((char)(96 + j));
		   	  	  	  	    }
		   	  	  	  }
		   	  	  	  System.out.println();
		   	  	  }else{
		   	  	  	  //spcaes
		   	  	  	  for (int sp =1; sp<=(i-N); sp++) {
		   	  	  	  	  System.out.print("_");
		   	  	  	  }
		   	  	  	  //values
		   	  	  	  for(int j = (i-N+1); j<=5; j++){
		   	  	  	  	   if(j % 2 == 1){
		   	  	  	  	   	   System.out.print((char)(64 + j));
		   	  	  	  	   }else{
		   	  	  	  	   	   System.out.print((char)(96 + j));
		   	  	  	  	   }
		   	  	  	  }
		   	  	  	  System.out.println();
		   	  	  }
		   	  }
		   }


	}
} 