package tables; /**
 * @author: Phelim Hannon
 * @file: Room.java
 * Object for the room Table on the database. 
 * Only allows for the retrieval of rooms rather than being able to add or delete rooms.
 * @link: http://www.tutorialspoint.com/jdbc/jdbc-db-connections.htm
 *
 */

import java.sql.*;

public class Room 
{

	private int iRoomNum;
	private int iTypeRef; // Links to roomType table
	private int iFloor;
	private int iCost;
	private boolean hasShower;
	private boolean hasJacuzzi;
	private boolean hasSeaView;
	private boolean isFamily;
	private boolean isHoneymoon;

	// Database materials.
	private String sql ;
	private String sz ;

	private Statement sqlStatement = null ; 
	private ResultSet resultSet = null ;

	private Session dbSession ;
	private int iNumRows;
	/*
	 * Functions:
	 * - Show Rooms.  
	 *
	 */

	/*
	 * ======================
	 * Constructors
	 * ======================
	 */
	public Room()
	{
		reset() ;
		this.dbSession = new Session() ;
		dbSession.connect();
		if ( dbSession.isConnected() == false )
		{
			System.err.println( this.getClass().getName() + ":: failed to connect to DB for table." ) ;
		}
		countRows() ;
		return ;
	}

	/*
	 * ======================
	 * Setters
	 * ======================
	 * 1. Class variables - for class instances.
	 * 2. No Setters for the content of the actual tables - rooms should not need updated.
	 */

	protected void reset()
	{
		clearAttributes();

		this.sql = null;
		this.sz = null;
		this.sqlStatement = null;
		this.resultSet = null;
	}

	protected void clearAttributes()
	{
		setRoomNum(0);
		setTypeRef(0);
		setFloor(0);
		setCost(0);
		setShower(false);
		setJacuzzi(false);
		setSeaView(false);
		setFamily(false);
		setHoneymoon(false);
	}

	public void setRoomNum(int num)
	{
		this.iRoomNum = num;
	}

	public void setTypeRef(int ref)
	{
		this.iTypeRef = ref;
	}

	public void setFloor(int loc)
	{
		this.iFloor = loc;
	}

	public void setCost(int cost)
	{
		this.iCost = cost;
	}

	public void setShower(boolean has)
	{
		this.hasSeaView = has;
	}

	public void setJacuzzi(boolean has)
	{
		this.hasJacuzzi = has;
	}

	public void setSeaView(boolean has)
	{
		this.hasSeaView = has;
	}

	public void setFamily(boolean is)
	{
		this.isFamily = is;
	}

	public void setHoneymoon(boolean is)
	{
		this.isHoneymoon = is;
	}

	/*
	 * ======================
	 * Getters
	 * ======================
	 * 1. Class variables - for class instances.
	 * 2. Getters to show the whole room.
	 */

	public int getRoomNum()
	{
		return (iRoomNum);
	}
	
	public int getTypeRef()
	{
		return (iTypeRef);
	}
	
	public int getFloor()
	{
		return (iFloor);
	}
	
	public int getCost()
	{
		return (iCost);
	}
	
	public boolean getShower()
	{
		return (hasShower);
	}
	
	public boolean getJacuzzi()
	{
		return (hasJacuzzi);
	}
	
	public boolean getSeaView()
	{
		return (hasSeaView);
	}
	
	public boolean getFamily()
	{
		return (isFamily);
	}
	
	public boolean getHoneymoon()
	{
		return (isHoneymoon);
	}
	
	/*
	 * Get from Database
	 */
	
	// Select Room - Collects the specific room and makes the object focussed on that room.
	public boolean collectRoom(int desiredRoom)
	{
		boolean bRC = false;
		
		try 
		{
			sql = "SELECT * FROM room"
					+ " WHERE RoomNum = " + desiredRoom + ";" ;
			
			sqlStatement = dbSession.getConnection().createStatement();
			resultSet = sqlStatement.executeQuery(sql);
			
			resultSet.next();

				
				setRoomNum(resultSet.getInt("RoomNum"));
				setTypeRef(resultSet.getInt("TypeRef"));
				setFloor(resultSet.getInt("Floor"));
				setCost(resultSet.getInt("Cost"));
				setShower(resultSet.getBoolean("HasShower"));
				setJacuzzi(resultSet.getBoolean("HasJacuzzi"));
				setSeaView(resultSet.getBoolean("HasSeaView"));
				setFamily(resultSet.getBoolean("IsFamily"));
				setHoneymoon(resultSet.getBoolean("IsHoneymoon"));
				
		}
		catch(SQLException se)
		{
			System.err.println(this.getClass().getName() + ":: SQL Error :: " + se);
			se.printStackTrace();
		}
		catch(Exception e)
		{
			System.err.println(this.getClass().getName() + ":: Java Error :: " + e);
			e.printStackTrace();
		}
		finally
		{	
		}
		
		return bRC;
	}
	
	// This Means the returned rooms can later be dissected if needed. - possibly not needed.
	public ResultSet returnRoom(int desiredRoom)
	{
		
		try 
		{
			sql = "SELECT * FROM room"
					+ " WHERE RoomNum = " + desiredRoom + ";" ;
			
			sqlStatement = dbSession.getConnection().createStatement();
			resultSet = sqlStatement.executeQuery(sql);
			
		}
		catch(SQLException se)
		{
			System.err.println(this.getClass().getName() + ":: SQL Error :: " + se);
			se.printStackTrace();
		}
		catch(Exception e)
		{
			System.err.println(this.getClass().getName() + ":: Java Error :: " + e);
			e.printStackTrace();
		}
		finally
		{	
		}
		
		return resultSet;
	}
	
	/*
	 * ======================
	 * Other Methods
	 * ======================
	 */

	public int countRows()
	{

		try
		{
			System.err.println( this.getClass().getName()+ ":: countRows:: DB connected := " + dbSession.isConnected() ) ;

			sql = "SELECT count(*) AS rowCount FROM room;" ;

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
	
	// TODO Display, displays the currently selected room.
	public void display()
	{
		RoomType type = new RoomType();
		
		type.collectTypeRecord(this.iTypeRef);
		
		System.out.println("Room.display()");
		System.out.println("\nRoom Num: " + getRoomNum()
							+ "\nType: " + type.getType()
							+ "\nOccupancy: " + type.getOccupancy()
							+ "\nFloor: " + getFloor()
							+ "\nCost per Night: " + getCost()
							+ "\nHas Shower: " + getShower()
							+ "\nHas Sea View: " + getSeaView()
							+ "\nHas Jacuzzi: " + getJacuzzi()
							+ "\nFamily Suite? " + getFamily()
							+ "\nHoneymoon Suite? " + getHoneymoon()
							);
	}
	
	/*
	 * ======================
	 * Test Rig
	 * ======================
	 */
	
	public static void main(String args[])
	{
		Room foo = new Room();
		
		foo.collectRoom(2);
		foo.display();
	}

}


