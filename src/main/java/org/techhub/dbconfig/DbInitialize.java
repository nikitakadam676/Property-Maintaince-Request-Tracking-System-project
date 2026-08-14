package org.techhub.dbconfig;
import java .sql.*;
import java.util.Properties;
import java.io.*;
public class DbInitialize {
	
	protected Connection conn;
	protected PreparedStatement stmt;
	protected ResultSet rs;
	private FileInputStream fin;
	public DbInitialize() {
		try {
		
			File f = new File("");
			String rootPath=f.getAbsolutePath()+"\\src\\main\\resources\\db.properties";			
			FileInputStream fin = new FileInputStream(rootPath);
			Properties p = new Properties();
			p.load(fin);
			String username=p.getProperty("username");
			String password=p.getProperty("password");
			String url=p.getProperty(("url"));
			String driverClass=p.getProperty("driver");
			System.out.println(username);
			Class.forName(driverClass);
			conn=DriverManager.getConnection(url,username,password);
			
				
		}
		catch(Exception ex) {
			System.out.println("error is "+ex);		
			}
	}
	
		
	
	
	}

	
	
	
	
	
	
	

