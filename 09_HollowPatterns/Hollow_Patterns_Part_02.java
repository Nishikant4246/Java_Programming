
public class Hollow_Patterns_Part_02 {
    public static void main(String[] args) {

        // Pattern 01
        {
            System.out.println("Star Space Star Space Pattern");

            int N = 5;

            for (int i = 1; i <= N; i++) {

                if (i % 2 == 1) {

                    for (int j = 1; j <= N; j++) {
                        if (j % 2 == 1) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }

                } else {

                    for (int j = 1; j <= N; j++) {
                        if (j % 2 == 0) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                }

                System.out.println();
            }
        }

        // Pattern 02
        {
            System.out.println("Hollow Right-Angled Triangle Pattern");

            int N = 8;

            for (int i = 1; i <= N; i++) {

                for (int j = 1; j <= N; j++) {

                    if (i == 1 || i == j || j == N) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }

                System.out.println();
            }
        }

        //Pattern 03
        {
        	  System.out.println("Jesus Pattern ");

        	  for(int i = 1; i<=5; i++){
        	  	  for(int j = 1; j<=5; j++){
        	  	  	  if(i == 3 || j == 3){
        	  	  	  	  System.out.print("*");
        	  	  	  }else{
        	  	  	  	 System.out.print(" ");
        	  	  	  }
        	  	  }
        	  	  System.out.println();
        	  }

        }

        // Pattern 04

        {
        	 for(int i =1; i<=5; i++){
        	  for(int j =1; j<=5; j++){
        	  	  if(i == 1 || j == 1 ||  ((i+j) == 5 + 1)) {
        	  	  	  System.out.print("*");
        	  	  }else{
        	  	  	  System.out.print(" ");
        	  	  }
        	  }
        	  System.out.println();
           }
        }


        {
        	  System.out.println("Pattern ");

        	  for(int i = 1; i<=5; i++){
        	  	  //spaces
        	  	  // for(int sp=1; sp<(5-i+1); sp++){
        	  	  // 	  System.out.print("_");
        	  	  // }
        	  	  for(int j =1; j<=5; j++){
        	  	  	  if( i == 5 || j == 5 || (i + j == 5+1)){
        	  	  	  	  System.out.print("*");
        	  	  	  }else{
        	  	  	  	 System.out.print(" ");
        	  	  	  }
        	  	  }
        	  	  System.out.println();
        	  }
        }
        {
        	  System.out.println("Reverse N Type Pattern ");
              int N = 5;

        	  for(int i = 1; i<=N; i++){
        	  	  for(int j =1; j<=N; j++){
        	  	  	    if(j == 1 || (j == N) || (i+j == N+1)){
        	  	  	    	System.out.print("*");
        	  	  	    }else{
        	  	  	    	System.out.print(" ");
        	  	  	    }
        	  	  }
        	  	  System.out.println();
        	  }
        }

        {
        	System.out.println("Z Symbol Pattern");

        	int N = 5;
        	for(int i = 1; i<=N; i++){
        		  for(int j =1; j<=N; j++){
        		  	   if(i==5 || i == 1 || i+j == N + 1){
        		  	   	    System.out.print("*");
        		  	   }else{
        		  	   	 System.out.print(" ");
        		  	   }
        		  }
        		  System.out.println();
        	}

        }
        {
        	System.out.println(" Diagoanl Line Pattern");

        	int N = 5;
        	for(int i = 1; i<=N; i++){
        		  for(int j =1; j<=N; j++){
        		  	   if(i == j){
        		  	   	    System.out.print("*");
        		  	   }else{
        		  	   	 System.out.print(" ");
        		  	   }
        		  }
        		  System.out.println();
        	}

        }

        {
        	System.out.println(" Both Diagonal Pattern");

        	int N = 5;
        	for(int i = 1; i<=N; i++){
        		  for(int j =1; j<=N; j++){
        		  	   if(i == j || i+j == N + 1){
        		  	   	    System.out.print("*");
        		  	   }else{
        		  	   	 System.out.print(" ");
        		  	   }
        		  }
        		  System.out.println();
        	}

        }

        {
        	System.out.println("V Symbol Pattern");

        	int N = 5;
        	for(int i = 1; i<=N; i++){
        		  for(int j =1; j<2*N; j++){
        		  	   if(i==j || (i + j == 2*N ) ){
        		  	   	    System.out.print("*");
        		  	   }else{
        		  	   	 System.out.print(" ");
        		  	   }
        		  }
        		  System.out.println();
        	}

        }


        {

        	int N = 6; 
         if (N % 2 == 0) {
              N++; 
}

int mid = (N + 1) / 2;

for (int i = 1; i <= N; i++) {
    for (int j = 1; j <= N; j++) {
        if (i == 1 || i == mid || i == N || j == 1 || j == mid || j == N) {
            System.out.print("*");
        } else {
            System.out.print(" ");
        }
    }
    System.out.println();
}

        }


        {
        	 System.out.println("swastika");

        	 int N = 7; 
        	 for(int i = 1; i<=N; i++){
        	 	 for(int j = 1; j<=N; j++){
        	 	 	  if((i == 1 && (j>=4)) || (i ==4) || (i == 7 && j<=4) || (j == 4) || (j == 1 && ( i <= 4) || (j == 7  && (i>= 4)))){
        	 	 	  	  System.out.print("*");
        	 	 	  }else{
        	 	 	  	 System.out.print(" ");
        	 	 	  }
        	 	 }
        	 	 System.out.println();
        	 }


           }



           // {
           // 	   System.out.print("Hollow Diamond Pattern ");

           // 	   //1st half
           // 	   for(int i = 1; i<=N; i++){
           // 	   	  for(int j = 1; j<=N; j++){
           // 	   	  	if( i==j == )

           // 	   	  }
           // 	   }
           // }
        }


       
    }

        






