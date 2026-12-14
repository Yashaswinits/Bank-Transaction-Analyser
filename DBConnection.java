import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	    private static final String URL = "DB_URL";
	    private static final String USER = "DB_USER";
	    private static final String PASSWORD = "DB_PASSWORD";

	    public static Connection getConnection() throws Exception {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }
	}
