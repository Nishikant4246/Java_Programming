class Patterns_Part_02 {
    public static void main(String[] args) {
        {
            System.out.println("");
            System.out.println("Pattern 1");
            // here no needs to initialize c

            int cnt = 1;
            for (int i = 1; i <= 5; i++) {
                // spaces
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" \t");
                }
                // Values
                for (int j = 5; j >= i; j--) {
                    System.out.print(cnt + "\t");
                    cnt++;
                }
                System.out.println();
            }
        }

        {
            System.out.println("");
            System.out.println("Pattern 2");

            int cnt = 15;
            for (int i = 1; i <= 5; i++) {
                // spaces
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" \t");
                }
                // Numbers
                for (int j = i; j <= 5; j++) {
                    System.out.print(cnt + "\t");
                    cnt--;
                }
                /*
                for (int j = 5; j >= i; j--) {
                    System.out.print(cnt + "\t");
                    cnt--;
                }
                */
                System.out.println();
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 3");

            int cnt = 5;
            for (int i = 5; i >= 1; i--) {
                // spaces
                for (int sp = 5; sp > i; sp--) {
                    System.out.print(" \t");
                }
                // Values
                int c = cnt;
                for (int j = 1; j <= i; j++) {
                    System.out.print(c + "\t");
                    c--;
                }
                System.out.println();
                cnt = cnt + (i - 1);
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 4");

            int cnt = 11;
            for (int i = 5; i >= 1; i--) {
                // spaces
                for (int sp = 5; sp > i; sp--) {
                    System.out.print(" \t");
                }
                int c = cnt;
                // val
                for (int j = 1; j <= i; j++) {
                    System.out.print(c + " \t");
                    c++;
                }
                System.out.println();
                cnt = (cnt - i) + 1;
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 5");

            int cnt = 1;
            for (int i = 1; i <= 5; i++) {
                // spaces
                for (int sp = 1; sp < i; sp++) {
                    System.out.print(" \t");
                }
                int c = cnt;
                // val
                for (int j = 5; j >= i; j--) {
                    System.out.print(c + "\t");
                    c = c + j;
                }
                System.out.println();
                cnt++;
            }
        }

        {
            System.out.println();
            System.out.println("pattern 6");

            
        }


        { 
            System.out.println("----------------------------------------------------------");
            System.out.println("        Patterns Part 2 Row 02 Patterns Solutions:        ");
            System.out.println("----------------------------------------------------------");


        }

        {
        	System.out.println();
        	System.out.println("Pattern 1");

        	int cnt = 15;
        	for(int i = 1; i<=5; i++){
        		//spces
        		for(int sp = 1; sp<i; sp++){
        			System.out.print(" \t");
        		}
        		int c = cnt;
        		//Val
        		for(int j = 5; j>=i; j--){
                    System.out.print(c + "\t");
                    c = c- j;
        		}
        		System.out.println();
        		cnt--;
        	}
        }
        {
            System.out.println();
            System.out.println("Pattern 2");

            int cnt = 11;
            for(int i = 1; i<=5; i++){
                //speces
                for(int sp=1; sp<i; sp++){
                    System.out.print(" \t");

                }
                //Val
                int c = cnt;
                for(int j = 5; j>=i; j--){
                    System.out.print(c + "\t");
                    c = c - j + 1;
                }
                System.out.println();
                cnt++;
            }

        }

        {

            System.out.println();
            System.out.println(" Pattern 3");

            int cnt = 1;
            for(int i = 1; i<=5; i++){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" \t");

                }
                //Val
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c +"\t");
                    c = c + j;
                }
                System.out.println();
                cnt = cnt + i + 1;
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 4");

            int cnt = 1;
            for(int i = 1; i<= 5; i++){
                //spces
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" \t");
                }
                //values
                int c = cnt ; 
                for(int j = i; j<=5; j++){
                    System.out.print(c + "\t");
                    c = c + j + 1;
                }
                System.out.println();
                cnt = cnt + i;
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 5");

            int cnt = 15;

            for(int i = 1; i<=5; i++){
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" \t");
                }
                //values 
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c + " \t");
                    c = c  - j;  
                }
                System.out.println();
                cnt = cnt - i - 1;
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 6");

            int cnt= 15;
            for(int i = 1; i<=5; i++){

                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print(" \t");
                }
                //Values 
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c + "\t");
                    c = (c - j ) - 1;
                }
                System.out.println();
                cnt = cnt - i;
            }

        }

        { 
            System.out.println("----------------------------------------------------------");
            System.out.println("        Patterns Part 2 Row 03 Patterns Solutions:        ");
            System.out.println("----------------------------------------------------------");

        }


        {
            System.out.println();
            System.out.println("Pattern 1");

            int cnt = 1;
            for(int i = 1; i<=5; i++){
                //spaces
                for(int sp = i; sp<5; sp++){
                    System.out.print(" \t");
                }
                //Values
                for(int j = 1; j<=i; j++){
                    System.out.print(cnt + "\t");
                    cnt++;
                }
                System.out.println();
            }
        }

        {
            System.out.println();
            System.out.println("pattern 2");

            int N = 5;

            int cnt = (N * (N + 1))/2;

            for(int i = 1; i<=5; i++){
                //spaces
                for(int sp=5; sp>i; sp--){
                    System.out.print("\t");
                }
                //values 
                for(int j = 1; j<=i; j++){
                    System.out.print(cnt + "\t");
                    cnt--;
                }
                System.out.println();

            }
        }

        {
            System.out.println();
            System.out.println("Pattern 3");

            int cnt = 1; 
            for(int i = 1; i<=5; i++){
                //spaces
                for(int sp = 5; sp>i; sp--){
                    System.out.print("\t");
                }
                //Values
                int c = cnt;
                for(int j = 1; j<=i; j++){
                    System.out.print(c+ " \t");
                    c--;
                }
                System.out.println();
                cnt = cnt + i + 1;
            }
        }
        {
            System.out.println();
            System.out.println("Pattern 4");

            int cnt = 15; 
            for(int i = 1; i<=5; i++){
                //spcaes
                for(int sp = 5; sp>i; sp--){
                    System.out.print("\t");
                }
                //Values
                int c = cnt;
                for(int j = 1; j<=i; j++){
                    System.out.print(c + "\t");
                    c++;
                }
                System.out.println();
                cnt = cnt - i - 1;
            }
        }
        {
            System.out.println();
            System.out.println("Pattern 5");

            int cnt = 1;
            for(int i = 5; i>=1; i--){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }
                //Values
                int c = cnt;
                for(int j = 5; j>=i; j--){
                    System.out.print(c + "\t");
                    c = (c + j) -1;
                }
                System.out.println();
                cnt = cnt + 1;  
            }
        }

        {
            System.out.println();
            System.out.println("pattern 6");

             int cnt = 5;
             for(int i = 5; i>=1; i--){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }
                //values
                int c = cnt;
                for(int j = 5; j>= i; j--){
                    System.out.print(c + "\t");
                    c = c + j;
                }
                System.out.println();
                cnt--;
             }
        }
        { 
            System.out.println("----------------------------------------------------------");
            System.out.println("        Patterns Part 2 Row 04 Patterns Solutions:        ");
            System.out.println("----------------------------------------------------------");

        }
        {
            System.out.println();
            System.out.println("pattern 1");

            int cnt = 11; 
            for (int i = 5; i>=1; i--){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }
                //values
                int c = cnt;
                for(int j = 5; j>= i; j--){
                    System.out.print(c + "\t");
                    c = c - j;
                }
                System.out.println();
                cnt++;
            }
        }

        {
            System.out.println();
            System.out.println("Pattern 2");

            int cnt = 15;
            for(int i = 5; i>=1; i--){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }
                //values
                int c = cnt;
                for(int j = 5; j>=i; j--){
                    System.out.print(c + "\t");
                    c = (c -j) + 1;
                }
                System.out.println();
                cnt--;
            }
        }
        {
            System.out.println();
            System.out.println("Pattern 3");

            int cnt = 11;
            for(int i = 5; i>=1; i--){
                //spcaes
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }
                //Values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c + "\t");
                    c = (c + j) + 1;
                }
                System.out.println();
                cnt = (cnt - i) + 1;
            }
        }
        {
            System.out.println();
            System.out.println("pattern 4");

            int cnt = 15;

            for(int i = 5; i>=1; i--){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }
                //Values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c + "\t");
                    c = c + j;
                }
                System.out.println();
                cnt = cnt - i;

            }
        }
        {
            System.out.println();
            System.out.println("Pattern 5");

            int cnt = 5;
            for(int i = 5; i>=1; i--){
                //spaces
                for(int sp = 1; sp<i; sp++){
                    System.out.print("\t");
                }

                //Values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c + "\t");
                    c = c - j - 1;
                }
                System.out.println();
                cnt = (cnt + i) - 1;
            }
        }
        {
            System.out.println();
            System.out.println(" Pattern 6");

            int cnt = 1;

            for(int i = 5; i>=1; i--){
                //spaces
                for(int sp= 1; sp<i; sp++){
                    System.out.print("\t");
                }

                //Values
                int c = cnt;
                for(int j = i; j<=5; j++){
                    System.out.print(c + "\t");
                    c = c - j;
                }
                System.out.println();
                cnt = cnt + i;
            }
        }
System.out.println();
System.out.println();
System.out.println("----------------------- Reward Loading for You ---------------------------");        


java.util.Scanner sc = new java.util.Scanner(System.in);
String name;
try {
    System.out.print("\u001B[1;36mEnter your name, champion: \u001B[0m");
    name = sc.nextLine().trim();
    System.out.println("\u001B[1;33m\nHey " + name + "! A surprise is waiting for you...\u001B[0m\n");

    String ans = "";
    while (!ans.equalsIgnoreCase("yes")) {
        System.out.print("\u001B[1;35mType YES to open your gift box: \u001B[0m");
        ans = sc.nextLine().trim();
        if (!ans.equalsIgnoreCase("yes"))
            System.out.println("\u001B[31mNot that, buddy! Try again :)\u001B[0m");
    }

    String[] box = {
        "     ___________",
        "    |___________|",
        "     |         |",
        "     |    ?    |",
        "     |_________|"
    };
    for (String line : box) {
        System.out.println("\u001B[1;31m" + line + "\u001B[0m");
        Thread.sleep(150);
    }
    System.out.println();
    for (int i = 2; i >= 1; i--) {
        System.out.println("\u001B[1;33m   Opening in " + i + "...\u001B[0m");
        Thread.sleep(600);
    }
    System.out.println("\u001B[1;32m   BOOM! Here it comes!\u001B[0m\n");
    Thread.sleep(500);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
    name = "Buddy";
}


{
    String[] c = {"\u001B[31m", "\u001B[33m", "\u001B[32m", "\u001B[36m", "\u001B[34m", "\u001B[35m"};
    String R = "\u001B[0m";
    String[] trophy = {
        "    ___________",
        "   '._==_==_=_.'",
        "   .-\\:      /-.",
        "  | (|:.     |) |",
        "   '-|:.     |-'",
        "     \\::.    /",
        "      '::. .'",
        "        ) (",
        "      _.' '._",
        "     '-------'"
    };
    String[] msgs = {
        "GREAT WORK BUDDY!",
        "Awesome Job, Your Logic is Getting Sharper!",
        "Loops are no Longer Lcary Yeeee, You Own them Now!",
        "Keep Going, a Future Developer is Rising!"
    };
    try {
        for (String line : trophy) {
            System.out.println("\u001B[1;33m" + line + R);
            Thread.sleep(150);
        }
        System.out.println();
        for (int m = 0; m < msgs.length; m++) {
            for (int i = 0; i < msgs[m].length(); i++) {
                System.out.print(c[(i + m) % c.length] + msgs[m].charAt(i));
                Thread.sleep(35);
            }
            System.out.println(R);
        }
        System.out.println();
        for (int i = 1; i <= 5; i++) {
            for (int s = 1; s <= 10 - i; s++) System.out.print(" ");
            System.out.print(c[i]);
            for (int k = 1; k <= i; k++) System.out.print("N ");
            System.out.println(R);
            Thread.sleep(200);
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}












    }
}


