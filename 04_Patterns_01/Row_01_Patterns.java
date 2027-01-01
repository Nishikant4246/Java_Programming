
class Row_01_Patterns {
    public static void main(String[] args) {

        System.out.println("Pattern 1");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Pattern 2");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Pattern 3");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(6 - i);
            }
            System.out.println();
        }


        System.out.println();
        System.out.println("Pattern 4");

        for(int i=1; i<= 5; i++){
        	for(int j=1; j<=i; j++){
        		System.out.print(j);
        	}
        	System.out.println();
        }


        System.out.println();
        System.out.println("Pattern 5");

        for(int i=1; i<= 5; i++){
        	for(int j=i; j>=1; j--){
        		System.out.print(j);
        	}
        	System.out.println();
        }


        System.out.println();
        System.out.println("Pattern 7");

        for(int i=5; i>=1; i--){
        	for(int j=i; j<=5; j++){
        		System.out.print(j);
        	}
        	System.out.println();
        }


        // ABCDE Patterns

        System.out.println("Pattern 8");

        for(int i= 1; i<=5; i++){
        	for (int j=1; j<=i; j++) {
        		System.out.print((char)(64 + i));
        	}
        	System.out.println();
        }   


        {
        System.out.println();
        System.out.println("Pattern 9");

        for(int i=5; i>=1; i--){
        	for(int j=1; j<=6-i; j++){
        		System.out.print((char) (96 + i));
        	}
        	System.out.println();
        }   
        for(int i=1; i<=5; i++){
        	for(int j=1; j<=i; j++){
        		System.out.print((char) (96 + (6-i)));
        	}
        	System.out.println();
        }   

        }

        {
            System.out.println();
            System.out.println("Pattern 10");

            for(int i = 1; i<=5; i++){
                for(int j = i; j>=1; j--){
                    System.out.print((char)(96 + j));
                }
                System.out.println();
            }

        }  
  

    }
}
