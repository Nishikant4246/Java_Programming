public class Pyramid_Row_05_Patterns{
	   public static void main(String[] args) {
	   	     {
	   	     	  System.out.println("Row_05_Patterns");
	   	     	  System.out.println("Pattern 01");

	   	     	  int N = 15;
	   	     	  for(int i=1; i<=N; i++){
	   	     	  	  if(i == N){
	   	     	  	  	  for(int sgl = 1; sgl<2*N; sgl++){
	   	     	  	  	  	  System.out.printf("%4d" , i);
	   	     	  	  	  }
	   	     	  	  }else{
	   	     	  	  	  //Left Vals
	   	     	  	  	  for(int j=1; j<=i; j++){
	   	     	  	  	  	  System.out.printf("%4d",i);
	   	     	  	  	  }
	   	     	  	  	  //Spaces
	   	     	  	  	  for(int sp =1; sp<=(2*(N-i)-1); sp++){
	   	     	  	  	  	  System.out.printf("%4s", "_");
	   	     	  	  	  }
	   	     	  	  	  //Right Vals
	   	     	  	  	  for(int k=1; k<=i; k++){
	   	     	  	  	  	  System.out.printf("%4d", i);
	   	     	  	  	  }
	   	     	  	  }
	   	     	  	  System.out.println();
	   	     	  }
	   	     }

	   	     {
	   	     	  System.out.println("Pattern 02");

	   	     	  int N = 5;
	   	     	  for(int i=N; i>=1; i--){
	   	     	  	  if(i == 1){
	   	     	  	  	  for(int sgl = 1; sgl<2*N; sgl++){
	   	     	  	  	  	  System.out.printf("%4d" , i);
	   	     	  	  	  }
	   	     	  	  }else{
	   	     	  	  	  //Left Vals
	   	     	  	  	  for(int j=1; j<=(N-i+1); j++){
	   	     	  	  	  	  System.out.printf("%4d",i);
	   	     	  	  	  }
	   	     	  	  	  //Spaces
	   	     	  	  	  for(int sp =1; sp<=(2*i-3); sp++){
	   	     	  	  	  	  System.out.printf("%4s", "_");
	   	     	  	  	  }
	   	     	  	  	  //Right Vals
	   	     	  	  	  for(int k=1; k<=(N-i+1); k++){
	   	     	  	  	  	  System.out.printf("%4d", i);
	   	     	  	  	  }
	   	     	  	  }
	   	     	  	  System.out.println();
	   	     	  }
	   	     }
	   	     

	   	     
	   	     {   
	   	     	  System.out.println();
	   	     	  System.out.println(" ▼ Pattern 09 ▼ ");

	   	     	  int N = 5;
	   	     	  for(int i=1; i<=N; i++){
	   	     	  	  if(i == N){
	   	     	  	  	  for(int sgl = 1; sgl<=N; sgl++){
	   	     	  	  	  	   if(sgl % 2 == 1){
	   	     	  	  	  	   	 System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	   }else{
	   	     	  	  	  	   	  System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	   }
	   	     	  	  	  }
	   	     	  	  	  for(int sgl = N-1; sgl>=1; sgl--){
	   	     	  	  	  	  if (sgl % 2 == 1){
	   	     	  	  	  	  	System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	 System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }else{
	   	     	  	  	  //Left Vals
	   	     	  	  	  for(int j=1; j<=i; j++){
	   	     	  	  	  	    if(j % 2 == 1){
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (64 + j));
	   	     	  	  	  	    }else{
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (96 + j));
	   	     	  	  	  	    }
	   	     	  	  	  }
	   	     	  	  	  //Spaces
	   	     	  	  	  for(int sp =1; sp<=(2*(N-i)-1); sp++){
	   	     	  	  	  	  System.out.printf("%4s", "_");
	   	     	  	  	  }
	   	     	  	  	  //Right Vals
	   	     	  	  	  for(int k=1; k<=i; k++){
	   	     	  	  	  	  if(k % 2 == 1){
	   	     	  	  	  	  	   System.out.printf("%4c",(char) (64 + k));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	    System.out.printf("%4c",(char) (64 + k));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }
	   	     	  	  System.out.println();
	   	     	  }
	   	     }

	   	     {   
	   	     	  System.out.println();
	   	     	  System.out.println(" ▼ Pattern 10 ▼ ");

	   	     	  int N = 5;
	   	     	  for(int i=1; i<=N; i++){
	   	     	  	  if(i == N){
	   	     	  	  	  for(int sgl = N; sgl>=1; sgl--){
	   	     	  	  	  	   if(sgl % 2 == 1){
	   	     	  	  	  	   	 System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	   }else{
	   	     	  	  	  	   	  System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	   }
	   	     	  	  	  }
	   	     	  	  	  for(int sgl = 2; sgl<=N; sgl++){
	   	     	  	  	  	  if (sgl % 2 == 1){
	   	     	  	  	  	  	System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	 System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }else{
	   	     	  	  	  //Left Vals
	   	     	  	  	  for(int j=i; j>=1; j--){
	   	     	  	  	  	    if(j % 2 == 1){
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (64 + j));
	   	     	  	  	  	    }else{
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (96 + j));
	   	     	  	  	  	    }
	   	     	  	  	  }
	   	     	  	  	  //Spaces
	   	     	  	  	  for(int sp =1; sp<=(2*(N-i)-1); sp++){
	   	     	  	  	  	  System.out.printf("%4s", "_");
	   	     	  	  	  }
	   	     	  	  	  //Right Vals
	   	     	  	  	  for(int k=1; k<=i; k++){
	   	     	  	  	  	  if(k % 2 == 1){
	   	     	  	  	  	  	   System.out.printf("%4c",(char) (64 + k));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	    System.out.printf("%4c",(char) (64 + k));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }
	   	     	  	  System.out.println();
	   	     	  }
	   	     }


	   	     {   
	   	     	  System.out.println();
	   	     	  System.out.println(" ▼ Pattern 11 ▼ ");

	   	     	  int N = 5;
	   	     	  for(int i=N; i>=1; i--){
	   	     	  	  if(i == 1){
	   	     	  	  	  for(int sgl = N; sgl>=1; sgl--){
	   	     	  	  	  	   if(sgl % 2 == 1){
	   	     	  	  	  	   	 System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	   }else{
	   	     	  	  	  	   	  System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	   }
	   	     	  	  	  }
	   	     	  	  	  for(int sgl = 2; sgl<=N; sgl++){
	   	     	  	  	  	  if (sgl % 2 == 1){
	   	     	  	  	  	  	System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	 System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }else{
	   	     	  	  	  //Left Vals
	   	     	  	  	  for(int j=5; j>=i; j--){
	   	     	  	  	  	    if(j % 2 == 1){
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (64 + j));
	   	     	  	  	  	    }else{
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (96 + j));
	   	     	  	  	  	    }
	   	     	  	  	  }
	   	     	  	  	  //Spaces
	   	     	  	  	  for(int sp =1; sp<=(2*i-3); sp++){
	   	     	  	  	  	  System.out.printf("%4s", "_");
	   	     	  	  	  }
	   	     	  	  	  //Right Vals
	   	     	  	  	  for(int k=i; k<=N; k++){
	   	     	  	  	  	  if(k % 2 == 1){
	   	     	  	  	  	  	   System.out.printf("%4c",(char) (64 + k));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	    System.out.printf("%4c",(char) (96 + k));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }
	   	     	  	  System.out.println();
	   	     	  }
	   	     }


	   	      {   
	   	     	  System.out.println();
	   	     	  System.out.println(" ▼ Pattern 13 ▼ ");

	   	     	  int N = 5;
	   	     	  for(int i=N; i>=1; i--){
	   	     	  	  if(i == 1){
	   	     	  	  	  for(int sgl = 1; sgl<=N; sgl++){
	   	     	  	  	  	   if(sgl % 2 == 1){
	   	     	  	  	  	   	 System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	   }else{
	   	     	  	  	  	   	  System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	   }
	   	     	  	  	  }
	   	     	  	  	  for(int sgl = N-1; sgl>=1; sgl--){
	   	     	  	  	  	  if (sgl % 2 == 1){
	   	     	  	  	  	  	System.out.printf("%4c",(char) (64 + sgl));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	 System.out.printf("%4c",(char) (96 + sgl));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }else{
	   	     	  	  	  //Left Vals
	   	     	  	  	  for(int j=i; j<=N; j++){
	   	     	  	  	  	    if(j % 2 == 1){
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (64 + j));
	   	     	  	  	  	    }else{
	   	     	  	  	  	    	 System.out.printf("%4c",(char) (96 + j));
	   	     	  	  	  	    }
	   	     	  	  	  }
	   	     	  	  	  //Spaces
	   	     	  	  	  for(int sp =1; sp<=(2*i-3); sp++){
	   	     	  	  	  	  System.out.printf("%4s", "_");
	   	     	  	  	  }
	   	     	  	  	  //Right Vals
	   	     	  	  	  for(int k=N; k>=i; k--){
	   	     	  	  	  	  if(k % 2 == 1){
	   	     	  	  	  	  	   System.out.printf("%4c",(char) (64 + k));
	   	     	  	  	  	  }else{
	   	     	  	  	  	  	    System.out.printf("%4c",(char) (96 + k));
	   	     	  	  	  	  }
	   	     	  	  	  }
	   	     	  	  }
	   	     	  	  System.out.println();
	   	     	  }
	   	     }



	   	     

	   	     
	   }
	   	     
}