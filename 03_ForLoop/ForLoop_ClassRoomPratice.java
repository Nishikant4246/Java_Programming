
public class ForLoop_ClassRoomPratice {

    public static void main(String[] args) {

        
        System.out.println("Example 01: ");

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        
        System.out.println("Example 02:");

        for (int i = 5; i >= 3; i--) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 03");

        for (int i = 1; i <= 3; i++) {
            for (int j = 4; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        // Example 04
        System.out.println("Example 04");

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 05");

        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        // Example 06
        System.out.println("Example 06");

        for (int i = 1; i <= 4; i++) {
            for (int j = 4; j >= i; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        
        System.out.println("Example 07: ");

        for (int i = 4; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println();


       
        System.out.println("Example 08: ");

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        // Example 09
        System.out.println("Example 09");

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j += 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        // Example 10
        System.out.println("Example 10");

        for (int i = 1; i <= 3; i++) {
            for (int j = 8; j >= 2; j -= 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        // Example 11
        System.out.println("Example 11");

        for (int i = 9; i >= 5; i -= 2) {
            for (int j = i; j >= 3; j -= 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        System.out.println("Example 12");

        for (int i = 2; i <= 8; i += 2) {
            for (int j = i; j <= 8; j += 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();


        System.out.println("Example 13");

        for (int i = 1; i <= 4; i++) {
            for (int j = i + 1; j <= i + 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 14");

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 15: ");

        for (int i = 4; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 16: ");

        for (int i = 5; i >= 2; i--) {
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(i + j);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 17:");

        for (int i = 1; i <= 4; i++) {
            for (int j = 5; j >= i + 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 18");

        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 19");

        for (int i = 6; i >= 4; i--) {
            for (int j = i; j >= i - 4; j -= 2) {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Example 20");

        for (int i = 1; i <= 4; i++) {
            for (int j = i; j <= 4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

    }
}
