import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
class MonthsProgram{
	public static void main(String[] args) {

		    Scanner sc = new Scanner(System.in);
			    LocalDateTime now = LocalDateTime.now();
				DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
				System.out.println("Current Date & Time: " + now.format(format));
				System.out.println("Enter the Val 1-12 for Getting 2027 info about Months ands Holidays Boss");

 
				int num = sc.nextInt();
				switch(num){
					case 1: 
					        System.out.println("1st Month of Year 0f 2027 Buddy: January");
			                System.out.println("Total Days: 31");
			                System.out.println("Important Days (Maharashtra): 14 Jan - Makar Sankranti, 26 Jan - Republic Day");
			                break;

			        case 2: 
			                System.out.println("2nd Month of Year Buddy: February");
						    System.out.println("Total Days: 28");
			                System.out.println("Important Days (Maharashtra): 19 Feb - Chhatrapati Shivaji Maharaj Jayanti");
			                break;  

			        case 3:
		                   System.out.println("3rd Month of Yr: March 2027");
		                     System.out.println("Total Days: 31");
		                    System.out.println("Important Days (Maharashtra): 6 Mar - Maha Shivratri, 10 Mar - Ramzan Id, 22 Mar - Holi, 26 Mar - Good Friday");
		                      break;
		            case 4:
		                  System.out.println("4th Month of yr: April 2027");
		                  System.out.println("Total Days: 30");
		                  System.out.println("Important Days (Maharashtra): 7 Apr - Gudi Padwa, 14 Apr - Dr. Babasaheb Ambedkar Jayanti, 15 Apr - Ram Navami, 19 Apr - Mahavir Jayanti");
		                    break;
		            case 5:
		                System.out.println("5th Month yr: May 2027");
		                System.out.println("Total Days: 31");
		                System.out.println("Important Days (Maharashtra): 1 May - Maharashtra Day, 17 May - Bakri Id, 20 May - Buddha Purnima");
		                break;
		            case 6:
		                System.out.println("6th Month yr: June 2027");
		                System.out.println("Total Days: 30");
		                System.out.println("Important Days (Maharashtra): 16 Jun - Muharram");
		                break;
		            case 7:
			                System.out.println("7th Month yr: July 2027");
			                System.out.println("Total Days: 31");
			                System.out.println("Important Days (Maharashtra): 14 Jul - Ashadhi Ekadashi, 18 Jul - Guru Purnima");
			                break;
		            case 8:
			                System.out.println("8 th Month yr: August 2027");
			                System.out.println("Total Days: 31");
			                System.out.println("Important Days (Maharashtra): 15 Aug - Independence Day & Parsi New Year");
			                break;
		            case 9:
			                System.out.println("9th Month: September 2027");
			                 System.out.println("Total Days: 30");
			                System.out.println("Important Days (Maharashtra): 4 Sep - Ganesh Chaturthi");
			                break;
		            case 10:
		                    System.out.println("10th Month of yr: October 2027");
		                   System.out.println("Total Days: 31");
		                    System.out.println("Important Days (Maharashtra): 2 Oct - Gandhi Jayanti, 9 Oct - Dasara, 29-31 Oct - Diwali & Bhaubeej");
		                  break;
		            case 11:
		                    System.out.println(" 11 th Month of yr: November 2027");
		                    System.out.println("Total Days: 30");
		                   System.out.println("Important Days (Maharashtra): 14 Nov - Guru Nanak Jayanti");
		                    break;
		            case 12:
			                System.out.println("12 th Month of year buddy: December 2027");
			                System.out.println("Total Days: 31");
			                System.out.println("Important Days (Maharashtra): 25 Dec - Christmas Day");
			                break;
		            default:
		                  System.out.println("Wrong Val! Please enter a number between 1 and 12.");
		        }

			            sc.close();                

				}

			


	}
