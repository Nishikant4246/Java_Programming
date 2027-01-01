class Row_02_Patterns {
	public static void main(String[] args) {
		System.out.println("Pattern 1");

		for (int i=5; i>=1; i--) {
			for(int j=1; j<=i; j++){
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println("Pattern 3");

		for (int i=5; i>=1; i--) {
			for(int j=1; j<=i; j++){
				System.out.print(i);
			}
			System.out.println();
		}

		System.out.println();
		/*
		12345
		1234
		123
		12
		1

		*/
		System.out.println("Pattern 4");

		for(int i=1; i<=5; i++){
			for(int j=1; j<=6-i; j++){
				System.out.print(j);
			}
			System.out.println();
		}

		System.out.println();
		System.out.println("Pattern 5");
		/* 
          12345
          2345
          345
          45
          5
		*/
          { 
		for (int i=1; i<=5; i++) {
			for (int j=i; j<=5; j++) {
				System.out.print(j);
			}
			System.out.println();
		}

	}
	   System.out.println();
       System.out.println("Pattern 6");
	    /* 
          54321
          4321
          321
          21
          1
	    */

        for (int i=5; i>=1; i--){
          	for (int j=i; j>=1; j--) {
          		System.out.print(j);
          	}
          	System.out.println();
          }  
        

        System.out.println();
       System.out.println("Pattern 7");
	    /* 
          54321
          5432
          543
          54
          5
	    */

        for (int i=1; i<=5; i++){
          	for (int j=5; j>=i; j--) {
          		System.out.print(j);
          	}
          	System.out.println();
          }


          {
          	
          }
	}
}