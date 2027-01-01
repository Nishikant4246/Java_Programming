public class Example44{
	public static void main(String[] args) {
		int grandTotal = 0;
		int i = 1;
		while (i <= 3) {
		    int subTotal = 0;
		    int j = 1;

		    while (j <= 3) {
		        subTotal += i;
		        j++;
		    }
		    grandTotal += subTotal;
		    System.out.println("i = " + i);
		    System.out.println("j = " + j);
		    System.out.println("subTotal = " + subTotal);
		    System.out.println("grandTotal = " + grandTotal);
		    i++;
		}

	}
}