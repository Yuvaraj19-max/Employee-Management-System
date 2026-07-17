package main;

import java.sql.Connection;
import util.DBConnection;
public class TestConnection {
public static void main(String[] args) {
	Connection con =  DBConnection.getConnection();
	
	if(con !=null) {
		System.out.println("Connection object is successfully");
	}
	else {
		System.out.println("connection Object is null");
	}
 }
}
