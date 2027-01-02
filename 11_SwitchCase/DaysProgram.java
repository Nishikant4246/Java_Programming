import java.util.Scanner;

public class DaysProgram{
  

    public static void main(String[] args) {
  			int dayNum;
  			Scanner scanner=new Scanner(System.in);
  			System.out.println("Enter Day Num");
  			dayNum=scanner.nextInt();

  			switch (dayNum) {
  				
  				case 1 :
  				{
  				System.out.println("SUNDAY"); 
  				break;
  				}
  				case 2 :
  				System.out.println("MONDAY");break;
  				case 3 :
  				System.out.println("TUEDAY");break;
  				case 4 :
  				System.out.println("WEDDAY");break;
  				case 5 :
  				System.out.println("THRDAY");break;
  				case 6 :
  				System.out.println("FRIDAY");break;
  				case 7 :
  				System.out.println("SATDAY");break;

          default : 
          System.out.print("You Entered Wrong Input Buddy try 1-7");


  			}
  


    }

}