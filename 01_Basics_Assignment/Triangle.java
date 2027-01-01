import java.util.*;

public class Triangle {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Area, Perimeter of Triangle and Area of Equilateral Triangle : ");
		System.out.println("Program will take 3 input: ");

		double side1 = sc.nextDouble();
		double ht  = sc.nextDouble();
		double side2 = sc.nextDouble();

		double area = (1.0/2 * (side1 * ht));
		double peri = side1 + side2 + ht;

		double equiArea = (Math.sqrt(3)/ 4 ) * Math.pow(side1, 2);

		System.out.println("Area of Triangle: " + area);
		System.out.println("Perimeter of Trinagle as first base:" + peri);
		System.out.println("Area of Equilateral Triangle: " + equiArea); 

		sc.close();


	}
}