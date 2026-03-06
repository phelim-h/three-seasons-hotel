package tables;/*
 * @author: Phelim Hannon
 * @file: roomType.java
 * Date: 2025-05-23
 * 
 * Creates an object for the roomType table on the threeseasons database. 
 * Table primarily serves as a holder for a foreign key used in the room table.
 */

import java.sql.*;

public class RoomType 
{
	private int iTypeRef;
	private String szType;
	private int iOccupancy;
	
	private String sql;
	
	private Session dbSession ;
	private Statement sqlStatement = null;
	private ResultSet resultSet = null;
	
	/*
	 * ======================
	 * Constructors
	 * ======================
	 */
	
	public RoomType()
	{
		reset();
		
		this.dbSession = new Session() ;
		dbSession.connect();
		if ( dbSession.isConnected() == false )
		{
			System.err.println( this.getClass().getName() + ":: failed to connect to DB for table." ) ;
		}
		return ;
	}
	
	/*
	 * ======================
	 * Setters
	 * ======================
	 */
	
	protected void reset()
	{
		clearAttributes();

		this.sql = null;
		this.sqlStatement = null;
		this.resultSet = null;
	}

	protected void clearAttributes()
	{
		this.setTypeRef(0);
		this.setType(null);
		this.setOccupancy(0);
	}
	
	public void setTypeRef(int ref)
	{
		this.iTypeRef = ref;
	}
	
	public void setType(String type)
	{
		this.szType = type;
	}
	
	public void setOccupancy(int occ)
	{
		this.iOccupancy = occ;
	}
	
	/*
	 * ======================
	 * Getters
	 * ======================
	 */
	
	// Object getters
	
	public int getTypeRef()
	{
		return (this.iTypeRef);
	}
	
	public String getType()
	{
		return (this.szType);
	}
	
	public int getOccupancy()
	{
		return (this.iOccupancy);
	}
	
	// Returns a ResultSet that can be dissected by the function calling returnRecord().
		// Primarily will be used outside of the class
	public ResultSet returnTypeRecord(int Ref)
	{
		
		try
		{
			sql = "SELECT * FROM roomType "
					+ "WHERE TypeRef = " + Ref + ";";
			
			sqlStatement = dbSession.getConnection().createStatement();
			resultSet = sqlStatement.executeQuery(sql);
			
			return resultSet;
		}
		catch (SQLException se)
		{
			System.err.println(this.getClass().getName() + " :: SQL Error :: " + se);
			se.printStackTrace();
		}
		catch (Exception e)
		{
			System.err.println(this.getClass().getName() + " :: Java Error :: " + e);
			e.printStackTrace();
		}
		finally
		{
		}
		
		return null; // incase of error.
	}
	
	// Gets Table calues to set class variables
	public void collectTypeRecord(int Ref)
	{
		returnTypeRecord(Ref);
		
		try 
		{
			resultSet.next();
			
			this.iTypeRef = resultSet.getInt("TypeRef");
			this.szType = resultSet.getString("Type");
			this.iOccupancy = resultSet.getInt("Occupancy");
			
		} 
		catch (SQLException se) 
		{
			System.err.println(this.getClass().getName()  + ":: roomType.collectRecord() :: SQL Error :: " + se);
			se.printStackTrace();
		}
		catch (Exception e)
		{
			System.err.println(this.getClass().getName() + ":: roomType.collectRecord() :: Java Error :: " + e);
			e.printStackTrace();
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
	
	public void display()
	{
		System.out.println("Type Reference: " + this.getTypeRef()
							+ "\nType: " + this.getType()
							+ "\nOccupancy: " + this.getOccupancy());
	}
	
	
	/*
	 * ======================
	 * Test Rig
	 * ======================
	 */
	
	public static void main(String args[])
	{
		RoomType foo = new RoomType();
		
		foo.collectTypeRecord(3);
		foo.display();
	}
	
}
