class Patterns_01 {
	public static void main(String[] args) {


		{
			System.out.println();
			System.out.println("Pattern 1");

			for(int i = 1; i<=5; i++){
				for(int j = 1; j<=5; j++){
					if(j % 2 == 0){
						System.out.print("0");
					}else{
						System.out.print("1");
					}
				}
				System.out.println();
			}
		}


		{
			System.out.println();
			System.out.println("Pattern 02");

			for(int i = 1; i<=5; i++){
				for(int j = 1; j<=5; j++){
					if(i % 2 == 1){
						System.out.print((char)(64 + i));
					}else{
						System.out.print((char)(96 + i));
					}

				}
				System.out.println();
			}
		}

		{
			System.out.println();
			System.out.println("Pattern 03");

			for(int i = 1; i<=5; i++){
				for(int j = 1; j<=5; j++){
					if(i % 2 == 1){
						System.out.print((char)( 70 - i));
					}else{
						System.out.print((char)(102 - i));
					}
				}
				System.out.println();
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 04");

			for(int i = 1; i<=5; i++){
				for(int j = 1; j<=5; j++){
					if(j % 2 == 1){
						System.out.print((char)(64 + j));
					}
					else{
						System.out.print((char)(96 + j));
					}

				}
				System.out.println();
			}
		}

		{
			System.out.println();
			System.out.println("Pattern 05");

			for(int i = 1; i<=5; i++){
				for(int j = 5; j>=1; j--){
					if(j % 2 == 1) System.out.print((char)(64 + j));
					else System.out.print((char)(96 + j));
				}
				System.out.println();
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 06");

			for(int i = 1; i<=8; i++){
				for(int j = 1; j<=5; j++){
					if(i % 2 == 0){
						System.out.print((char)(64 + i/2));
						
					}else{
						System.out.print("1");
					}

				}
				System.out.println();
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 7");

			for(int i = 1; i<=5; i++){
				for(int j = 5; j>=1; j--){
					if(i>j){
						System.out.print(j);
					}else{
						System.out.print(i);
					}
				}
				System.out.println();
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 8");

			for(int i = 5; i>=1; i--){
				for(int j = 1; j<=5; j++){
					if(j > i){
						System.out.print(i);
					}else{
                        System.out.print(j);
					}
				}
				System.out.println();
			}
		}
		{
			System.out.println();
			System.out.println("Pattern 9");

			for(int i = 1; i<=5; i++){
				for(int j=1; j<=5; j++){
					if(j < i){
						System.out.print(j);
					}else{
						System.out.print(i);
					}
				}
				System.out.println();
			}
		}

		{ // Try again Fail Again Try Fail Again 
			
			System.out.println();
			System.out.println("Pattern 10");

			for(int i = 1; i<=5; i++){
				for(int j = 1; j<=5; j++){
					if(i < j){
						System.out.print(j);
					}else{
						System.out.print(i);
					}
				}
				System.out.println();
			}
		}


	}
}