/*
* LotteryApp.java
* @author K.Charles - 23410345
* 17/03/2025
*/

//Utilities
import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class LotteryApp {                   // Class definition
	public static void main (String[] args) {

		// DECLARATION OF VARIABLES
		int numDraws;			// number of draws
		int mychoice;			// Menu option
		int[] ticket; 			// for ticket storage

		//DECLARE AND CREATE OBJECTS
		Scanner scanner = new Scanner(System.in);
		scanner = new Scanner(System.in);
		System.out.print("How many draws of the lottery do you want to run? ");
		numDraws = scanner.nextInt();
		Lottery lottery = new Lottery(numDraws);

		// INPUT/PROCESS/OUTPUT LOOP FOR USER'S INTERACTION
		do {
			// DISPLAY MENU
			System.out.println("\n---LOTTERY APPLICATION---");
			System.out.println("1 = Buy a Lottery Ticket");
			System.out.println("2 = Generate Winning Numbers");
			System.out.println("3 = Check Results");
			System.out.println("4 = View Previous Lottery Entries");
			System.out.println("5 = Exit Application");
			System.out.print(" -- Enter Your Choice: ");

			mychoice = scanner.nextInt(); // For user's choice input

 			// PROCESS FOR LOTTERY TICKET PURCHASE
            switch(mychoice) {
				case 1:
					// Validate number of draws
					if(lottery.getTicketCount() >= numDraws) {
						System.out.println("Maximum number of draws reached!");
						break;

					}
					// Purchase a Lottery Ticket
					ticket = new int[6];
						System.out.println("Enter 6 unique numbers (1 to 50)");

						// Loop for user' number input
						for(int i = 0; i < 6; ) {
							System.out.print("Number " + (i+1) + ": ");
							int num = scanner.nextInt();
						//IF statement to valdate user's input
						if(num < 1 || num > 50) {
							System.out.println("Invalid! Numbers must be between 1 and 50. Please try again!");
							continue;
						}

                        // IF Statements to prevent duplicate
                        if(contains(ticket, num)) {
                            System.out.println("Duplicate! Duplicate numbers are not allowed. Please try again!");
                            continue;
                        }

                        ticket[i] = num;
                        i++;  // Only increment on valid input
                    }
                    lottery.addTicket(ticket);
                    System.out.println("Ticket saved!");
                    break;

                case 2:
                    // PROCESS: GENERATING THE WINNING NUMBERS
				    if(lottery.getTicketCount() > 0) {
				   		int currentDraw = lottery.getTicketCount() - 1;
				    	if(lottery.getWinningNumsForDraw(currentDraw)[0] != 0) {
				     		System.out.println("Numbers already generated!");
				    } else {
				    	lottery.generateWinningNums();
				   			 System.out.println("Winning numbers: "
				                 + Arrays.toString(lottery.getWinningNumsForDraw(currentDraw)));
				         }
				     } else {
				    	 System.out.println("Error: Buy a lottery ticket first!");
				     }
				     break;


                case 3:  // PROCESS TO CHECK IF THE USER HAS WON
                    System.out.println("Checking your tickets against the winning numbers...");
                    lottery.displayTickets();
                    break;

                case 4: // OUTPUT - VIEW PREVIOUS LOTTERY ENTRIES
                    System.out.println("\n=== Previous lottery entries ===");
                    lottery.displayTickets();
                    break;

                case 5: // EXIT APPLICATION
                    System.out.println("Thank you for using the Lottery Application. Goodbye!");
                    break;

                default: // Error
                    System.out.println("Invalid option! Please enter a valid option.");
            }
        } while(mychoice != 5);


    }

    // Check if an array contains a number
    private static boolean contains(int[] array, int num) {
        for(int value : array) {
            if(value == num) return true;
        }
        return false;
    }


} // Class