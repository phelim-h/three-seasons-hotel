/**
 * @author: Phelim Hannon
 * @file: ThreeSeasonsInterface.java
 * Interface for User interaction with the classes linking to the DB.
 * Verification and Validation happen here before being passed back to classes
 * Menu based Interaction.
 * @bugs: If the input is correct, the program will function if it is not is will just throw an error.
 * 
 *
 */

import tables.Booking;
import tables.Customer;

import java.util.Scanner;
import java.sql.Date;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ThreeSeasonsInterface 
{
	private BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
	private String choice;
	private boolean validChoice;
	private boolean systemLive = true; // system will exit once this is returned as false.

	public ThreeSeasonsInterface() throws IOException
	{
		while(systemLive)
		{
			systemLive = displayMainMenu();
		}
	}


	// The whole interface lives is called by the Main Menu. 
	public boolean displayMainMenu() throws IOException
	{
		boolean isLive = true;

		System.out.println("\nThree Seasons Hotel Interface"
				+ "\n=============================");
		System.out.println("C: Manage Customers"
				+ "\nB: Manage Bookings"
				+ "\nR: View Rooms"
				+ "\nM: Other"
				+ "\nQ: Quit");
		System.out.print("\n->");


		do
		{
			choice = input.readLine().toUpperCase();
			switch(choice)
			{
			case("C"):
				customerMenu();
			validChoice = true;
			break;
			case("B"):
				bookingMenu();
			validChoice = true;
			break;
			case("R"):
				// Calls the Rooms menu
				validChoice = true;
			break;
			case("M"):
				// Call the Other Menu
				validChoice = true;
			break;
			case("Q"):
				validChoice = true;
			isLive = false; // Quits the System
			break;
			default:
				System.out.print("\nChoose a Valid Option ->");
				validChoice = false;
				break;
			}
		}
		while (validChoice == false);

		return isLive; // Stays in the System
	}

	/*
	 * ============
	 * Customer Menu & Related functions
	 * ============
	 */

	public void customerMenu() throws IOException
	{
		boolean isAct = true; // Serves the loop to stay within this sub menu

		while (isAct == true)
		{
			System.out.println("\nManage Customers"
					+ "\n=============================");
			System.out.println("\nS: Show Customer"
					+ "\nC: Create New Customer"
					+ "\nD: Delete Customer"
					+ "\nR: Return to Main Menu");
			System.out.print("\n->");


			choice = input.readLine().toUpperCase();
			switch(choice)
			{
			case("S"):
				showCustomer();
			break;
			case("C"):

				createCustomer();

			break;
			case("D"):
				// Call the Delete Customer Method

				break;
			case("R"):
				isAct = false;
			break;
			default:
				System.out.print("\nChoose a Valid Option ->");
				validChoice = false;
				break;
			}
		}

		return;

	}

	protected void showCustomer() throws IOException
	{
		String name;
		Customer customer = new Customer();

		System.out.print("\nEnter a name to search for: ");
		name = input.readLine();

		customer.collectRecord(name);
		customer.display();
	}

	protected Customer createCustomer() throws IOException
	{
		Customer cust = new Customer();
		boolean bRC = false;

		String fName;
		String sName;
		String Title;
		String DoB;
		String Telephone;
		String Email;

		System.out.print("\nCustomer First Name: ");
		fName = input.readLine();
		System.out.print("\nCustomer Last Name: ");
		sName = input.readLine();
		System.out.print("\nCustomer Title: ");
		Title = input.readLine();
		System.out.print("\nCustomer Date of Birth (DD-MM-YYYY): ");
		DoB = formatDate(input.readLine());
		System.out.print("\nCustomer Phone Number: ");
		Telephone = input.readLine();
		System.out.print("\nCustomer Email: ");
		Email = input.readLine();


		bRC = cust.add(sName, fName, Title, Date.valueOf(DoB), Telephone, Email);

		if (bRC == false)
		{
			System.out.println("Customer Creation Failed.");
			return null;
		}

		return cust;
	}




	/*
	 * ============
	 * Booking Menu & Related functions
	 * ============
	 */

	public void bookingMenu() throws IOException
	{
		boolean isAct = true; // Serves the loop to stay within this sub menu

		while (isAct == true)
		{
			System.out.println("\nManage Bookings"
					+ "\n=============================");
			System.out.println("\nS: Show Booking(s) (WIP)"
					+ "\nC: Create a Booking"
					+ "\nD: Delete a Booking (WIP)"
					+ "\nR: Return to Main Menu ");
			System.out.print("\n->");


			choice = input.readLine().toUpperCase();
			switch(choice)
			{
			case("S"):
				// Show Bookings
				break;
			case("C"):
				makeBooking();
			break;
			case("D"):
				// Delete a booking
				break;
			case("R"):
				isAct = false;
			break;
			default:
				System.out.print("\nChoose a Valid Option ->");
				validChoice = false;
				break;
			}
		}

		return;
	}

	protected void makeBooking() throws IOException
	{
		Scanner iIn = new Scanner(System.in);
		Customer c = new Customer(); 	// Handles Customer info
		Booking b = new Booking(); 		// Handles booking info
		int[] validRooms;
		long cost;

		String in;
		String sName;

		int iDRoom;

		boolean bRC = false;		// For wider inputs.
		boolean isValid = false; 	// For getting if the choice should be accepted

		System.out.println("\n Create a booking"
				+ "\n=============================");

		// Gets a valid customerID to use.
		System.out.println("Existing Customer (Y/N)? ");

		while (isValid == false)
		{
			in = input.readLine().toUpperCase();
			switch (in.charAt(0))
			{
			case ('Y'):
				System.out.println("Customer Surname: ");
			sName = input.readLine();
			bRC = c.getBySurname(sName);
			c.collectRecord(c.getCustomerId());

			if (bRC == false)
			{
				System.out.println("Did not find \"" + sName + "\", try again or create a new customer. ");
				isValid = false;
			}

			isValid = true;
			break;
			case ('N'):
				c = createCustomer();

			isValid = true;
			break;
			default:
				System.out.println("Please enter Y/N (Yes / No).");
				break;
			}
		}

		// Booking Details


		System.out.print("Potential Booking Start Date (DD-MM-YYYY): ");
		in = formatDate(input.readLine());
		b.setStartDate(Date.valueOf(in));

		System.out.print("Potential Booking End Date (DD-MM-YYYY): ");
		in = formatDate(input.readLine());

		if (in != null)
		{
			b.setEndDate(Date.valueOf(in));
		}


		validRooms = b.showAvailableRooms(b.getStartDate(), b.getEndDate());

		System.out.println("Number Valid Rooms: " + validRooms.length);

		System.out.print("\nWhat room does the customer want? ");
		iDRoom = iIn.nextInt();

		// Calculates the cost and makes sure it is paid.
		cost = b.generateBill(iDRoom);
		System.out.println("Total Due: " + cost);
		System.out.print("\nPaid (Y/N) ? ");

		isValid = false;

		while (isValid == false)
		{
			in = input.readLine().toUpperCase();
			switch (in.charAt(0))
			{
			case ('Y'):
				bRC = true;
			isValid = true;
			break;
			case ('N'):
				bRC = false;
			isValid = true;
			break;
			default:
				System.out.println("Please enter Y/N (Yes / No).");
				break;
			}
		}

		if ( bRC == false )
		{
			System.out.println("Booking Cancelled.");
			return;
		}

		// Makes booking.
		bRC = b.makeBooking(c.getCustomerId(), b.getStartDate(), b.getEndDate(), iDRoom, validRooms);

		if ( bRC == false )
		{
			System.out.println("Failed to make booking.");
			return;
		}

		return;
	}


	/*
	 * ============
	 * Validation / Verification / Sanitisation Methods
	 * ============
	 */

	// Sets date to YYYY-MM-DD
	protected String formatDate(String date)
	{
		String[] splitList;
		String returnDate;

		splitList = date.split("-");

		try
		{
			// Format Check
			if (  	(splitList.length != 3) && (splitList[3].length() != 4)  				// Checks the length of YYYY
					&& ( (3 > splitList[2].length()) && (splitList[2].length() > 0 )) 	// Checks the length of MM
					&& (3 > splitList[1].length()) && (splitList[1].length() > 0))	// Checks the length of DD

			{
				return null;
			}
			else
			{
				returnDate = splitList[2] + "-" + splitList[1] + "-" + splitList[0];

				return returnDate;
			}

		}
		catch (Exception e)
		{
			return null;
		}
	}

	/*
	 * ============
	 * Running Program
	 * ============
	 */

	public static void main(String args[]) throws IOException
	{
		new ThreeSeasonsInterface();

	}
}
