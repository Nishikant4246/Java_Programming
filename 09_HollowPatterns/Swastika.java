class Swastika{
	public static void main(String[] args) {
		 {
              System.out.println();
              System.out.println("Swatikkkkkk ");


        int N = 7;
        if( N % 2 == 0){
            N++;
        }
        int mid = (N + 1) / 2;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {

                if ((i == 1 && j >= mid) ||
                    (j == 1 && i <= mid) ||
                    (i == mid) ||
                    (j == mid) ||
                    (i == N && j <= mid) ||
                    (j == N && i >= mid)) {

                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
	}


	{
		 // Optimized code Buddy 
		   int N = 15;
	 			 for(int i = 1; i<=N; i++){
	 			 	 //stars and spaces
	 			 	 for(int j = 1; j<=N; j++){
	 			 	 	  if(i == 1 || i == N || j == 1 || j == N){
	 			 	 	  	   System.out.print("*");
	 			 	 	  }else{
	 			 	 	  	 System.out.print(" ");
	 			 	 	  }
	 			 	 }
	 			 	 System.out.println();
	 			}
	}
  }
}