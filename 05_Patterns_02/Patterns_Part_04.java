public class Patterns_Part_04{
	public static void main(String[] args) {
		{ 
            System.out.println("-----------------------------------------------------");
            System.out.println("        Patterns Part 4 Solutions:        ");
            System.out.println("-----------------------------------------------------");

        }
        {
        	System.out.println();
        	System.out.println("Pattern 1");
            
            int cnt1 = 15;
            int cnt2 = 1;
            for(int i = 1; i<=5; i++){
            	//spaces
            	for(int sp = 1; sp<i; sp++){
            		System.out.print("\t");
            	}
            	
            	//values
            	int c1 = cnt1;
            	int c2 = cnt2;
            	for(int j1=i, j2=5; j1<=5 && j2>=i; j1++, j2--){
            		System.out.print((char)(96 + c1) );
            		System.out.print((char)(64 + c2) + "\t");
            		c1 = c1 - j1 - 1;
            		c2 = c2 + j2;
            	}
            	System.out.println();
            	cnt1 = cnt1 - i;
            	cnt2++;
            }


        }

        {
           System.out.println();
           System.out.println("Pattern 2");

           int cnt1 = 1;
           int cnt2 = 15;

           for(int i = 1; i<=5; i++){
           	   //spcaes
           	   for(int sp = 1; sp<i; sp++){
           	   	   System.out.print("\t");
           	   }
           	   //values
           	   int c1 = cnt1;
           	   int c2 = cnt2;
           	   for(int j1= 5, j2=i; j1>=i && j2<=5; j1--, j2++){
           	   	   System.out.print((char)(64 + c1));
           	   	   System.out.print((char)(64 + c2) + "\t");
           	   	   c1 = c1 + j1;
           	   	   c2 = c2 - j2 - 1;
           	   }
           	   System.out.println();
           	   cnt1++;
           	   cnt2 = cnt2 - i;
           }	
        }

        {
        	System.out.println();
        	System.out.println("Pattern 4");

        	int cnt1 = 5;
        	int cnt2 = 15;

        	for(int i = 5; i>=1; i--){
        		//spcaes
        		for(int sp = 1; sp<i; sp++){
        			System.out.print("\t");
        		}
                //Values
                int c1 = cnt1;
                int c2 = cnt2;
                for(int j1=i, j2=i; j1<=5 && j2<=5; j1++, j2++){
                	System.out.print((char)(64 + c1));
                	System.out.print((char)(64 + c2) + "\t");
                	c1 = c1 - j1 - 1;
                	c2 = c2 + j2;
                }
                System.out.println();
                cnt1 = cnt1 + i - 1;
                cnt2 = cnt2 - i;
        	}
        	
        }

        {
        	System.out.println();
        	System.out.println("Pattern 5");

        	int cnt1 = 5;
        	int cnt2 = 1;

        	for(int i1 = 5, i2 = 1; i1>=1 && i2<=5; i1--, i2++){
        		//spcaes NA

        		int c1 = cnt1;
        		int c2 = cnt2;
        		for(int j1= 1, j2=i2; j1<= i1 && j2<=5; j1++, j2++){
                    System.out.print((char)(64 + c1));
                    System.out.print((char)(96 + c2) + "\t");
                    c1--;
                    c2 = c2 + j2;
        		}
        		System.out.println();
        		cnt1 = cnt1 + i1 - 1;
        		cnt2 = cnt2 + i2 + 1;

        	}
        }
	}
}