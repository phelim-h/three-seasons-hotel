
/**
 * @owner: Phelim Hannon
 * @file: Session.java
 * This is to create and handle the SQL connection from within Java.
 * @link: http://www.tutorialspoint.com/jdbc/jdbc-db-connections.htm
 * @link: https://docs.oracle.com/javase/tutorial/jdbc/basics/connecting.html
 * @link: https://mariadb.com/kb/en/mariadb/set-transaction/
 * @link: https://dev.mysql.com/doc/connector-j/8.0/en/connector-j-usagenotes-statements.html#connector-j-examples-execute-select
 *
 */


import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.* ;
import java.util.Properties;

public class Session
{
	// ----------------------------------------------------------------------
	// Class variables
	// ----------------------------------------------------------------------
	// JDBC driver name and database URL
	private static final String PROPERTIES_FILE = "app/backend/src/db.properties";
	String JDBC_DRIVER;
    String DB_URL; // this works on Java11 & MySQL5

	// Database credentials
	String USER;			
    String PASS;  
	Connection conn = null;
	boolean bConnected ;

	// ----------------------------------------------------------------------
	// Constructor
	// ----------------------------------------------------------------------
	public Session()
	{
		loadProperties() ;
		reset() ;
		return ;
	}

	private void loadProperties()
	{
		Properties props = new Properties() ;
		try ( InputStream input = new FileInputStream( PROPERTIES_FILE ) )
		{
			props.load( input ) ;
		}
		catch ( IOException e )
		{
			throw new RuntimeException( this.getClass().getName() + ":: failed to load DB properties from " + PROPERTIES_FILE, e ) ;
		}

		this.JDBC_DRIVER = props.getProperty( "jdbc.driver" ) ;
		this.DB_URL = props.getProperty( "db.url" ) ;
		this.USER = props.getProperty( "db.user" ) ;
		this.PASS = props.getProperty( "db.pass" ) ;

		if ( this.JDBC_DRIVER == null || this.DB_URL == null || this.USER == null || this.PASS == null )
		{
			throw new RuntimeException( this.getClass().getName() + ":: missing required DB properties in " + PROPERTIES_FILE ) ;
		}
		return ;
	}

	// ----------------------------------------------------------------------
	// Setters
	// ----------------------------------------------------------------------
	private void reset()
	{
		this.bConnected = false ;
		return ;
	}

	public void connect() 
	{
		try
		{
			System.err.println( this.getClass().getName() + ":: Connecting to database...");
			DriverManager.getDriver( JDBC_DRIVER ) ;
			conn = DriverManager.getConnection( DB_URL , USER , PASS ) ;
			if ( conn != null )
			{
				this.bConnected = true ;
			}
			System.err.println( this.getClass().getName() + ":: successful connection to DB." ) ;
		}
		catch ( SQLException se )
		{ 
			System.err.println( this.getClass().getName() + "::SQL error:: " + se ) ;
			se.printStackTrace() ;
		}
		catch ( Exception e )
		{
			System.err.println( this.getClass().getName() + "::Error:: " + e ) ;
			e.printStackTrace() ;
		}
		finally
		{
		}
		return ;
	}

	public void disconnect()
	{
		try
		{
			this.conn.close() ;
			this.bConnected = false ;
			System.err.println( this.getClass().getName() + ":: disconnected." ) ;
		}
		catch ( SQLException se )
		{
			System.err.println( this.getClass().getName() + ":: SQL error " + se ) ;
			se.printStackTrace() ;
		}
		catch ( Exception e )
		{
			System.err.println( this.getClass().getName() + ":: error " + e ) ;
			e.printStackTrace() ;
		}
		finally
		{
		}
		return ;
	}

	public void commit()
	{
		// this will commit the logical unit of work... if mySQL supports it.
		// will need to use the InnoDB when creating the tables
		// as well as the transaction type.
		// as our system is not distributed or running in parallel, it could be skipped.
	}

	public void rollback()
	{
		// If I use a transaction, have to allow for the failing conditions.
	}
	
	// ----------------------------------------------------------------------
	// Getters
	// ----------------------------------------------------------------------
	public boolean isConnected()
	{
		return ( this.bConnected ) ;
	}

	public Connection getConnection()
	{
		return ( this.conn ) ;
	}

	// ----------------------------------------------------------------------
	// test rig
	// ----------------------------------------------------------------------
	public static void main( String [] args )
	{
		Session foo = new Session() ;
		foo.connect() ;
		if ( foo.isConnected() == true )
		{
			System.out.println( "Session.main():: am now talking to DB." ) ;
		}
		else
		{
			System.out.println( "Session.main():: failed to talk to DB." ) ;
		}
		foo.disconnect() ;
		return ;
	}
}
