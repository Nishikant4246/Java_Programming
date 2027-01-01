public class Example10{
	public static void main(String[] args) {
		int total = 0;
		int i = 1;

		while (i <= 4) {
		    total = total + i * 2;

		    System.out.print(i + " ");
		    System.out.print(total);
		    System.out.println();

		    i++;
		}

		System.out.println(total);

	}
}