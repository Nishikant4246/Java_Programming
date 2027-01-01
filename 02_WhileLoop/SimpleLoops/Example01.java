public class Example01 {
	public static void main(String[] args) {
			int a = 3;
			int b = 1;
			int i = 0;

			while (i < 3) {
			    a = a + b;
			    b = b * 2;

			    System.out.print(i);
			    System.out.print(a);
			    System.out.print(b);
			    System.out.println();

			    i++;
			}

			System.out.println(a);

	}
}