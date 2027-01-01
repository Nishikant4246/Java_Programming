public class Example06{
	public static void main(String[] args) {
		int h = 7;
		int k = 3;

		h = h % k;

		System.out.println(h);

		int i = 0;

		while (i < 4) {
		    k = k + h;
		    h = k - h;

		    System.out.print(i + " ");
		    System.out.print(h + " ");
		    System.out.print(k);
		    System.out.println();

		    i++;
		}

		System.out.println(h);
		System.out.println(k);

	}
}