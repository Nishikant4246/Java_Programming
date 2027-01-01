public class Example26{
	public static void main(String[] args) {
		int sum = 0;
		int i = 0;

		while (i < 3) {
		    int j = 2;

		    while (j > 0) {
		        sum += i + j;
		        j--;
		    }
		    System.out.println("i = " + i);
		    System.out.println("sum = " + sum);

		    i++;
		}

	}
}