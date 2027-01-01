public class Example04 {
	public static void main(String[] args) {
		int m = 5;
		int n = 2;
		int i = 1;

		while (i <= 3) {
		    m = m * n;
		    n = n + i;

		    System.out.print(i + " ");
		    System.out.print(m + " ");
		    System.out.print(n);
		    System.out.println();

		    i++;
		}

		System.out.println(m);
		System.out.println(n);

	}
}