/*
* Lottery.java
* @author K.Charles - 23410345
* 17/03/2025
*/

//Utilities
import java.util.Arrays;
import java.util.Random;

public class Lottery { // Class definition
	// INSTANCE VARIABLES - DATA MEMBERS
	private int [][] userTickets;  // 2D array to hold user's tickets for multiple draws [draw][numbers]
	private int [][] winningNums;  // 2D array to hold the winning numbers for each draw [draw][numbers]
	private int ticketCount;       // Tracks number of draws with tickets
	private final int maxDraws;    // Maximum allowed draws

	// CONSTRUCTOR
	public Lottery(int maxDraws) {
		// To initialize sizes of array
		this.maxDraws = maxDraws;
		this.userTickets = new int[maxDraws][6];
		this.winningNums = new int[maxDraws][6];
		this.ticketCount = 0;  // Starting without ticket
	}

	// SETTERS
	public void addTicket(int[] ticket) {
		if (ticketCount < maxDraws) {
			int[] newTicket = new int[6];
		for(int i = 0; i < 6; i++) {
			newTicket[i] = ticket[i];
		}

		// Storage
		userTickets[ticketCount] = newTicket;
		ticketCount++;  // Progression
		}
	}

	// GETTERS
	public int getTicketCount() {
		return ticketCount;
	}

	public int[] getWinningNumsForDraw(int draw) {
		return winningNums[draw];
	}

	// COMPUTE METHODS
	// Process to generate winning numbers - using nested loop validation
	public void generateWinningNums() {
		if (ticketCount == 0) return;

		int currentDraw = ticketCount - 1;
		Random rand = new Random();

		winningNums[currentDraw] = new int[6]; // To clear previous numbers

		for(int i = 0; i < 6; i++) {
			int num;
			do {
				// Generate number between 1 and 50
				num = rand.nextInt(50) + 1;
			} while(contains(winningNums[currentDraw], num));

			winningNums[currentDraw][i] = num;
		}
	}
	// Process to compare user numbers with winning numbers
	public void checkWinningTicket(int draw) {
		if (draw >= ticketCount) return;

		int matchCount = 0;
		// Compare each number in user's ticket
		for(int userNum : userTickets[draw]) {
			// Check against winning numbers
			if(contains(winningNums[draw], userNum)) {
				matchCount++;
			}
		}

		// Process to determine prize using if-else statement
		if(matchCount == 6) {
			System.out.println("Congratulations! Jackpot Winner! 1,000,000!");
		} else if (matchCount == 5) {
			System.out.println("Bravo! You won 500,000! Second Prize");
		} else if (matchCount == 4) {
			System.out.println("Kudos! You won 1,000! Third Prize");
		} else if (matchCount == 3) {
			System.out.println("Cheers! You won 25! Fourth Prize");
		} else {
			System.out.println("Ouch! No Win - Better luck next time!");
		}
	}

	// Process: Search to check if number exists in array
	private boolean contains(int[] array, int num) {
		for(int value : array) {
			if(value == num) return true;
		}
		return false;
	}

	// Process: To show all tickets and results
	public void displayTickets() {
		for(int i = 0; i < ticketCount; i++) {
			System.out.println("\nDraw " + (i+1) + ":");
			System.out.println("Your ticket numbers; " + Arrays.toString(userTickets[i]));
			System.out.println("Winning numbers: " + Arrays.toString(winningNums[i]));
			checkWinningTicket(i);
		}

	}

} // Class