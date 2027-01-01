class Row_02_Patterns{
	public static void main(String[] args) {

      {
		System.out.println();
		System.out.println("Pattern 1");

		int N = 5;
		for(int i = 1; i<=2*N; i++){
			 if(i<=N){
			 	 for(int j = 5; j>=(i); j--){
			 	 	  System.out.print("*");
			 	 }
			 	 System.out.println();
			 }else{
			 	for (int j = 1; j <= i - N + 1; j++) {
                    System.out.print("*");
                }
			 	System.out.println();
			 }
		}

      }

      {
      	   System.out.println();
      	   System.out.println("Pattern 2");

      	   int N = 5; 
      	   for(int i = 1; i<2*N; i++){
      	   	   if(i<=N){
      	   	   	  for(int j = (N - i+1); j>=1; j--){
      	   	   	  	  System.out.print((N - i+1));
      	   	   	  }
      	   	   	  System.out.println();
      	   	   }else{
      	   	   	  for (int j = 1; j<=(i - N +1); j++) {
      	   	   	  	  System.out.print((i - N + 1));
      	   	   	  }
      	   	   	  System.out.println();
      	   	   }
      	   }
      }
      {
      	   System.out.println();
      	   System.out.println("Pattern 3");
           
           int N = 5;
           for(int i =1; i<2*N; i++){
           	   if(i<=N){
           	   	  for(int j = (N - i + 1); j>=1; j--){
           	   	  	  System.out.print(j);
           	   	  }
           	   	  System.out.println();
           	   }else{
           	   	  for(int j = (i - N + 1); j>=1; j--){
           	   	  	 System.out.print(j);
           	   	  }
           	   	  System.out.println();
           	   }
           }

      }
      {
      	    System.out.println();
      	    System.out.println("Pattern 4");

      	    int N = 5; 
      	    for(int i = 1; i<2*N; i++){
      	    	 if(i<=N){
      	    	 	 for(int j = 1; j<=(N - i + 1); j++){
      	    	 	 	  System.out.print(j);
      	    	 	 }
      	    	 	 System.out.println();
      	    	 }else{
      	    	 	 for(int j =1; j<=(i - N + 1); j++){
      	    	 	 	 System.out.print(j);
      	    	 	 }
      	    	 	 System.out.println();
      	    	 }
      	    }
      }
      {

      	    System.out.println();
      	    System.out.println("Pattern 5");

      	    int N = 5;

      	    for(int i =1; i<2*N; i++){
      	    	 if(i<=N){
      	    	 	 for(int j = 5; j>=i; j--){
      	    	 	 	 System.out.print(j);
      	    	 	 }
      	    	 	 System.out.println();
      	    	 }else{
      	    	 	  for(int j =5; j>=(2*N - i); j--){
      	    	 	  	 System.out.print(j);
      	    	 	  }
      	    	 	  System.out.println();
      	    	 }
      	    }
      }

      {
      	    System.out.println();
      	    System.out.println("Pattern 6");

      	    int N = 5;
      	    for(int i =1; i<2*N; i++){
      	    	 if(i <=N){
      	    	 	 for(int j = i; j<=5; j++){
      	    	 	 	 System.out.print(j);
      	    	 	 }
      	    	 	 System.out.println();
      	    	 }else{
      	    	 	  for(int j = (2*N - i); j<=5; j++){
      	    	 	  	 System.out.print(j);
      	    	 	  }
      	    	 	  System.out.println();
      	    	 }
      	    }
      }
      {
      	   System.out.println();
      	   System.out.println("Pattern 7");

      	   int N = 5;
      	   for(int i = 1; i<2*N; i++){
      	   	   if (i<=5) {

      	   	   	   for(int j = (N-i+1); j>=1; j--){

      	   	   	   	    if(i%2 == 1){
      	   	   	   	    	 System.out.print((char)(64 + (N-i+1)));
      	   	   	   	    }else{
      	   	   	   	    	 System.out.print((char)(96 + (N-i+1)));
      	   	   	   	    }
      	   	   	   }
      	   	   	   System.out.println();
      	   	   	
      	   	   }else{
      	   	   	  for(int j =1; j<=(i-N+1); j++){
      	   	   	  	  if(i%2 == 1){
      	   	   	  	  	 System.out.print((char)(64 + (i - N +1)));
      	   	   	  	  }else{
      	   	   	  	  	  System.out.print((char)(96 + (i - N + 1)));
      	   	   	  	  }

      	   	   	  }
      	   	   	  System.out.println();
      	   	   }
      	   }
      }
      {
      	     System.out.println();
      	     System.out.println("pattern 8");
      }
      {
      	     System.out.println();
      	     System.out.println("Pattern 9");
      }

      {
      	    System.out.println();
      	    System.out.println("Pattern 10");

      	    int N = 5; 
      	    for(int i =1; i<2*N; i++){
      	    	  if(i <=N){
      	    	  	  for(int j = 5; j>=i; j--){
      	    	  	  	  if(j%2 == 1){
      	    	  	  	  	  System.out.print((char)(64 + j));
      	    	  	  	  }else{
      	    	  	  	  	  System.out.print((char)(96 + j));
      	    	  	  	  }
      	    	  	  }
      	    	  	  System.out.println();
      	    	  }else{
      	    	  	  for(int j = 5; j>=(2*N - i); j--){
      	    	  	  	  if(j%2 ==1){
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