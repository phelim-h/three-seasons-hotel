package tables; /**
 * @author: Phelim Hannon
 * @file: Booking.java
 * This is the object which encapsulates all access to the DB-table booking.
 * Connection to the DB is taken care of via Session.java.
 * This will allow you to create, modify, delete and scan bookings
 * @bugs: note the use of resultSet.next() to advance to the correct result
 * 			as the JDBC driver does not appear to support TYPE_FORWARD_ONLY.
 * @link: http://www.tutorialspoint.com/jdbc/jdbc-db-connections.htm
 *
 */
import java.sql.*;

public class Booking 
{
	private int iBookingID;
	private Date startDate;
	private Date endDate;
	private int iCustomerID; // foreign Key in table

	// Database interaction materials
	private String sql ;
	private String sz ;

	private Statement sqlStatement ; 
	private ResultSet resultSet ;

	private Session dbSession ;
	private int iNumRows;

	/*
	 * ======================
	 * Constructor
	 * ======================
	 */

	public Booking()
	{
		reset();
		this.dbSession = new Session() ;
		dbSession.connect();
		if(dbSession.isConnected() == false)
		{
			System.err.println( this.getClass().getName() + ":: failed to connect to DB for table." ) ;
		}
		countRows();
	}

	/*
	 * ======================
	 * Setters
	 * ======================
	 */

	// Protected Resetters
	protected void reset()
	{
		clearAttributes();
		sql = null;
		sz = null;
		sqlStatement = null;
		resultSet = null;
	}

	protected void clearAttributes()
	{
		setBookingID(0);
		setStartDate(new Date(0));
		setEndDate(new Date(0));
		setCustomerID(0);

	}

	//Class Setters
	public void setBookingID(int id)
	{
		this.iBookingID = id;
	}

	public void setStartDate(Date date)
	{
		this.startDate = date;
	}

	public void setEndDate(Date date)
	{
		this.endDate = date;
	}

	public void setCustomerID(int id)
	{
		this.iCustomerID = id;
	}


	public int countRows()
	{
		try
		{
			System.err.println( this.getClass().getName()+ ":: countRows:: DB connected := " + dbSession.isConnected() ) ;

			sql = "SELECT count(*) AS rowCount FROM booking;" ;

			sqlStatement = dbSession.getConnection().createStatement() ;
			resultSet = sqlStatement.executeQuery( sql ) ;
			resultSet.next() ;

			iNumRows = resultSet.getInt( "rowCount" ) ;

			resultSet.close() ;
		}
		catch( SQLException se )
		{
			System.err.println( this.getClass().getName() + ":: SQL error:: " + se ) ;
			se.printStackTrace() ;
		}
		catch ( Exception e )
		{
			System.err.println( this.getClass().getName() + ":: Error:: " + e ) ;
			e.printStackTrace() ;
		}
		finally
		{
		}

		return ( this.iNumRows ) ;
	}

	// Database setters

	// Adds a booking in - validation of the booking comes from the front end.
	public boolean makeBooking(int CustomerID,  Date Start, Date End, int desiredRoom, int[]validRooms)
	{

		boolean bRC = false;
		// int[] validRooms = checkAvailableRoom(Start, End);
		BookingAssign ba = new BookingAssign();


		// Validate the desiredRoom is a memeber of validRooms

		System.out.println("Valid Rooms length: " + validRooms.length);

		for (int i = 0; i < validRooms.length; i++)
		{
			if (desiredRoom == validRooms[i])
			{
				setStartDate(Start);
				setEndDate(End);
				setCustomerID(CustomerID);
			}
		} 



		try 
		{
			sql = "INSERT INTO booking "
					+ "(StartDate, "
					+ "EndDate, "
					+ "CustomerID) "
					+ "VALUES ("
					+ "\'" + this.getStartDate() + "\', "
					+ "\'" + this.getEndDate() + "\', "
					+ this.getCustomerId() + ");";


			sqlStatement = dbSession.getConnection().createStatement();
			setBookingID(sqlStatement.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS));

			bRC = ba.insert(getBookingID(), desiredRoom);

		} 
		catch( SQLException se )
		{
			System.err.println( this.getClass().getName() + ":: SQL error:: " + se ) ;
			se.printStackTrace() ;
		}
		catch ( Exception e )
		{
			System.err.println( this.getClass().getName() + ":: Error:: " + e ) ;
			e.printStackTrace() ;
		}
		finally
		{
		}



		return bRC;
	}


	/*
	 * ======================
	 * Getters
	 * ======================
	 */

	// Class Getters
	public int getBookingID()
	{
		return (this.iBookingID);
	}

	public Date getStartDate()
	{
		return this.startDate;
	}

	public Date getEndDate() 
	{
		return this.endDate;
	}

	public int getCustomerId()
	{
		return this.iCustomerID;
	}


	public int getNumRows()
	{
		return this.iNumRows;
	}

	// Database Getters

	// Displays available rooms between Start and End Dates. Returns a list of valid room numbers to choose.
	// TODO Make this show room features, if I have time.
	public int[] showAvailableRooms(Date Start, Date End)
	{	

		int[] validRooms;
		int returnedRows = 0;

		String hfFormat =  "+------+-----------------+-----------+-------+------+--------+---------+----------+--------+-----------+";
		String header =    "| Room | Room Type       | Occupancy | Floor | Cost | Shower | Jacuzzi | Sea View | Family | Honeymoon |";
		String rowFormat = "| %-4d | %-15s | %-9d | %-5d | £%-3d | %-7b | %-6b | %-8b | %-6b | %-9b |\n";

		try 
		{
			// Finds where rooms are not booked.
			// Weirdly formatted as I straight copy pasted from codio.
			sql = "SELECT\r\n"
					+ "  room.RoomNum AS rn,\r\n"
					+ "  roomType.Type AS t,\r\n"
					+ "  roomType.Occupancy AS o,\r\n"
					+ "  room.Floor AS f,\r\n"
					+ "  room.Cost AS c,\r\n"
					+ "  room.HasShower AS s,\r\n"
					+ "  room.HasJacuzzi AS j,\r\n"
					+ "  room.HasSeaView AS sv,\r\n"
					+ "  room.IsFamily AS f,\r\n"
					+ "  room.IsHoneyMoon AS hm \r\n"
					+ "FROM\r\n"
					+ "    room\r\n"
					+ "JOIN roomType ON room.TypeRef = roomType.TypeRef\r\n"
					+ "WHERE NOT EXISTS (\r\n"
					+ "    SELECT 1    \r\n"
					+ "    FROM bookingAssign AS ba\r\n"
					+ "    JOIN booking AS b ON b.BookingID = ba.BookingID\r\n"
					+ "    WHERE ba.Room = room.RoomNum\r\n"
					+ "      AND b.startDate < '" + End.toString() + "' \r\n"
					+ "      AND b.endDate > '" + Start.toString() + "' \r\n"
					+ ");";

			sqlStatement = dbSession.getConnection().createStatement();
			resultSet = sqlStatement.executeQuery(sql);

			// If there are rows returned the following will happen.
			// Cycles through to display the available rooms and ammends this to the validRooms array.
			
			/*
			if(resultSet.last() == true)
			{
				returnedRows = resultSet.getRow();
				validRooms = new int[returnedRows];
				resultSet.beforeFirst();

				System.out.println("Free Rooms: ");

				for (int i = 0; i < returnedRows; i++)
				{
					resultSet.next();
					System.out.println(resultSet.getInt("RoomNum"));
					validRooms[i] = resultSet.getInt("RoomNum");

				}

				return validRooms; // 
			}
			 */

			if(resultSet.last() == true)
			{
				returnedRows = resultSet.getRow();
				validRooms = new int[returnedRows];
				resultSet.beforeFirst();

				System.out.println(hfFormat + "\n"
						+ header + "\n"
						+ hfFormat);


				for (int i = 0; i < returnedRows; i++)
				{
					resultSet.next(); // Iterate
					
					validRooms[i] = resultSet.getInt("rn");
					
					System.out.printf(rowFormat, 
							resultSet.getInt("rn"),
							resultSet.getString("t"),
							resultSet.getInt("o"),
							resultSet.getInt("f"),
							resultSet.getInt("c"),
							resultSet.getBoolean("s"),
							resultSet.getBoolean("j"),
							resultSet.getBoolean("sv"),
							resultSet.getBoolean("f"),
							resultSet.getBoolean("hm"));
				}
				
				System.out.println(hfFormat + "\n");
				
				return validRooms;
			}
		} 
		catch (SQLException se) 
		{
			System.out.println("Booking.showAvailableRooms()");
			se.printStackTrace();
		}
		catch (Exception e)
		{
			System.out.println("Booking.showAvailableRooms()");
			e.printStackTrace();
		}

		return null;
	}

	// Doesn't produce a display
	public int[] checkAvailableRoom(Date Start, Date End)
	{
		int[] validRooms;
		int returnedRows = 0;

		try 
		{
			// Finds where rooms are not booked.
			sql = "SELECT\r\n"
					+ "  room.RoomNum\r\n"
					+ "FROM\r\n"
					+ "    room\r\n"
					+ "WHERE NOT EXISTS (\r\n"
					+ "    SELECT 1\r\n"
					+ "    FROM bookingAssign AS ba\r\n"
					+ "    JOIN booking AS b ON b.BookingID = ba.BookingID\r\n"
					+ "    WHERE ba.Room = room.RoomNum\r\n"
					+ "      AND b.startDate < '"+ End.toString() + "' \r\n"
					+ "      AND b.endDate > '"+ Start.toString() + "' \r\n"
					+ ");";

			sqlStatement = dbSession.getConnection().createStatement();
			resultSet = sqlStatement.executeQuery(sql);

			// If there are rows returned the following will happen.
			// Cycles through to display the available rooms and ammends this to the validRooms array.
			if(resultSet.last())
			{
				returnedRows = resultSet.getRow();
				validRooms = new int[returnedRows];
				resultSet.beforeFirst();

				System.out.println("Free Rooms: ");

				for (int i = 0; i < returnedRows; i++)
				{
					resultSet.next();
					validRooms[i] = resultSet.getInt("RoomNum");
				}

				return validRooms; // 
			}
		} 
		catch (SQLException se) 
		{
			System.out.println("Booking.checkAvailableRoom()");
			se.printStackTrace();
		}
		catch (Exception e)
		{
			System.out.println("Booking.checkAvailableRooms()");
			e.printStackTrace();
		}

		return null;
	}

	/*
	 * ======================
	 * Other Methods
	 * ======================
	 */

	public long generateBill(int DesiredRoom)
	{
		long totalCost;
		long lengthOfStay;
		Room desired = new Room();

		lengthOfStay = (getEndDate().getTime() - getStartDate().getTime()) / (86_400_000);

		desired.clearAttributes();
		desired.collectRoom(DesiredRoom);


		totalCost = desired.getCost() * lengthOfStay;

		totalCost = Math.round(totalCost * 100) / 100;


		return totalCost;
	}

	public void display()
	{
		BookingAssign ba = new BookingAssign();
		Customer c = new Customer();

		ba.collectRecord(getBookingID());
		c.collectRecord(getBookingID());

		System.out.println("Displaying Booking: " + getBookingID()
		+ "\nStart Date: " + getStartDate().toString()
		+ "\nEnd Date: " + getEndDate().toString()
		+ "\nAssignedRoom: " + ba.getRoom()
		+ "\nBooked by: " + c.getCustomerSurname());
	}

	/*
	 * ======================
	 * Test Rig
	 * ======================
	 */
	public static void main(String args[])
	{
		Booking foo = new Booking();
		String start = "2025-09-08";
		String end = "2025-09-14";

		foo.showAvailableRooms(Date.valueOf(start), Date.valueOf(end));
	}
}
