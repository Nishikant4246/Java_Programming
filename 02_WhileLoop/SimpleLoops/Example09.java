public class Example09{
	public static void main(String[] args) {
		int value = 1;
		int step = 5;
{
		while (value < 20) {
		    value = value + step;
		    step = step - 1;

		    System.out.print(value + " ");
		    System.out.print(step);
		    System.out.println();

		     if (value >= 16) {
                break; 
            }
		}

		System.out.println(value);
		System.out.println(step);

        
    }
	}
}