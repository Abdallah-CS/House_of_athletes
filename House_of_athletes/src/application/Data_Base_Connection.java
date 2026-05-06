package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Data_Base_Connection {// define a data base conncetion class.

	private Connection con;
	private String dbURL;
	private String dbuser_name;
	private String db_password;
	private String URL;
	private String port_number;
	private String dbName;

	public Data_Base_Connection(String URL, String port, String dbname, String dbusername, String dbpassword) {// define a constructer.

		this.URL = URL;
		this.port_number = port;
		this.dbName = dbname;
		this.dbuser_name = dbusername;
		this.db_password = dbpassword;
	}

	public Connection connectDB() throws ClassNotFoundException, SQLException {// define a connectDB function.

	    dbURL = "jdbc:mysql://" + URL + ":" + port_number + "/" + dbName
	            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

	    Properties p = new Properties();
	    p.setProperty("user", dbuser_name);
	    p.setProperty("password", db_password);

	    p.setProperty("allowPublicKeyRetrieval", "true");
	    p.setProperty("useSSL", "false");

	    Class.forName("com.mysql.cj.jdbc.Driver");
	    con = DriverManager.getConnection(dbURL, p);

	    return con;
	}
}
