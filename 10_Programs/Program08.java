import java.util.*;
class Program08{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Print all ASCII characters with their values");
          int cnt = 0;
		 for(int i = 0; i< 256; i++){
		 	 System.out.println(cnt + ": "+ ((char)(i))  + " ");
		 	 cnt++;
		 }
		sc.close();
	}
}