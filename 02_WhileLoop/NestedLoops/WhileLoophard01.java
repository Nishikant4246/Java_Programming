public class WhileLoophard01 {
    public static void main(String[] args) {

        int i = 1; // Once Buddy

        while (i <= 4) {

            int j = 1;

            while (j <= i + 2) {

                if ((i + j) % 3 == 0) {
                    System.out.print("A " + (i + j) + " ");
                    j += 2;
                }
                else {
                    System.out.print(i * j + " ");
                    j++;
                }
            }

            System.out.println("# ");
            i++;
        }
    }
}