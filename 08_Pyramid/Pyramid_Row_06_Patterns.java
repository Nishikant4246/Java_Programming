 public class Pyramid_Row_06_Patterns{
 	 public static void main(String[] args) {
 	 	{
 	 		  System.out.println("▼ Pattern 01 ▼");
 	 		  System.out.println();

 	 		  // 1st  Half

 	 		  int N = 5;
 	 		  for(int i = 1; i<=N; i++){

 	 		  	if(i == 1){
 	 		  		for(int sgl=1; sgl<2*N; sgl++){
 	 		  			 System.out.print(i);
 	 		  		}

 	 		  	}else{
                      //Left Vals
 	 		  	   for(int j = 1; j<=(N-i+1); j++){
 	 		  	   	   System.out.print(i);
 	 		  	   }
 	 		  	   //spcaes
 	 		  	   for(int sp = 1; sp<=(2*i-3); sp++){
 	 		  	   	  System.out.print(" ");
 	 		  	   }
 	 		  	   //Right Vals
 	 		  	   for(int k =1; k<=(N-i+1); k++){
 	 		  	   	  System.out.print(i);
 	 		  	   }
 	 		  	   

 	 		  	}
 	 		  	System.out.println();
 	 		  	   
 	 		  }


 	 		  //2nd Half
 	 		  for(int i = N-1; i>=1; i--){
 	 		  	  if(i==1){
 	 		  	  	   for(int sgl=1; sgl<2*N; sgl++){
 	 		  	  	   	   System.out.print(i);
 	 		  	  	   }
 	 		  	  }else{
 	 		  	  	   //Left Vals
 	 		  	  	   for(int j = 1; j<=(N-i+1); j++){
 	 		  	  	   	   System.out.print(i);
 	 		  	  	   }
 	 		  	  	   //spaces
 	 		  	  	   for(int sp = 1; sp<=(2*i- 3); sp++){
 	 		  	  	   	  System.out.print(" ");
 	 		  	  	   }
 	 		  	  	   //Right Vals
 	 		  	  	   for(int k = 1; k<=(N-i+1); k++){
 	 		  	  	   	 System.out.print(i);
 	 		  	  	   }
 	 		  	  }
 	 		  	  System.out.println();
 	 		  }
 	 	}


 	 	{      
 	 		  System.out.println();
 	 		  System.out.println("▼ Pattern 02 ▼");
 	 		  System.out.println();

 	 		  // 1st  Half

 	 		  int N = 5;
 	 		  for(int i = 5; i>=1; i--){

 	 		  	if(i == 1){
 	 		  		for(int sgl=1; sgl<2*N; sgl++){
 	 		  			 System.out.print(i);
 	 		  		}

 	 		  	}else{
                      //Left Vals
 	 		  	   for(int j = 1; j<=(N-i+1); j++){
 	 		  	   	   System.out.print(i);
 	 		  	   }
 	 		  	   //spcaes
 	 		  	   for(int sp = 1; sp<=(2*i-3); sp++){
 	 		  	   	  System.out.print(" ");
 	 		  	   }
 	 		  	   //Right Vals
 	 		  	   for(int k =1; k<=(N-i+1); k++){
 	 		  	   	  System.out.print(i);
 	 		  	   }
 	 		  	   

 	 		  	}
 	 		  	System.out.println();
 	 		  	   
 	 		  }


 	 		  //2nd Half
 	 		  for(int i = 2; i<=N; i++){
 	 		  	  
 	 		  	  	   //Left Vals
 	 		  	  	   for(int j = 1; j<=(N-i+1); j++){
 	 		  	  	   	   System.out.print(i);
 	 		  	  	   }
 	 		  	  	   //spaces
 	 		  	  	   for(int sp = 1; sp<=(2*i- 3); sp++){
 	 		  	  	   	  System.out.print(" ");
 	 		  	  	   }
 	 		  	  	   //Right Vals
 	 		  	  	   for(int k = 1; k<=(N-i+1); k++){
 	 		  	  	   	 System.out.print(i);
 	 		  	  	   }
 	 		  	  
 	 		  	  System.out.println();
 	 		  }


 	 		 
 	 	}


 	 	 {
			 	 		  System.out.println();
			 	 		  System.out.println("▼ Pattern 03 ▼");
			 	 		  System.out.println();

			 	 		  // 1st  Half

			 	 		  int N = 5;
			 	 		  for(int i = N; i>=1; i--){

			 	 		  	if(i == 5){
			 	 		  		for(int sgl=1; sgl<=N; sgl++){
			 	 		  			 System.out.print(sgl);
			 	 		  		}
			 	 		  		for(int sgl=N-1; sgl>=1; sgl--){
			 	 		  			 System.out.print(sgl);
			 	 		  		}

			 	 		  	}else{
			                      //Left Vals
			 	 		  	   for(int j = 1; j<=i; j++){
			 	 		  	   	   System.out.print(j);
			 	 		  	   }
			 	 		  	   //spcaes i = 4 3 2 1
			 	 		  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	   	  System.out.print("_");
			 	 		  	   }
			 	 		  	   //Right Vals
			 	 		  	   for(int k =i; k>=1; k--){
			 	 		  	   	  System.out.print(k);
			 	 		  	   }
			 	 		  	   

			 	 		  	}
			 	 		  	System.out.println();
			 	 		  	   
			 	 		  }


			 	 		  //2nd Half
			 	 		  for(int i = 2; i<=N; i++){
			 	 		  	  if(i==5){
			 	 		  	  	   for(int sgl=1; sgl<=N; sgl++){
			 	 		  	  	   	   System.out.print(sgl);
			 	 		  	  	   }
			 	 		  	  	   for(int sgl=N-1; sgl>=1; sgl--){
			 	 		  	  	   	   System.out.print(sgl);
			 	 		  	  	   }

			 	 		  	  }else{
			 	 		  	  	   //Left Vals
			 	 		  	  	   for(int j = 1; j<=i; j++){
			 	 		  	  	   	   System.out.print(j);
			 	 		  	  	   }
			 	 		  	  	   //spaces here we are decreasing the spcaes Buddy 
			 	 		  	  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	  	   	  System.out.print("_");
			 	 		  	  	   }
			 	 		  	  	   //Right Vals
			 	 		  	  	   for(int k = i; k>=1; k--){
			 	 		  	  	   	 System.out.print(k);
			 	 		  	  	   }
			 	 		  	  }
			 	 		  	  System.out.println();
			 	 		  }
               } //end of 3rd

               {
			 	 		  System.out.println();
			 	 		  System.out.println("▼ Pattern 04th ▼");
			 	 		  System.out.println();

			 	 		  // 1st  Half

			 	 		  int N = 5;
			 	 		  for(int i = 1; i<=N; i++){

			 	 		  	if(i == 5){
			 	 		  		for(int sgl=N; sgl>=1; sgl--){
			 	 		  			 System.out.print(sgl);
			 	 		  		}
			 	 		  		for(int sgl=2; sgl<=N; sgl++){
			 	 		  			 System.out.print(sgl);
			 	 		  		}

			 	 		  	}else{
			                      //Left Vals
			 	 		  	   for(int j = i; j>=1; j--){
			 	 		  	   	   System.out.print(j);
			 	 		  	   }
			 	 		  	   //spcaes i = 4 3 2 1
			 	 		  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	   	  System.out.print("_");
			 	 		  	   }
			 	 		  	   //Right Vals
			 	 		  	   for(int k =1; k<=i; k++){
			 	 		  	   	  System.out.print(k);
			 	 		  	   }
			 	 		  	   

			 	 		  	}
			 	 		  	System.out.println();
			 	 		  	   
			 	 		  }


			 	 		  //2nd Half
			 	 		  for(int i = N-1; i>=1; i--){
			 	 		  	  
			 	 		  	  	   //Left Vals
			 	 		  	  	   for(int j=i; j>=1; j--){
			 	 		  	  	   	   System.out.print(j);
			 	 		  	  	   }
			 	 		  	  	   //spaces here we are decreasing the spcaes Buddy 
			 	 		  	  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	  	   	  System.out.print("_");
			 	 		  	  	   }
			 	 		  	  	   //Right Vals
			 	 		  	  	   for(int k = 1; k<=i; k++){
			 	 		  	  	   	 System.out.print(k);
			 	 		  	  	   }
			 	 		  	  
			 	 		  	  System.out.println();
			 	 		  }
               } //end of 4th
               


 	 	 {
			 	 		  System.out.println();
			 	 		  System.out.println("▼ Pattern  05th ▼");
			 	 		  System.out.println();

			 	 		  // 1st  Half

			 	 		  int N = 5;
			 	 		  for(int i = N; i>=1; i--){

			 	 		  	if(i == N){
			 	 		  		for(int sgl=N; sgl>=1; sgl--){
			 	 		  			 System.out.print(sgl);
			 	 		  		}
			 	 		  		for(int sgl=2; sgl<=N; sgl++){
			 	 		  			 System.out.print(sgl);
			 	 		  		}

			 	 		  	}else{
			                      //Left Vals
			 	 		  	   for(int j = i; j>=1; j--){
			 	 		  	   	   System.out.print(j);
			 	 		  	   }
			 	 		  	   //spcaes i = 4 3 2 1
			 	 		  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	   	  System.out.print("_");
			 	 		  	   }
			 	 		  	   //Right Vals
			 	 		  	   for(int k =1; k<=i; k++){
			 	 		  	   	  System.out.print(k);
			 	 		  	   }
			 	 		  	   

			 	 		  	}
			 	 		  	System.out.println();
			 	 		  	   
			 	 		  }


			 	 		  //2nd Half
			 	 		  for(int i = 2; i<=N; i++){
			 	 		  	  if(i==5){
			 	 		  	  	   for(int sgl=N; sgl>=1; sgl--){
			 	 		  	  	   	   System.out.print(sgl);
			 	 		  	  	   }
			 	 		  	  	   for(int sgl=2; sgl<=N; sgl++){
			 	 		  	  	   	   System.out.print(sgl);
			 	 		  	  	   }

			 	 		  	  }else{
			 	 		  	  	   //Left Vals
			 	 		  	  	   for(int j = i; j>=1; j--){
			 	 		  	  	   	   System.out.print(j);
			 	 		  	  	   }
			 	 		  	  	   //spaces here we are decreasing the spcaes Buddy 
			 	 		  	  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	  	   	  System.out.print("_");
			 	 		  	  	   }
			 	 		  	  	   //Right Vals
			 	 		  	  	   for(int k = 1; k<=i; k++){
			 	 		  	  	   	 System.out.print(k);
			 	 		  	  	   }
			 	 		  	  }
			 	 		  	  System.out.println();
			 	 		  }
               } //end of 5th



 	 	 {
			 	 		  System.out.println();
			 	 		  System.out.println("▼ Pattern 07th ▼");
			 	 		  System.out.println();

			 	 		  // 1st  Half

			 	 		  int N = 5;
			 	 		  for(int i =1; i<=N; i++){

			 	 		  	if(i == 5){
			 	 		  		for(int sgl=1; sgl<=N; sgl++){
			 	 		  			  if(sgl% 2 == 1) System.out.print((char)(sgl + 64));	
			 	 		  			  else System.out.print((char)(96 + sgl ));
			 	 		  		}
			 	 		  		for(int sgl=N-1; sgl>=1; sgl--){
			 	 		  			 if(sgl % 2 == 1) System.out.print((char)(64 + sgl));
			 	 		  			 else System.out.print((char)(96 + sgl));
			 	 		  		}

			 	 		  	}else{
			                      //Left Vals
			 	 		  	   for(int j = 1; j<=i; j++){
			 	 		  	   	      if(j%2 == 1) System.out.print((char)(64 + j));
			 	 		  	   	      else System.out.print((char)(96 + j));
			 	 		  	   }
			 	 		  	   //spcaes i = 4 3 2 1
			 	 		  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	   	  System.out.print("_");
			 	 		  	   }
			 	 		  	   //Right Vals
			 	 		  	   for(int k =i; k>=1; k--){
			 	 		  	   	    if(k % 2 == 1) System.out.print((char)(64 + k));
			 	 		  	   	    else System.out.print((char)(96 + k));
			 	 		  	   }
			 	 		  	   

			 	 		  	}
			 	 		  	System.out.println();
			 	 		  	   
			 	 		  }


			 	 		  //2nd Half
			 	 		  for(int i = N-1; i>=1; i--){
			 	 		  	  
			 	 		  	  	   //Left Vals
			 	 		  	  	   for(int j = 1; j<=i; j++){
			 	 		  	  	   	   if(j%2 ==1) System.out.print((char)(64 + j));
			 	 		  	  	   	   else System.out.print((char)(96 + j));
			 	 		  	  	   }
			 	 		  	  	   //spaces here we are Increasing the spcaes Buddy 
			 	 		  	  	   for(int sp = 1; sp<=(2*(N-i)-1); sp++){
			 	 		  	  	   	  System.out.print("_");
			 	 		  	  	   }
			 	 		  	  	   //Right Vals
			 	 		  	  	   for(int k = i; k>=1; k--){
			 	 		  	  	   	  if(k % 2 ==1) System.out.print((char)(64 + k));
			 	 		  	  	   	  else System.out.print((char)(96 + k));
			 	 		  	  	   }
			 	 		  	  
			 	 		  	  System.out.println();
			 	 		  }
               } //end of 7th



                {
			 	 		  System.out.println();
			 	 		  System.out.println("▼ Pattern  08th ▼");
			 	 		  System.out.println();

			 	 		  // 1st  Half

			 	 		  int N = 5;
			 	 		  for(int i = 1; i<=N; i++){

			 	 		  	if(i == 1){
			 	 		  		for(int sgl=1; sgl<=N; sgl++){
			 	 		  			   if(sgl % 2 == 1) System.out.print((char)(64 + sgl));
			 	 		  			   else System.out.print((char)(96 + sgl));
			 	 		  		}
			 	 		  		for(int sgl=N-1; sgl>=1; sgl--){
			 	 		  			   if(N-i % 2 ==1) System.out.print((char)(64 + sgl));
			 	 		  			   else System.out.print((char)(96 + sgl));
			 	 		  		}

			 	 		  	}else{
			                      //Left Vals
			 	 		  	   for(int j = i; j<=N; j++){
			 	 		  	   	    if (j%2 == 1) System.out.print((char)(64 + j));
			 	 		  	   	    else System.out.print((char)(96 + j));
			 	 		  	   }
			 	 		  	   //spcaes i = 4 3 2 1 Fuck Bro You did Mistake of sp loop again Focus on Yourself Buddy
			 	 		  	   for(int sp = 1; sp<=(2*i-3); sp++){
			 	 		  	   	  System.out.print("_");
			 	 		  	   }
			 	 		  	   //Right Vals
			 	 		  	   for(int k =N; k>=i; k--){
			 	 		  	   	   if(k%2 == 1) System.out.print((char)(64 + k));
			 	 		  	   	   else System.out.print((char)(96 + k));
			 	 		  	   }
			 	 		  	   

			 	 		  	}
			 	 		  	System.out.println();
			 	 		  	   
			 	 		  }


			 	 		  //2nd Half
			 	 		  for(int i = N-1; i>=1; i--){
			 	 		  	  if(i==1){
			 	 		  	  	   for(int sgl=1; sgl<=N; sgl++){
			 	 		  	  	   	    if(sgl % 2 == 1) System.out.print((char)(64 + sgl));
			 	 		  	  	   	    else System.out.print((char)(96 + sgl));
			 	 		  	  	   }
			 	 		  	  	   for(int sgl=N-1; sgl>=1; sgl--){
			 	 		  	  	   	    if(sgl % 2 == 1) System.out.print((char)(64 + sgl));
			 	 		  	  	   	    else System.out.print((char)(96 + sgl));
			 	 		  	  	   }

			 	 		  	  }else{
			 	 		  	  	   //Left Vals
			 	 		  	  	   for(int j = i; j<=N; j++){
			 	 		  	  	   	    if(j % 2 == 1) System.out.print((char)(64 + j));
			 	 		  	  	   	    else System.out.print((char)(96 + j));
			 	 		  	  	   }
			 	 		  	  	   //spaces here we are decreasing the spcaes Buddy 7 5 3 1 i = 4
			 	 		  	  	   for(int sp = 1; sp<=(2*i-3); sp++){
			 	 		  	  	   	  System.out.print("_");
			 	 		  	  	   }
			 	 		  	  	   //Right Vals
			 	 		  	  	   for(int k = N; k>=i; k--){
			 	 		  	  	   	  if(k%2==1) System.out.print((char)(64 + k));
			 	 		  	  	   	  else System.out.print((char)(96 + k));
			 	 		  	  	   }
			 	 		  	  }
			 	 		  	  System.out.println();
			 	 		  }
               } //end of 8th
 	 	}
 	 }
 