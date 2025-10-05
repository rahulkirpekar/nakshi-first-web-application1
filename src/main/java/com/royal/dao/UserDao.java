package com.royal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.royal.util.DBConnection;

public class UserDao {
	// Authenticate user: returns true if username/password OK
	public static boolean authenticate(String username, String password) 
	{
		String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
		try (
				Connection conn = DBConnection.getConnection(); 
				PreparedStatement ps = conn.prepareStatement(sql)
			) 
		{
			ps.setString(1, username);
			ps.setString(2, password);
			
			try (ResultSet rs = ps.executeQuery()) 
			{
				if (rs.next()) 
				{
					return true;	
				} 
			}
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		return false;
	}

	public static void main(String[] args) throws SQLException 
	{
		boolean flag = UserDao.authenticate("admin", "admin123");
		System.out.println(flag);
	}
}
