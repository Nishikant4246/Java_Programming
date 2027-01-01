public class Example14{
	public static void main(String[] args) {
		
int k = 1;
int j = 1;

while (k < 5) {
    j = 1;
    while (j < 3) {
        System.out.print(k + j);
        j = j + 1;
    }
    k = k + 1;
    System.out.println();
}

	}
}