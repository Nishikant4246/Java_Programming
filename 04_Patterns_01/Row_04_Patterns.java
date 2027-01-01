class Row_04_Patterns{
	public static void main(String[] args) {
		
		{
			System.out.println();
			System.out.println(" Pattern 1 ");

			int N = 5;

			for(int i = 5; i>=1; i--){

				// spaces
                for(int sp=0; sp<=N-i-1; sp++){
                	System.out.print(" ");
                }

				//stars
				for(int j =i; j>=1; j--){
					System.out.print("*");
				}
				System.out.println();
			}


		}

		{
			System.out.println();
			System.out.println(" Pattern 2 ");
            

            for (int i=1; i<=5; i++) {
            	
            	//spaces
            	for(int sp=0; sp<=i-1; sp++){
            		System.out.print(" ");
            	}
                
                //numbers
                for(int j = i; j<=5; j++){
                	System.out.print(i);
                }
                System.out.println();

            }
			
            {
            	System.out.println();
            	System.out.println("Pattern 3");

            	for(int i=5; i>=1; i--){
            		for(int sp=0; sp<=5-i-1; sp++){
            			System.out.print(" ");
            		}
            		for(int j=i; j>=1; j--){
            			System.out.print(i);
            		}
            		System.out.println();
            	}
            }

            {
                int N = 5;
                System.out.println();
                System.out.println("Pattern 3");
                for(int i = 5; i>= 1; i--){
                    //spcaes
                    for(int sp=0; sp<=N-i-1; sp++){
                        System.out.print(" ");
                    }
                    //Values 
                    for(int j = 1; j<=i; j++){
                        System.out.print(i);
                    }
                    System.out.println();
                }
            }

            {
                System.out.println();
                System.out.println("Pattern 4");

                int N = 5;

                for(int i = 5; i>=1; i--){

                    //spaces
                    for(int sp=5; sp>i; sp--){
                        System.out.print(" ");
                    }
                    //Values 
                    for(int j = 1; j<= i; j++){
                        System.out.print(j);
                    }
                    System.out.println();
                }
            }


            {
                int N = 5;
                System.out.println();
                System.out.println("Pattern 5");

                for(int i = 5; i>= 1; i--){

                    //spces
                    for(int sp =0; sp<= N-i-1; sp++){
                        System.out.print(" ");
                    }
                    // Values 
                    for( int j = i; j>= 1; j--){
                        System.out.print(j);
                    }
                    System.out.println();
                }
            }

            {
                int N = 5;
                System.out.println();
                System.out.println(" Pattern 6"); 

                for(int i = 1; i<=5; i++){
                    //spces
                    for(int sp = 1; sp<i; sp++){
                        System.out.print(" ");

                    }
                    for(int j = 5; j>=i; j--){
                        System.out.print(j);
                    }
                    System.out.println();
                }
            }

            {
                System.out.println();
                System.out.println(" Pattern 7");
                
                for(int i=1; i<=5; i++){
                    //spaces
                    for(int sp = 0; sp<i; sp++){
                        System.out.print(" ");
                    }
                    //values
                    for(int j = i; j<= 5; j++){
                        System.out.print(j);
                    }
                    System.out.println();
                }

            }
            {
                System.out.println();
                System.out.println("Pattern 12");

                for(int i = 5; i>=1; i--){
                    //spaces
                    for(int sp =5; sp>i; sp--){
                        System.out.print(" ");
                    }
                    for(int j = i; j>=1; j--){
                        System.out.print((char)(96 + j));
                    }
                    System.out.println();
                }
            }

		}
	}
}