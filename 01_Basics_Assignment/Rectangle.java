import java.util.*;
public class Rectangle{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("To Cal Area of Rectangle and it's Perimeter: Give 2 inpt Buddy");

		float l = sc.nextFloat();
		float w = sc.nextFloat();

		float area = l * w;
		float peri = 2*(l + w);

		System.out.println("Area: " + area);
		System.out.println("Perimeter: " + peri);       
		sc.close();
	}
}