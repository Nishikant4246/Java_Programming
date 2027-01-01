public class Row_01_Patterns{
	public static void main(String[] args) {
		{
			System.out.println();
			System.out.println("Pattern 01");

			int N = 5;

			for(int i = 1; i<2*N; i++){
				//1st Half
				if(i<=N){
                    for(int j = 1; j<=i; j++){
                    	 System.out.print("*");
                    }
                    System.out.println();
				}else{
					for(int j = 4; j>=i-N; j--){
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
			for(int i = 1; i<2*N; i++){

				if(i<=N){
					for(int j =1; j<=i; j++){
						System.out.print(i);
					}
					System.out.println();
				}else{
					for(int j = i; j<2*N; j++){
						 System.out.print((2*N-i));
					}
					System.out.println();
				}
			}
		}

		{
			System.out.println();
			System.out.println("Pattern 3");

			int N = 5; 
			for(int i = 1; i<2*N; i++){

				if(i<=5){
					for(int j = i; j>=1; j--){
						 System.out.print(j);
					}
					System.out.println();
				}else{
					for(int j = 2*N - i; j>=1; j--){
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
			// i<2*N means i = 1 2 3 4 5 6 7 8 9

			for(int i = 1; i<2*N; i++){
				if(i<=N){
					for(int j = 1; j<=i; j++){
                         System.out.print(j);
					}
					System.out.println();
				}
				else{
					for(int j = 1; j<=2*N-i; j++){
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

			for( int i = 1; i<2*N; i++){
                   if(i<=5){
                   	   for(int j = 5; j>=(N-i+1); j--){
                   	   	   System.out.print(j);
                   	   }
                   	   System.out.println();
                   }else{
                   	   for(int j = 5; j>=(i-N+1); j--){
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
			for(int i = 1; i<2*N; i++){
                  if(i<=N){
                  	 for(int j = (N - i + 1); j<=5; j++){
                  	 	System.out.print(j);
                  	 }
                  	 System.out.println();
                  }else{
                  	 for(int j = (i-N+1); j<=5; j++){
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

            for(int i = 1; i < 2*N; i++) {

                   if(i <= N) {

                        for(int j = 1; j <= i; j++) {

                            if(i % 2 == 1) {
                               System.out.print((char)(64 + i));
                            } 
                            else {
                                System.out.print((char)(96 + i));
                            }
                        }
                        System.out.println();

                    }else{

                        for(int j = 1; j <= 2*N - i; j++) {

                           if((2*N - i) % 2 != 0) {
                              System.out.print((char)(64 + (2*N - i)));
                            }
                            else {
                              System.out.print((char)(96 + (2*N - i)));
                            }
                        }
                         System.out.println();
                        }
                    }
		    }

		    {
		    	System.out.println();
		    	System.out.println("Pattern 08");

		    	int N = 5;
		    	for(int i = 1; i<2*N; i++){

		    		if(i <=N){
		    			for(int j = 1; j<=i; j++){

		    				if(j % 2 == 1){
		    					System.out.print((char)(64 + j));
		    				}else{
		    					System.out.print((char)(96 + j));
		    				}
		    			}
		    			System.out.println();

		    		}else{
		    			for(int j = 1; j<(2*N - i); j++){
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
		    	System.out.println("Pattern 9");

		    	int N = 5;
		    	for(int i = 1; i<2*N ; i++){

		    		if(i<=5){
		    			for(int j = i; j>=1; j--){
		    				if(j % 2 == 1){
		    					System.out.print((char)(64 + j));
		    				}else{
		    					System.out.print((char)(96 + j));
		    				}
		    			}
		    			System.out.println();
		    		}else{
		    			for(int j = (2*N - i); j>=1; j--){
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
		    	System.out.print("Pattern 11");

		    	int N = 5;
		    	for(int i = 1; i<2*N; i++){
		    		if(i<=N){
		    			 for(int j = (N-i+1); j<=5; j++){
		    			 	  if(j % 2 == 1){
		    			 	  	  System.out.print((char)(64 + j));
		    			 	  }else{
		    			 	  	  System.out.print((char)(96 + j));
		    			 	  }
		    			 }
		    			 System.out.println();
		    		}else{
		    			  for(int j = (i - N + 1); j<=5; j++){
		    			  	   if(j % 2 == 1){
		    			  	   	  System.out.print((char)( 64 + j));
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