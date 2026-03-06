package tables; /**
 * @file: Customer.java
 * This is the object which encapsulates all access to the DB-table customer.
 * Connection to the DB is taken care of via Session.java.
 * This will allow you to create new customers and scan for existing ones.
 * @author: Amritpal 
 * @bugs: note the use of resultSet.next() to advance to the correct result
 * 			as the JDBC driver does not appear to support TYPE_FORWARD_ONLY.
 * 		I did not make use of prepared-statements which are quicker
 * 		than the dynamically built ones for fetching by passed parameters.
 * 		Not able to get the CustomerID after creation of the customer record.
 * @link: http://www.tutorialspoint.com/jdbc/jdbc-db-connections.htm
 *
 */

/*
 * TODO getBySurname() Function does not return correct ID - getGeneratedKeys Method.
 * TODO Update methods for 
 */
import java.sql.* ;
import java.time.LocalDate;
public class Customer
{
	// ----------------------------------------------------------------------
	// Class variables
	// ----------------------------------------------------------------------
	// fields in db-table.
	private int iCustomerId ;
	private String szSurname ;
	private String szFirstName ;
	private String szTitle;
	private Date DOB;
	private String szTelephone;
	private String szEmail;

	private int iNumRows ;

	// DB materials.
	private String sql ;
	private String sz ;

	private Statement sqlStatement = null ; 
	private ResultSet resultSet = null ;

	private Session dbSession ;

	// ----------------------------------------------------------------------
	// Constructor
	// ----------------------------------------------------------------------
	public Customer()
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

	// ----------------------------------------------------------------------
	// Setters
	// ----------------------------------------------------------------------
	protected void reset()
	{
		clearAttributes() ;
		
		iNumRows = -1 ;		// to spot the difference between empty table & no methods run.
		sz = null ;
		sql = null ;
		sqlStatement = null ;
		resultSet = null ;
		return ;			
	}

	protected void clearAttributes()
	{
		iCustomerId = 0 ;
		szSurname = null ;
		szFirstName = null ;
		szTitle = null ;
		DOB = new Date( 0 ) ;
		szEmail = null ;
		szTelephone = null;
		return ;
	}

	private void clearId()
	{
		this.iCustomerId = 0 ;
	}
	
	public void setCustomerID(int ID)
	{
		if (ID != 0)
		{
			this.iCustomerId = ID;
		}
		return;
	}
	
	public void setSurname(String szName)
	{
		if (szName.isEmpty() == false)
		{
			this.szSurname = szName;
		}
		return;
	}
	
	public void setFirstName(String szName)
	{
		if (szName.isEmpty() == false)
		{
			this.szFirstName = szName;
		}
		return;
	}
	
	public void setTitle(String szTitle)
	{
		if (szTitle.isEmpty() == false)
		{
			this.szTitle = szTitle;
		}
		return;
	}

	public void setDOB( Date date)
	{
		DOB = date;
		return;
	}
	
	public void setEmail(String email)
	{
		if(email.isEmpty() == false)
		{
			this.szEmail = email;
		}
		return;
	}
	
	public void setTelephone( String szTel )
	{
		if ( szTel.isEmpty() == false )
		{
			this.szTelephone = szTel ;
		}
		return ;
	}
	
	public boolean add( String szLast , String szFirst , String szTitle, Date date, String szTelephone, String szEmail )
	{
		boolean bRC = false ;
		clearAttributes() ;
		// should really have access methods to set each variable, but don't have time to create them.
		
		setSurname(szLast);
		setFirstName(szFirst);
		setTitle(szTitle);
		setDOB(date);
		setTelephone(szTelephone);
		setEmail(szEmail);
		
		bRC = this.add() ;
		return ( bRC ) ;
	}
	
	public boolean add()
	{
		boolean bRC = false ;
		int iRC ;
		try
		{
			System.err.println( this.getClass().getName() + ":: DB connected := " + dbSession.isConnected() ) ;

			sql = "INSERT INTO customer ( "
					+ " Surname"
					+ ", FirstName"
					+ ", Title"
					+ ", DOB"
					+ ", Telephone"
					+ ", Email"
					+ " ) "
					+ " VALUES( "
					+ "\"" + this.szSurname  + "\""
					+ ", \"" + this.szFirstName + "\""
					+ ", \"" + this.szTitle + "\""
					+ ", \"" + this.DOB + "\""
					+ ", \"" + this.szTelephone + "\""
					+ ", \"" + this.szEmail + "\""
					+ " ) ; " ;
			
			System.out.println(sql);
			sqlStatement = dbSession.getConnection().createStatement() ;
			iRC = sqlStatement.executeUpdate( sql ) ;
			
			System.out.println("Records Inserted:: " + iRC);
			
			// iRC will hold how many records were updated or inserted.  zero is bad in this case.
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
		
		countRows() ;	// update how many records we have.
		return ( bRC ) ;
	}
	
	// must already have found the record before trying to delete it.
	public boolean delete()
	{
		boolean bRC = false ;
		int iRC ;
		try
		{
			System.err.println( this.getClass().getName() + ":: DB connected := " + dbSession.isConnected() ) ;
			
			sql = "DELETE FROM customer " 
					+ " WHERE"
					+ " CustomerId  ="
					+ this.iCustomerId ;
			
			sqlStatement = dbSession.getConnection().createStatement() ;
			iRC = sqlStatement.executeUpdate( sql ) ;
			
			// iRC will hold how many records were updated or inserted.  zero is bad in this case.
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
		countRows() ;
		return ( bRC ) ;
	}

	public boolean updateTelephone( String szTele )
	{
		boolean bRC = false ;
		setTelephone( szTele ) ;
		bRC = updateTelephone() ;
		return ( bRC ) ;
	}
	
	// must already have found the record before trying to delete it.
	public boolean updateTelephone()
	{
		boolean bRC = false ;
		int iRC ;
		try
		{
			System.err.println( this.getClass().getName() + ":: DB connected := " + dbSession.isConnected() ) ;
			
			sql = "UPDATE customer " 
					+ " SET Telephone = "
					+ "\"" + this.szTelephone + "\""
					+ " WHERE "
					+ " CustomerId  ="
					+ this.iCustomerId ;
			
			sqlStatement = dbSession.getConnection().createStatement() ;
			iRC = sqlStatement.executeUpdate( sql ) ;
			
			// iRC will hold how many records were updated or inserted.  zero is bad in this case.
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
		return ( bRC ) ;
	}

	// ----------------------------------------------------------------------
	// Getters
	// ----------------------------------------------------------------------
	
	// ----------------------------------------------------------------------
	// This will collect the primary key if the requested room number exists
	// in the database table.
	// This means the index can be used thereafter.
	public boolean getBySurname( String szName )
	{
		boolean bRC = false ;
		int i ;
		
		try
		{
			System.err.println( this.getClass().getName()+ ":: DB connected := " + dbSession.isConnected() ) ;

			sql = "SELECT CustomerID "
					+ ", Surname"
					+ ", FirstName"
					+ " FROM customer ;" ;

			sqlStatement = dbSession.getConnection().createStatement() ;
			resultSet = sqlStatement.executeQuery( sql ) ;
			bRC = resultSet.next() ; // .next makes sure the first row is being selected

			if ( bRC == true )
			{
				for ( i = 1 ; i <= iNumRows ; i++ )
				{
					if ( resultSet.getString( "Surname" ).compareToIgnoreCase( szName ) == 0 ) 
					{
						this.iCustomerId = resultSet.getInt( "CustomerID" ) ;	
						this.szSurname = resultSet.getString( "Surname" ) ;
						this.szFirstName = resultSet.getString( "FirstName" ) ;
						bRC = true ;
					}
					else
					{
						resultSet.next() ;
					}
				}
			}
			else
			{
				System.err.println( this.getClass().getName() + ":: resultSet := " + resultSet ) ;
			}
			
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
		return ( bRC ) ;
	}

	public int getCustomerId()
	{
		return ( this.iCustomerId ) ;
	}
	
	public String getCustomerSurname()
	{
		return (this.szSurname);
	}
	
	// ----------------------------------------------------------------------
	// Allows the entire record to be collected based upon either the CustomerID
	// or the Surname & FirstName fields.
	public void collectRecord( int input )
	{
		try
		{
			System.err.println( this.getClass().getName()+ ":: DB connected := " + dbSession.isConnected() ) ;

			sql = "SELECT CustomerId"
					+ ", Surname"
					+ ", FirstName"
					+ ", Title"
					+ ", DOB"
					+ ", Telephone"
					+ ", Email"
					+ " FROM customer"
					+ " WHERE CustomerId = " + input ;
			
			// Can access SELECT Statements with resultSet.getVarType( FieldName );
			sqlStatement = dbSession.getConnection().createStatement() ;
			resultSet = sqlStatement.executeQuery( sql ) ;
			resultSet.next() ;
		

			iCustomerId = resultSet.getInt( "CustomerID" ) ;	
			szSurname = resultSet.getString( "Surname" ) ;
			szFirstName = resultSet.getString( "FirstName" ) ;
			szTitle = resultSet.getString( "Title" ) ;
			DOB = resultSet.getDate( "DOB" ) ;
			szTelephone = resultSet.getString( "Telephone" ) ;
			szEmail = resultSet.getString("Email");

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
		return ;
	}

	// ----------------------------------------------------------------------
	// to use the surname to find the other details,
	// assuming they are unique at present..!
	public void collectRecord( String szLastName)
	{
		if ( szLastName.length() > 0 )
		{
			if ( this.iCustomerId == 0 )
			{
				clearId() ;
				if ( getBySurname( szLastName ) == true )
				{
					collectRecord( this.iCustomerId ) ;
				}
			}
		}
		return ;
	}

	// ----------------------------------------------------------------------
	// utilities
	// ----------------------------------------------------------------------
	
	// ----------------------------------------------------------------------
	
	// to determine how many rows exists in this table.
	// this will allow for fixed-loop iterations instead in other methods
	public int countRows()
	{

			try
			{
				System.err.println( this.getClass().getName()+ ":: countRows:: DB connected := " + dbSession.isConnected() ) ;

				sql = "SELECT count(*) AS rowCount FROM customer;" ;

				sqlStatement = dbSession.getConnection().createStatement() ;
				resultSet = sqlStatement.executeQuery( sql ) ;
				resultSet.next() ;
			
				iNumRows = resultSet.getInt( "rowCount" ) ;
				System.out.println( this.getClass().getName() + ":: Found " + iNumRows + " rows in the DB-table." ) ;
				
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

	
	public void display()
	{
		sz = "::display()\n" ;
		sz = sz + "\n\tCustomerId := " + iCustomerId ;
		sz = sz + "\n\tSurname := " + szSurname ;
		sz = sz + "\n\tFirstName := " + szFirstName ;
		sz = sz + "\n\tTitle := " + szTitle ;
		sz = sz + "\n\tDOB := " + DOB ;
		sz = sz + "\n\tEmail := " + szEmail;
		sz = sz + "\n\tTelephone := " + szTelephone ;

		System.out.println( this.getClass().getName() + sz ) ;
		return ;
	}

	// ----------------------------------------------------------------------
	// test rig
	// ----------------------------------------------------------------------
	
	public static void main( String [] args ) throws SQLException
	{
		 boolean bRC = false ;
		String sz = "Inkjoy" ;
		String sz2 = "IDis7";
		Customer foo = new Customer() ;
		LocalDate DoB = LocalDate.of(2000, 1, 12);

		/* 
		bRC = foo.getBySurname( sz ) ;
		if ( bRC == false )
		{
			System.err.println( "Booking::main():: Did not find record for:: " + sz ) ;
		}
		
		foo.collectRecord("InkJoy");
		foo.display() ;
		
		foo.clearAttributes(); // resets selection
		foo.display(); // confirms empty
		*/
		
		/*
		 * TODO Fix this.
		 * Unfortunate work around for the not being able to get the CustomerID after creation.
		 * It can be initialised by a manual noput of the CustomerID,
		 * And then searched
		 * -- NOT THE IDEAL FUNCTIONALITY
		 * 
		 */
		
		System.out.println("Record Added? ::" + foo.add(sz2, "firstname", "mr", Date.valueOf(DoB), "555777999", "email") );
		System.out.println("Num Rows:: " + foo.countRows());
		
		foo.clearAttributes();
		System.out.println("getBySurname Successful?:: " + foo.getBySurname(sz2)); // I think this is problem
		
		System.out.println("CustomerId retrieved:: " + foo.getCustomerId());
		foo.collectRecord(sz2);
		
		
		foo.display();
	}
}
