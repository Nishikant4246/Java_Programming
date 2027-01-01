import java.util.Scanner;

public class ConversionProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length in centimetres: ");
        double cm = sc.nextDouble();

        double meter = cm / 100;
        double kilometer = cm / 100000;

        System.out.println("Length in meters = " + meter);
        System.out.println("Length in kilometers = " + kilometer);

        sc.close();
    }
}