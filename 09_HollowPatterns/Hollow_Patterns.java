class Hollow_Patterns{
	 public static void main(String[] args) {
	 		{

	 			System.out.println("▼ Square Star Patterns ▼");
	 			int N = 5;
	 			for(int i = 1; i<=N; i++){
	 				 for(int j = 1; j<=N; j++){
	 				 	 System.out.print("*");
	 				 }
	 				 System.out.println();
	 			}

	 		}

	 		// { 
	 		// 	System.out.println();
	 			System.out.println("▼ Square Star Patterns ▼");
	 		// 	System.out.println();

	 		// 	int N = 9;

	 		// 	for(int i = 1; i<=N; i++){
	 		// 		 if( i == 1  || i == N){
	 		// 		 	   //stars 
	 		// 		 	   for(int j = 1; j<=N; j++){
	 		// 		 	   	   System.out.print("*");
	 		// 		 	   }
	 		// 		 }else{
	 		// 		 	 //stars 
	 		// 		 	 System.out.print("*");

	 		// 		 	 //spaces
	 		// 		 	 for(int sp=1; sp<=(N-2); sp++){
	 		// 		 	 	 System.out.print(" ");
	 		// 		 	 }
	 		// 		 	 System.out.print("*");
	 		// 		 }
	 		// 		 System.out.println();

	 		// 	 }

      //             // Optimized code Buddy 
	 			 // for(int i = 1; i<=N; i++){
	 			 // 	 //stars and spaces
	 			 // 	 for(int j = 1; j<=N; j++){
	 			 // 	 	  if(i == 1 || i == N || j == 1 || j == N){
	 			 // 	 	  	   System.out.print("*");
	 			 // 	 	  }else{
	 			 // 	 	  	 System.out.print(" ");
	 			 // 	 	  }
	 			 // 	 }
	 			 // 	 System.out.println();
	 			 // }


	 		}

	 		{
	 			System.out.println();
	 			System.out.println("Hollow Square Star Pattern with Diagonal");

	 			int N = 5;
	 			 for(int i = 1; i<=N; i++){
	 			 	 //stars and spaces also i+j == 6 aasel tr pn star print kra
	 			 	 for(int j = 1; j<=N; j++){
	 			 	 	  if(i == 1 || i == N || j == 1 || j == N || i==j || (i+j == N + 1)){
	 			 	 	  	   System.out.print("*");
	 			 	 	  }else{
	 			 	 	  	 System.out.print(" ");
	 			 	 	  }
	 			 	 }
	 			 	 System.out.println();
	 			 }
	 		}//end

	 		{ 
	 			System.out.println();
	 			System.out.println("▼ Rhombud Star Patterns ▼");

	 			int N = 5;
	 			for(int i = 1; i<=N; i++){
	 				 //spcaes
	 				 for(int sp =1; sp<=N-i; sp++){
	 				 	  System.out.print("_");
	 				 }
	 				 //stars
	 				 for(int j = 1; j<=N; j++){
	 				 	 System.out.print("*");
	 				 }
	 				 System.out.println();
	 			}

	 		}//end

	 		{ 
	 			System.out.println();
	 			System.out.println("▼ Hollow Rhombud Star Patterns ▼");

	 			int N = 5;
	 			for(int i = 1; i<=N; i++){
	 				 //spcaes
	 				 for(int sp =1; sp<=N-i; sp++){
	 				 	  System.out.print(" ");
	 				 }
	 				 //stars
	 				 for(int j = 1; j<=N; j++){
	 				 	  if( i == 1 || j == 1 || i == N || j == N ){
	 				 	  	 System.out.print("*");
	 				 	  }else{
	 				 	  	  System.out.print(" ");
	 				 	  }
	 				 }
	 				 System.out.println();
	 			}

	 		}

	 		{
	 			 System.out.println();
	 			 System.out.println("▼ Mirrored Rhombus Star Patterns ▼");

	 			 int N = 5;
	 			 for(int i = 1; i<=N; i++){
	 			 	 //spaces
	 			 	 for(int sp = 1; sp<=i-1; sp++){
	 			 	 	  System.out.print(" ");
	 			 	 }
	 			 	 //stars
	 			 	 for(int j = 1; j<=N; j++){
	 			 	 	  System.out.print("*");
	 			 	 }
	 			 	 System.out.println();
	 			 }

	 		}//end

	 		{
	 			 System.out.println();
	 			 System.out.println("▼ Hollow Mirrored Rhombus Star Patterns ▼");

	 			 int N = 5;
	 			 for(int i = 1; i<=N; i++){
	 			 	 //spaces
	 			 	 for(int sp = 1; sp<=i-1; sp++){
	 			 	 	  System.out.print(" ");
	 			 	 }
	 			 	 //stars
	 			 	 for(int j = 1; j<=N; j++){
	 			 	 	  if( i == 1 || i == N || j == 1 || j == N){
	 			 	 	  	 System.out.print("*");
	 			 	 	  }else{
	 			 	 	  	 System.out.print(" ");
	 			 	 	  }
	 			 	 }
	 			 	 System.out.println();
	 			 }

	 		}//end

	 }
}