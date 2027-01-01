import java.util.*;
public class Circle{
	public static void main(String[] args) {

		Scanner sc = new Scanner (System.in);
		System.out.println("Hey Buddy! To Calculate the Area, Circumference & Diameter Enter the Radius:  ");
        
        double r = sc.nextDouble();

        double area = 3.14 * r * r;
        double circumference = 2 * 3.14 * r;
        double diameter = 2 * r;

        System.out.println("Area: " + area);
        System.out.println("circumference:" + circumference);
        System.out.println("diameter: " + diameter);
        sc.close();
	}
}