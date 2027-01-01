import java.util.*;

public class FindThirdAngle {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("To Find the Third Angle of Triangle: ");

    	System.out.println("Enter 1st angle:");
        int A1 = sc.nextInt();

        System.out.println("Enter 2nd angle:");
        int A2 = sc.nextInt();

        int A3 = 180 - (A1 + A2);

        System.out.println("Third angle = " + A3);
    	
    	sc.close();
    }
}