package tables;/*
 * @author: Phelim Hannon
 * @file: BookingAssign.java
 * 
 * Booking assign is used to return a ResultSet type that can used to determine the availability of rooms.
 */
import java.sql.*;

public class BookingAssign {

	private int iBookingID;
	private int iRoom;

	private String sql;
	private int iNumRows;

	private Session dbSession;
	private Statement sqlStatement;
	private ResultSet resultSet;




	/*
	 * ======================
	 * Constructor
	 * ======================
	 */

	public BookingAssign()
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
		sqlStatement = null;
		resultSet = null;
	}

	protected void clearAttributes()
	{
		setBookingID(0);
		setRoom(0);
	}

	// Class Setters

	public void setBookingID(int Id)
	{
		this.iBookingID = Id;
	}

	public void setRoom(int Room)
	{
		this.iRoom = Room;
	}

	/*
	 * ======================
	 * Getters
	 * ======================
	 */
	
	public int getBookingID()
	{
		return this.iBookingID;
	}

	public int getRoom()
	{
		return this.iRoom;
	}

	public int countRows()
	{
		try
		{

			sql = "SELECT count(*) AS rowCount FROM bookingAssign;" ;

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

	public void collectRecord(int BookingId)
	{

		boolean bRC;
		try 
		{
		sql = "SELECT * FROM bookingAssign"
				+ "WHERE BookingID = " + BookingId
				+ ";";

		
			sqlStatement = dbSession.getConnection().createStatement();
			resultSet = sqlStatement.executeQuery(sql);
			
			bRC = resultSet.next();
			
			if (bRC != false)
			{
				setBookingID(resultSet.getInt("BookingID"));
				setRoom(resultSet.getInt("Room"));
			}
			else
			{
				System.out.println("No matching entry in Booking Assign for " + BookingId);
			}
			
			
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
	}


	/*
	 * ======================
	 * Other Methods
	 * ======================
	 */

	public boolean insert(int bookingID, int RoomNum)
	{
		boolean bRC = false;

		setBookingID(bookingID);
		setRoom(RoomNum);

		bRC = insert();
		return bRC;
	}

	public boolean insert()
	{
		int iRC;
		boolean bRC = false;

		try
		{
			sql = "INSERT INTO bookingAssign "
					+ "VALUES ("
					+ this.iBookingID
					+ ", "
					+ this.iRoom
					+ ");";

			sqlStatement = dbSession.getConnection().createStatement();
			iRC = sqlStatement.executeUpdate(sql);

			if ( iRC == 1 )
			{
				bRC = true ;
			}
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
	 * Test Rig
	 * ======================
	 */

}
