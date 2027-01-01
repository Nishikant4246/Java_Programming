public class Example02 {
	public static void main(String[] args) {
			int x = 10;
			int y = 20;
			int i = 0;

			while (i < 4) {
			    x = x + 2;
			    y = y - x;

			    System.out.print(i);
			    System.out.print(x);
			    System.out.print(y);
			    System.out.println();

			    i++;
			}

			System.out.println(x);
			System.out.println(y);

	}
}