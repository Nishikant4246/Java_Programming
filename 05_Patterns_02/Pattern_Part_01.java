class Pattern_Part_01{
	public static void main(String[] args) {
		{

		   System.out.println();
		   System.out.println("Ex 01");
        
           int N = 5; 
           int cnt = 1;
           for(int i = 1; i<= N; i++){
        	   for(int j=1; j<=i; j++){
        		   System.out.print(cnt + "\t");
        		   cnt++;
        	    }
        	 System.out.println();
            }

	    }

	    {
			
		   System.out.println();
		   System.out.println("Ex 02");
           
           int N = 5;
           int cnt = 15;
           for(int i=1; i<=N; i++){

           	   for(int j=1; j<=i; j++){
                    System.out.print(cnt + "\t");
                    cnt--;
           	   }
           	   System.out.println();
           }


	    }


	    {
	    	System.out.println();
	    	System.out.println(" Ex 03");

	    	int cnt= 1;

	    	for(int i =1; i<=5; i++){

	    		int c = cnt;

	    		for(int j=i; j>=1; j--){
	    			System.out.print(c + "\t");
	    			c--;
	    		}
	    		System.out.println();
	    		cnt = cnt + i +1;

	    	}
	    }

		    {
		    	System.out.println();
		    	System.out.println("Ex 04");

		    	int cnt = 15;

		    	for(int i = 1; i<=5; i++){
		    		int c = cnt;

		    		for(int j = i; j>=1; j--){
		    			System.out.print(c + "\t");
		    			c++;
		    		}

		    		System.out.println();
		    		cnt = cnt -i -1;
		    	}

		    }

		    {
		    	System.out.println();
		    	System.out.println("Ex 05");
                
                /* 1
                   2  6
                   3  7  10
                   4  8  11  13
                   5  9  12  14  15
                */
                   int N = 5;
                   int cnt = 1;

                   for(int i = N; i>=1; i--){

                   	   int c = cnt;

                   	   for(int j = N; j>=i; j--){
                   	   	  System.out.print(c + "\t");
                   	   	  c = c + j -1;
                   	   }
                   	   System.out.println();
                   	   cnt++;
                   }


		    }


		    {
		    	System.out.println();
		    	System.out.println("Ex 6");

		        int cnt = 15;
		        int N = 5;

		        for(int i = N; i>=1; i--){
		        	int c = cnt;

		        	for(int j =5 ; j>=i; j--){
		        		System.out.print(c + "\t");
		        		c = c - j + 1;

		        	}
		        	System.out.println();
		        	cnt--;
		        }  	
		    }

		    {
		    	System.out.println();
		    	System.out.println("Ex 07");

		    	int cnt = 11;
		    	// int N = 5;

		    	for(int i = 5; i>=1; i--){

		    		int c = cnt;
                    
                    for(int j = 5; j>=i; j-- ){
                    	System.out.print(c + "\t");
                    	c = c - j;
                    } 
                    System.out.println();
                    cnt++;
		    	}
		    }

		    {
		    	System.out.println();
		    	System.out.println("Ex 08");

		    	int N = 5;
		    	int cnt = 1;
		        for(int i = N; i>=1; i--){

		        	int c = cnt;
		        	for(int j = i; j<=N; j++){
		        		System.out.print(c + "\t");
		        		c = c - j;

		        	}
		        	System.out.println();
		        	cnt = cnt + i;
		        }
		    }
		    {
		    	System.out.println();
		    	System.out.println("Example 9");

		    	int cnt = 5;
		    	for(int i = 5; i>=1; i--){

		    		int c = cnt;
		    		for(int j = i; j<=5; j++){
		    			System.out.print(c + "\t");
		    			c = c - (j + 1);

		    		}
		    		System.out.println();
		    		cnt = cnt + (i - 1);

		    	}
		    }

		    {
		    	System.out.println();
		    	System.out.println("Example 10");

		    	int cnt = 11;

		    	for(int i = 5; i>=1; i--){

		    		 int c = cnt; 
		    		 for(int j = i; j<=5; j++){
		    		 	System.out.print(c + "\t");
		    		 	c = c + j + 1;
		    		 }
		    		 System.out.println();
		    		 cnt = cnt - (i -1);

		    	}
		    }

		    {
		    	System.out.println();
		    	System.out.println("Example 11");

		    	
		    	int N = 5;
		    	int cnt = (N * (N + 1 )) / 2;

		    	for(int i = 5; i>= 1; i--){

		    		int c = cnt;
		    		for(int j = i; j<=5; j++){
		    			System.out.print(c + "\t");
		    			c = (c + j)   ;

		    		}
		    		System.out.println();
		    		cnt = cnt - i;	
		    	}
		    }
		    {
		    	System.out.println();
		    	System.out.println("Example 12");

		    	int cnt = 5;
		    	for(int i = 5; i>=1; i--){
		    		int c = cnt;

		    		for(int j = 5; j>=i; j--){
		    			System.out.print(c + "\t");
		    			c = c + j;
		    		}
		    		System.out.println();
		    		cnt--;
		    	}
		    }



		    }


}
