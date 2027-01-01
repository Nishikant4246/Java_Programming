public class Example07{
	public static void main(String[] args) {
			int result = 0;
			int i = 1;

			while (i <= 3) {
			    result = result + (i * i);

			    System.out.print(i + " ");
			    System.out.print(result);
			    System.out.println();

			    i++;
			}

			System.out.println(result);

	}
}