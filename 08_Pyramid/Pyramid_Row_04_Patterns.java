import java.util.Scanner;
public class Pyramid_Row_04_Patterns{
	 public static void main(String[] args) {
	 	// {
	 	// 	System.out.println("Welcome to Pyramid Part 02 Patterns ");
	 	// 	System.out.println("Star Pattern 01");

	 	// 	Scanner sc = new Scanner(System.in);
	 	// 	int N = sc.nextInt();

	 	// 	for(int i =1; i<=N; i++){
	 	// 		if(i==1){
	 	// 			 for(int sgl = 1; sgl<2*N; sgl++){
	 	// 			 	 System.out.print("*");
	 	// 			 }
	 	// 		}else{
	 	// 			 //Left Vals
	 	// 			 for(int j=i; j<=N; j++){
	 	// 			 	 System.out.print("*");
	 	// 			 }
	 	// 			 //spcaes 1 3 5 7
	 	// 			 for(int sp=1; sp<=(2*i-3); sp++){
	 	// 			 	System.out.print(" ");
	 	// 			 }
	 	// 			 //Right Vals (k = i to <=N bhi chalega bhai)
	 	// 			 for(int k=1; k<=(N-i+1); k++){
	 	// 			 	System.out.print("*");
	 	// 			 }

	 	// 		}
	 	// 		System.out.println();
	 	// 	}


	 	// 	sc.close();

	 	// }

	 	{
	 		  System.out.println("Star Dicision Making Pattern 02");
	 		  int N = 5;
	 		  for(int i = 1; i<=N; i++){
	 		  	  if(i==5){
	 		  	  	  for(int sgl=1; sgl<2*N; sgl++){
	 		  	  	  	  System.out.print("*");
	 		  	  	  }
	 		  	  }else{
	 		  	  	  //Left Vals
	 		  	  	  for(int j = 1; j<=i; j++){
	 		  	  	  	 System.out.print("*");
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 2*(N-i)-1; sp>=1; sp--){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = 1; k<=i; k++){
	 		  	  	  	 System.out.print("*");
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}

	 	{     
	 		 System.out.println();
	 		  System.out.println("Pattern 03");
	 		  System.out.println();
	 		  int N = 5;
	 		  for(int i = 1; i<=N; i++){
	 		  	  if(i==1){
	 		  	  	  for(int sgl=1; sgl<2*N; sgl++){
	 		  	  	  	  System.out.print(i);
	 		  	  	  }
	 		  	  }else{ // 2 3 4 5
	 		  	  	  //Left Vals
	 		  	  	  for(int j = 1; j<=(N-i+1); j++){
	 		  	  	  	 System.out.print((i));
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 1; sp<=(2*i-3); sp++){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = 1; k<=(N-i+1); k++){
	 		  	  	  	 System.out.print(i);
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}

	 	{     
	 		  System.out.println();
	 		  System.out.println("Pattern 04 ↓ ");
	 		  System.out.println();
	 		  int N = 5;
	 		  for(int i = 5; i>=1; i--){
	 		  	  if(i==5){
	 		  	  	  for(int sgl=1; sgl<2*N; sgl++){
	 		  	  	  	  System.out.print(i);
	 		  	  	  }
	 		  	  }else{ // 2 3 4 5
	 		  	  	  //Left Vals
	 		  	  	  for(int j = 1; j<=(i); j++){
	 		  	  	  	 System.out.print(i);
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 1; sp<=2*(N-i+1)-3; sp++){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = 1; k<=(i); k++){
	 		  	  	  	 System.out.print(i);
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}

	 	{     
	 		  System.out.println();
	 		  System.out.println("Pattern 05 ↓ ");
	 		  System.out.println();
	 		  int N = 5;
	 		  for(int i = 5; i>=1; i--){
	 		  	  if(i==5){
	 		  	  	  // left Part 
	 		  	  	  for(int sgl=1; sgl<=N; sgl++){
	 		  	  	  	  System.out.print(sgl);
	 		  	  	  }
	 		  	  	  //Right Part
	 		  	  	  for(int sgl=N-1; sgl>=1; sgl--){
	 		  	  	  	 System.out.print(sgl);
	 		  	  	  }
	 		  	  }else{ // 2 3 4 5
	 		  	  	  //Left Vals
	 		  	  	  for(int j = 1; j<=(i); j++){
	 		  	  	  	 System.out.print(j);
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 1; sp<=2*(N-i+1)-3; sp++){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = i; k>=1; k--){
	 		  	  	  	 System.out.print(k);
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}


	 	{     
	 		  System.out.println();
	 		  System.out.println("Pattern 06 ↓ ");
	 		  System.out.println();
	 		  int N = 5;
	 		  for(int i = 1; i<=N; i++){
	 		  	  if(i==1){
	 		  	  	  // left Part 
	 		  	  	  for(int sgl=1; sgl<=N; sgl++){
	 		  	  	  	  System.out.print(sgl);
	 		  	  	  }
	 		  	  	  //Right Part
	 		  	  	  for(int sgl=N-1; sgl>=1; sgl--){
	 		  	  	  	 System.out.print(sgl);
	 		  	  	  }
	 		  	  }else{ // 2 3 4 5
	 		  	  	  //Left Vals
	 		  	  	  for(int j = i; j<=N; j++){
	 		  	  	  	 System.out.print(j);
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 1; sp<=(2*i-3); sp++){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = N; k>=i; k--){
	 		  	  	  	 System.out.print(k);
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}


	 	{     
	 		  System.out.println();
	 		  System.out.println("Pattern 07 ↓ ");
	 		  System.out.println();
	 		  int N = 5;
	 		  for(int i = 1; i<=N; i++){
	 		  	  if(i==1){
	 		  	  	  // left Part 
	 		  	  	  for(int sgl=N; sgl>=1; sgl--){
	 		  	  	  	  System.out.print(sgl);
	 		  	  	  }
	 		  	  	  //Right Part
	 		  	  	  for(int sgl=2; sgl<=N; sgl++){
	 		  	  	  	 System.out.print(sgl);
	 		  	  	  }
	 		  	  }else{ // 2 3 4 5
	 		  	  	  //Left Vals
	 		  	  	  for(int j = N; j>=i; j--){
	 		  	  	  	 System.out.print(j);
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 1; sp<=(2*i-3); sp++){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = i; k<=N; k++){
	 		  	  	  	 System.out.print(k);
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}

	 	{     
	 		  System.out.println();
	 		  System.out.println("Pattern 07 ↓ ");
	 		  System.out.println();
	 		  int N = 5;
	 		  for(int i = 1; i<=N; i++){
	 		  	  if(i==1){
	 		  	  	  // left Part 
	 		  	  	  for(int sgl=N; sgl>=1; sgl--){
	 		  	  	  	  System.out.print(sgl);
	 		  	  	  }
	 		  	  	  //Right Part
	 		  	  	  for(int sgl=2; sgl<=N; sgl++){
	 		  	  	  	 System.out.print(sgl);
	 		  	  	  }
	 		  	  }else{ // 2 3 4 5
	 		  	  	  //Left Vals
	 		  	  	  for(int j = N; j>=i; j--){
	 		  	  	  	 System.out.print(j);
	 		  	  	  }
	 		  	  	  //Spaces
	 		  	  	  for(int sp = 1; sp<=(2*i-3); sp++){
	 		  	  	  	 System.out.print("_");
	 		  	  	  }

	 		  	  	  //Right vals
	 		  	  	  for (int k = i; k<=N; k++){
	 		  	  	  	 System.out.print(k);
	 		  	  	  }
	 		  	  }
	 		  	  System.out.println();
	 		  }
	 	}
	 	
	 }
}