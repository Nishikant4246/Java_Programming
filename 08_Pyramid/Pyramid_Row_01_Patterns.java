import java.util.*;
class Pyramid_Row_01_Patterns{
	public static void main(String[] args) {

		// {
		// 	System.out.println("Pyramid Pattern 1");

		// 	Scanner sc = new Scanner(System.in);
		// 	System.out.println("Enter Val Buddy:");

		// 	int N = sc.nextInt();
		// 	for(int i = 1; i<=N; i++){
		// 		//spaces
		// 		for (int sp=1; sp<=(N-i); sp++){
		// 			System.out.print("_");
		// 		}
		// 		//Left val
		// 		for(int j = 1; j<=i; j++){
		// 			System.out.print("*");
		// 		}
		// 		// Right Val
		// 		for(int k = 1; k<i; k++){
		// 			System.out.print("*");
		// 		}
		// 		System.out.println();
		// 	}

		// 	sc.close();

		// }


		{

			System.out.println("Pyramid Pattern 02");

			Scanner sc = new Scanner(System.in);

			System.out.println("Enter Val Buddy:");

			int N = sc.nextInt();
			for(int i =1; i<=N; i++){
				 //spcaes
				  for(int sp = i; sp<N; sp++){
				  	  System.out.print(" ");
				  }
				  // Left Val
				  for(int j =1; j<=i; j++){
				  	 System.out.print(i);
				  }
				  //Right Val
				  for(int k =1; k<i; k++){
				  	  System.out.print(i);
				  }

				  System.out.println();
			}



		// 	sc.close();
		// }

		// {
		// 	  System.out.println("Pyramid Pattern 03");

		//       Scanner sc = new Scanner(System.in);

		//       System.out.println("Enter Val Buddy:");

		//       int N = sc.nextInt();
		//       for(int i =5; i>=1; i--){
		//       	 	//spaces
		//       	     for(int sp =1; sp<i; sp++){
		//       	     	 System.out.print(" ");
		//       	     }
		//       	     //left Val
		//       	     for(int j =1; j<=(N-i+1); j++){
		//       	     	 System.out.print(i);
		//       	     }
		//       	     // Right Val
		//       	     for(int k=1; k<(N-i+1); k++){
		//       	     	 System.out.print(i);
		//       	     }

		//       	     System.out.println();
		//       }


		// }

		// {
		// 	  System.out.println("Pyramid Pattern 04");

		//       Scanner sc = new Scanner(System.in);

		//       System.out.println("Enter Val Buddy:");


		//       int N = sc.nextInt();
		//       for(int i =1; i<=N; i++){
		//       	   //spcaes
		//       	   for(int sp =i; sp<N; sp++){
		//       	   	    System.out.print(" ");
		//       	   }
		//       	   // Right Val
		//       	   for(int j = 1; j<=i; j++){
		//       	   	   System.out.print(j);
		//       	   }
  //                  //Left Val
  //                  for(int k =i; k>1; k--){
  //                  	   System.out.print(k-1);
  //                  }

  //                  System.out.println();
		      	   
		//       }
		// }


		{

			  System.out.println("Pyramid Pattern 05");

		      Scanner sc = new Scanner(System.in);

		      System.out.println("Enter Val Buddy:");


		      int N = sc.nextInt();

		      for(int i =1; i<=N; i++){
		      	  //spcaes
		      	  for(int sp = i; sp<N; sp++){
		      	  	  System.out.print("   ");
		      	  }
		      	  //Left Val
		      	  for(int j =i; j>=1; j--){
		      	  	 System.out.printf("%3d", j);
		      	  }
		      	  //Right Val
		      	  for(int k =1; k<i; k++){
		      	  	   //we needs starting from 2 so we did k + 1
		      	  	  System.out.printf("%3d", (k+1));
		      	  }
		      	  System.out.println();
		      }
		}


		{
			   System.out.println("Pyramid Pattern 06");

		      Scanner sc = new Scanner(System.in);

		      System.out.println("Enter Val Buddy:");


		      int N = sc.nextInt();
		      for(int i =5; i>=1; i--){
		      	 //spcaes
		      	 for(int sp =1; sp<i; sp++){
		      	 	 System.out.print(" ");
		      	 }
		      	 //Left Val
		      	 for(int j=5; j>=i; j--){
		      	 	 System.out.print(j);
		      	 }
		      	 //Right Val
		      	 for(int k=i; k<5; k++){
		      	 	 System.out.print(k+1);
		      	 }
		      	 System.out.println();
		      }
		}



		// {

		// 	   System.out.println("Pyramid Pattern 07");

		//       Scanner sc = new Scanner(System.in);

		//       System.out.println("Enter Val Buddy:");


		//       int N = sc.nextInt();

		//       for(int i = 5; i>=1; i--){
		//       	  //spcaes
		//       	  for(int sp=1; sp<i; sp++){
		//       	  	  System.out.print(" ");
		//       	  }
		//       	  //Left Val
		//       	  for(int j=i; j<=5; j++){
		//       	  	  System.out.print(j);
		//       	  }
		//       	  //Right Val
		//       	  for(int k=5; k>i; k--){
		//       	  	  System.out.print(k-1);
		//       	  }
		//       	  System.out.println();
		//       }
		// }


		// {

		// 	   System.out.println("Pyramid Pattern 08");

		//       Scanner sc = new Scanner(System.in);

		//       System.out.println("Enter Val Buddy:");


		//       int N = sc.nextInt();
		//       for(int i =1; i<=N; i++){
		//       	 //spcaes
		//       	   for(int sp=i; sp<N; sp++){
		//       	   	  System.out.print(" ");
		//       	   }
		//       	  //Left val 
		//       	   for(int j=1; j<=i; j++){
		//       	   	  if(i % 2 == 1){
		//       	   	  	 System.out.print((char)(64 + i));
		//       	   	  }else{
		//       	   	  	 System.out.print((char)(96 + i));
		//       	   	  }
		//       	   }

		//       	   //R Val
		//       	   for(int k=1; k<i; k++){
		//       	   	   if(i % 2 == 1){
		//       	   	   	 System.out.print((char)(64 + i));
		//       	   	   }else{
		//       	   	   	 System.out.print((char)(96 + i));
		//       	   	   }
		//       	   }

		//       	   System.out.println();
		//       }
		// }

        // {


        // 	   System.out.println("Pyramid Pattern 09");

		      // Scanner sc = new Scanner(System.in);

		      // System.out.println("Enter Val Buddy:");


		      // int N = sc.nextInt();

		      // for(int i = N; i>=1; i--){
		      // 	    //spcaes
		      // 	     for(int sp = 1; sp<i; sp++){
		      // 	     	 System.out.print(" ");
		      // 	     }
		      // 	    //left Vals
		      // 	    for(int j =1; j<=(N-i+1); j++){
		      // 	    	 if(i % 2 == 1){
		      // 	    	 	 System.out.print((char)(64 + i));
		      // 	    	 }else{
		      // 	    	 	 System.out.print((char)(96 + i));
		      // 	    	 }
		      // 	    } 

		      // 	    //Right Vals'
		      // 	    for(int k=1; k<(N-i+1); k++){
		      // 	    	  if(i % 2 == 1){
		      // 	    	  	 System.out.print((char)(64 + i));
		      // 	    	  }else{
		      // 	    	  	 System.out.print((char)(96 + i));
		      // 	    	  }
		      // 	    }
		      // 	    System.out.println();
		      // }
        // }


        // {
        // 	  System.out.println("Pyramid Pattern 10");

		      // Scanner sc = new Scanner(System.in);

		      // System.out.println("Enter Val Buddy:");


		      // int N = sc.nextInt();
		      // for(int i =1; i<=N; i++){
		      // 	   //spaces
		      // 	   for(int sp = i; sp<N; sp++){
		      // 	   	  System.out.print(" ");
		      // 	   }
		      // 	   //Left Val
		      // 	   for(int j = 1; j<=i; j++){
		      // 	   	   if(j % 2 == 1){
		      // 	   	   	   System.out.print((char)(64  + j));
		      // 	   	   }else{
		      // 	   	   	   System.out.print((char)(96 + j));
		      // 	   	   }
		      // 	   }
		      // 	   //Right Val's
		      // 	   for(int k = i; k>1; k--){
		      // 	   	    if((k + 1) % 2 == 1){
		      // 	   	    	 System.out.print((char)(64 + k - 1) );
		      // 	   	    }else{
		      // 	   	    	 System.out.print((char)(96 + k - 1)  );
		      // 	   	    }
		      // 	   }
		      // 	   System.out.println();
		      // }
        // }
 
         

        {
        	  System.out.println("Pyramid Pattern 10");

		      Scanner sc = new Scanner(System.in);

		      System.out.println("Enter Val Buddy:");


		      int N = sc.nextInt();

		      for(int i =1; i<=N; i++){
		      	  //sp
		      	  for(int sp = i; sp<N; sp++){
		      	  	    System.out.print(" ");
		      	  }
		      	  //Left Vals
		      	  for(int j =i; j>=1; j--){
		      	  	  if(j%2==1){
		      	  	  	 System.out.print((char)(64 + j));
		      	  	  }else{
		      	  	  	 System.out.print((char)(96 + j));
		      	  	  }
		      	  }
		      	  //Right 
		      	  for(int k =1; k<i; k++){
		      	  	   if((k+1)% 2 ==1){
		      	  	   	  System.out.print((char)(64 + (k+1)));
		      	  	   }else{
		      	  	   	 System.out.print((char)(96 + (k+1)));
		      	  	   }
		      	  }
		      	  System.out.println();
		      }
        }


	}
}