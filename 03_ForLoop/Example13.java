public class Example13 {
	public static void main(String[] args) {
		int x = 1;
int y = 1;

while (x < 3) {
    y = 1;
    while (y < 4) {
        System.out.println(x);
        y = y + 1;
    }
    x = x + 1;
}

	}
}