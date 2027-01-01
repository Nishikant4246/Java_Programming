import java.util.*;
public class ArithmaticOperationss{
	public static void main (String args[]){

	    Scanner sc = new Scanner (System.in);
	    System.out.println(" Program will take 6 different inputs: ");
	       int a = sc.nextInt();
	       int b = sc.nextInt();
	       float c = sc.nextFloat();
	       float d = sc.nextFloat();

	       long e = sc.nextLong();
	       long f = sc.nextLong();


	       System.out.println(" Arithmatic Opearations ANS: ");

	       System.out.println( "add:" + " "+ (a + b));
	       System.out.println( "Sub:" + " "+ (c - d));
	       System.out.println( "Mul:" + " "+ (e * f));
	       System.out.println( "Div:" + " "+ (e / f));
	       System.out.println( "Mod:" + " "+ (c % d));
	    sc.close();
	}
}