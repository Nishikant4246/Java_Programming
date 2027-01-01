class Patterns_Part_03{
	public static void main(String[] args) {
		 { 
            System.out.println("----------------------------------------------------------");
            System.out.println("        Patterns Part 3 Row 01 Patterns Solutions:        ");
            System.out.println("----------------------------------------------------------");

        }
		{
			System.out.println();
			System.out.println("Pattern 1");

			int cnt = 1;
			for(int i = 1; i<=5; i++){
				//spaces
				for(int sp = 5; sp>i; sp--){
					System.out.print("\t");
				}
				//Values
				for(int j = 1; j<=i; j++){
					System.out.print((char) (64 + cnt) + "\t");
					cnt++;
				}
				System.out.println();
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 2");

			int cnt = 15; 
			for(int i = 1; i<=5; i++){
				//spcaes
				for(int sp = 5; sp>i; sp--){
					System.out.print("\t");
				}
				//Values
				for(int j = 1; j<=i; j++){
					System.out.print((char)(64+cnt) + "\t");
					cnt--;
				}
				System.out.println();

			}
		}
		{
			System.out.println();
			System.out.println("Pattern 3");
			int cnt = 1;

			for(int i =1; i<=5; i++){
				//spaces
				for(int sp=5; sp>i; sp--){
					System.out.print("\t");
				}
				//Val
				int c = cnt;
				for(int j = 1; j<=i; j++){
					System.out.print((char)(64+c) + "\t");
					c--;
				}
				System.out.println();
				cnt = cnt + i + 1;

			}

		}
		{
			System.out.println();
			System.out.println("pattern 4");

			int cnt = 15;
			for(int i = 1; i<=5; i++){
				//spaces
				for(int sp = 5; sp>i; sp--){
					System.out.print("\t");
				}
				//Val
				int c = cnt;
				for(int j = 1; j<=i; j++){
					System.out.print((char) (64 + c) + "\t");
					c++;
				}
				System.out.println();
				cnt = cnt - i - 1;
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 5");

			int cnt = 1;
			for(int i = 5; i>=1; i--){
				//spcaes
				for(int sp = 1; sp<i; sp++){
					System.out.print("\t");
				}
				//Values
				int c = cnt;
				for(int j = 5; j>=i; j--){
					System.out.print((char) (64 + c) + "\t");
					c = (c + j) - 1;
				}
				System.out.println();
				cnt++;
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 6");

			int cnt = 5;
			for(int i = 5; i>=1; i--){
				//spaces
				for(int sp = 1; sp<i; sp++){
					System.out.print("\t");
				}
				//Values
				int c = cnt;
                for(int j = 5; j>=i; j--){
                	System.out.print((char) (64 + c) + "\t");
                	c = c + j;
                }
                System.out.println();
                cnt--;
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 7");

			int cnt = 11;
			for(int i = 5; i>=1; i--){
				//spaces
				for(int sp = 1; sp<i; sp++){
					System.out.print("\t");
				}
				//Values
				int c = cnt;
				for(int j = 5; j>=i; j--){
					System.out.print((char)(64 + c) + "\t");
					c = c - j;
				}
				System.out.println();
				cnt++;
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 8");
			int cnt = 15;
			for(int i = 5; i>=1; i--){
				//spaces
				for(int sp = 1; sp<i; sp++){
					System.out.print(" ");
				}
				//Values
				int c = cnt;
				for(int j = 5; j>=i; j--){
					System.out.print((char)(64 + c));
					c = (c - j) + 1	;
				}
				System.out.println();
				cnt--;
			}
		}


        {
          System.out.println();
          System.out.println("Pattern 9");

          int cnt = 11;
          for(int i = 5; i>=1; i--){
          	//spcaes
          	for(int sp = 1; sp<i; sp++){
          		System.out.print(" ");
          	}
          	//Values
          	 int c = cnt;
          	 for(int j = i; j<=5; j++){
          	 	System.out.print((char) (64 + c));
          	 	c = c + j + 1;
          	 }
          	 System.out.println();
          	 cnt = cnt - i + 1;;
          }
        }
        {
        	System.out.println();
        	System.out.println("Pattern 10");

        	int cnt = 15;
        	for(int i = 5; i>=1; i--){
        		//spcaes
        		for(int sp = 1; sp<i; sp++){
        			System.out.print(" ");
        		}
        		//Values
        		int c = cnt;
        		for(int j = i; j<=5; j++){
        			System.out.print((char)(64 + c));
        			c = c + j;
        		}
        		System.out.println();
        		cnt = cnt - i;
        	}
        }

        {
        	System.out.println();
        	System.out.println("Pattern 11");

        	int cnt = 5;
            for(int i = 5; i>=1; i--){
            	//spcaes
            	for(int sp = 1; sp<i; sp++){
            		System.out.print(" ");
            	}
            	//Values
            	int c = cnt;
            	for(int j = i; j<=5; j++){
            		System.out.print((char)(64 + c));
            		c = c - j - 1;
            	}
            	System.out.println();
            	cnt = cnt + i - 1;
            }
        }
        {
        	System.out.println();
        	System.out.println("Pattern 12");

        	int cnt = 1;
        	for(int i = 5; i>=1; i--){
        		//spaces
        		for(int sp = 1; sp<i; sp++){
        			System.out.print(" ");
        		}
        		//values
        		int c = cnt;
        		for(int j = i; j<=5; j++){
        			System.out.print((char)(64 + c));
        			c = c - j;
        		}
        		System.out.println();
        		cnt = cnt + i;
        	}
        }


        { 
        	System.out.println();
            System.out.println("----------------------------------------------------------");
            System.out.println("        Patterns Part 3 Row 02 Patterns Solutions:        ");
            System.out.println("----------------------------------------------------------");

        }

        {
        	System.out.println();
        	System.out.println("Pattern 1");
        	int cnt = 1;
        	for(int i = 1; i<=5; i++){
        		//spcaes
        		for(int sp = i; sp>1; sp--){
        			System.out.print(" ");
        		}
        		//values
        		// int c = cnt;
        	    for(int j = i; j<=5; j++){ 
        	    	System.out.print((char) (64 + cnt));
        	    	cnt++;
        	    }
        	    System.out.println();
        	}
        }
        {
        	System.out.println();
        	System.out.println("Pattern 2");
            int cnt = 15;
            for(int i = 5; i>=1; i--){
            	//spcaes
            	for(int sp = i; sp<5; sp++){
            		System.out.print(" ");
            	}
            	for(int j = i; j>=1; j--){
            		System.out.print((char)(64 + cnt));
            		cnt--;
            	}
            	System.out.println();
            }
        }

        {
        	System.out.println();
        	System.out.println("Pattern 3");

        	int cnt = 5;

        	for(int i=5; i>=1; i--){
        		//spcaes
        		for(int sp=i; sp<5; sp++){
                    System.out.print(" ");
        		}
        		//values
        		int c = cnt;
        		for(int j=i; j>=1; j--){
                    System.out.print((char) (64 + c));
                    c--;
        		}
        		System.out.println();
        		cnt = cnt + i - 1; 
        	}
        }

        {
        	System.out.println();
        	System.out.println("Pattern 4");

        	int cnt = 11;
        	for(int i = 5; i>=1; i--){
        		//spaces
        		for(int sp = i; sp<5; sp++){
        			System.out.print(" ");
        		}
        		//values
        		int c = cnt;
        		for(int j = i; j>=1; j--){
        			System.out.print((char)(64 + c));
        			c++;
        		}
        		System.out.println();
        		cnt = cnt - i + 1;

        	}
        }
        {
        	System.out.println();
        	System.out.println("Pattern 5");

        	int cnt = 1;
        	for(int i = 1; i<=5; i++){
        		//spcaes
        		for(int sp = 1; sp<i; sp++){
        			System.out.print(" ");
        		}
        		//values
        		int c = cnt;
        		for(int j = 5; j>=i; j--){
        			System.out.print((char) (64 + c));
        			c = c + j;
        		}
        		System.out.println();
        		cnt++;
        	}
        }

        {
        	System.out.println();
        	System.out.println("Pattern 6");
        	int cnt = 5;
        	for(int i = 1; i<=5; i++){
        		//spcaes
        		for(int sp = 1; sp<i; sp++){
        			System.out.print(" ");
        		}
        		//values
        		int c = cnt;
        		for(int j = 5; j>=i; j--){
        			System.out.print((char) (64 + c));
        			c = c + j - 1;
        		}
        		System.out.println();
        		cnt--;
        	}
        }
        {
        	System.out.println();
        	System.out.println("Pattern 7");
        	int cnt = 15;
        	for(int i = 1; i<=5; i++){
        		//spcaes
        		for(int sp=1; sp<i; sp++){
        			System.out.print(" ");
        		}
        		//Values
        		int c = cnt;
        		for(int j = 5; j>=i; j--){
        			System.out.print((char)(64 + c));
        			c = c - j;
        		}
        		System.out.println();
        		cnt--;
        	}
        }
        {
            System.out.println();
            System.out.println("Pattern 8");

            int cnt = 11;
            for(int i = 1; i<=5; i++){
                //spcaes
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" ");
                }
                //Values
                int c = cnt;
                for(int j = 5; j>=i; j--){
                    System.out.print((char) (64 + c));
                    c = c - j + 1;
                }
                System.out.println();
                cnt++;
            }
        }
        {
            System.out.println();
            System.out.println("Pattern 9");

            int cnt = 1;
            for(int i=1; i<=5; i++){
                //spcaes
                for(int sp=1; sp<i; sp++){
                    System.out.print(" ");
                }
                //Values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print((char)(64 + c));
                    c = c + j + 1;
                }
                System.out.println();
                cnt = cnt + i;
            }
        }
        {
            System.out.println();
            System.out.println("Pattern 10");

            int cnt = 1;
            for(int i = 1; i<=5; i++){
                //spcaes
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" ");
                }
                //values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print((char)(64 + c));
                    c = c + j;
                }
                System.out.println();
                cnt = cnt + i + 1;
            }
        }
        {
            System.out.println();
            System.out.println("Pattern 11");

            int cnt = 15;
            for(int i = 1; i<=5; i++){
                //spcaes
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" ");
                }
                //Values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print((char)(64 + c));
                     c = c - j - 1;
                }
                System.out.println();
                cnt = cnt - i;
            }
            
        }

	}
}