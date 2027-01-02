import java.util.Scanner;

class FinalVariable {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int x = 3;

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        switch (num) {

            case x:
                System.out.println("Number is 3");
                break;

             case x+1:
                System.out.println("Number is 3 + 1");
                break;    

            case 5:
                System.out.println("Number is 5");
                break;

            default:
                System.out.println("Other number");
        }


        //somefinal Variables 
        final int age = 22;
        final double PI = 3.14159;
        final String name = "Nishikant";

        System.out.println("Age: " + age);
        System.out.println("PI: " + PI);
        System.out.println("Name: " + name);
    }
}