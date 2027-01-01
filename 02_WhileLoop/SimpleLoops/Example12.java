public class Example12 {
	public static void main(String[] args) {
		int x = 100;
		int count = 0;

		while (x > 10) {
		    x = x / 2;
		    count = count + 1;

		    System.out.print(x + " ");
		    System.out.print(count);
		    System.out.println();
		}

		System.out.println(x);
		System.out.println(count);

	}
}