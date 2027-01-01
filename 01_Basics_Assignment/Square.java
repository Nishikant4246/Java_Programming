import java.util.*;
public class Square{
	public static void main(String[] args) {

         Scanner sc = new Scanner (System.in);
         System.out.println("Hey Buddy! To Calculate the Area, Perimeter of SQUARE Enter the Side:  ");
        
        double side = sc.nextDouble();

        double area = (side * side);
        double peri =  4 * side;
       

        System.out.println("Area: " + area);
        System.out.println("Perimeter:" + peri);
       
        sc.close();
	}
}