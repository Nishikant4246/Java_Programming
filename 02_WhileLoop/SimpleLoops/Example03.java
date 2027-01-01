public class Example03 {
	public static void main(String[] args) {
		int count = 1;
		int total = 0;

		while (count < 5) {
		    total += count * 3;

		    System.out.print(count + " ");
		    System.out.print(total);
		    System.out.println();

		    count++;
		}

		System.out.println(total);

	}
}