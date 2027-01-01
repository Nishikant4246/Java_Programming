public class Example05{
	public static void main(String[] args) {
		int p = 50;
		int q = 2;
		int i = 0;

		while (i < 3) {
		    p = p / q;

		    System.out.print(i + " ");
		    System.out.print(p + " ");
		    System.out.print(q);
		    System.out.println();

		    q = q + 1;
		    i++;
		}

		System.out.println(p);
		System.out.println(q);

	}
}