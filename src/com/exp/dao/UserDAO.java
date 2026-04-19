package com.exp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.exp.authentication.model.User;

public class UserDAO 
{
	private static String user="root";
	private static String password="hariom";
	private static String dataSourceUrl="jdbc:mysql://localhost:3306/authentication";
	public static Connection getConnection() throws SQLException {
		// establish connection
		return DriverManager.getConnection(dataSourceUrl,user,password);
	}

	public static boolean save(Connection con, User user) throws SQLException {
		String sql = "insert into users (name,username,password)values(?,?,?)";
		try (PreparedStatement statement = con.prepareStatement(sql)) {
			statement.setString(1, user.getName());
			statement.setString(2, user.getUsername());
			statement.setString(3, user.getPassword());

			int n = statement.executeUpdate();
			return n > 0;
		}
	}

	public static User getUser(Connection con, String username) throws SQLException {

		String sql = "select * from users where username=?";
		try (PreparedStatement statement = con.prepareStatement(sql);) {
			statement.setString(1, username);
			try (ResultSet rs = statement.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("id");
					String name = rs.getString("name");
					String u = rs.getString("username");
					String p = rs.getString("password");
					User user = new User(name, u, p);
					user.setId(id);
					return user;
				}
			}
		}
		return null;
	}

	public static boolean updateUsername(Connection con, String oldUsername, String newUsername) throws SQLException {
		if (user != null) {
			String sql = "UPDATE users SET username=? WHERE username=?";
			try (PreparedStatement statement = con.prepareStatement(sql)) {
				statement.setString(1, newUsername);
				statement.setString(2, oldUsername);
				int rs = statement.executeUpdate();
				return rs>0;
			}
		} 
		else 
		{
			return false;
		}
	}

	public static boolean updatePassword(Connection con, String username, String password) throws SQLException {
		if (user != null) {
			String sql = "Update users set password=? where username=?";
			try (PreparedStatement statement = con.prepareStatement(sql)) {
				statement.setString(1, password);
				statement.setString(2, username);
				int rs = statement.executeUpdate();
				return rs>0;
			}
		} 
		else {
			return false;
		}
	}

	public static boolean isDuplicateUser(Connection con, String username) throws SQLException 
	{
		String sql="SELECT 1 FROM users WHERE username =?";
		try(PreparedStatement statement=con.prepareStatement(sql))
		{
			statement.setString(1,username);
			try (ResultSet rs = statement.executeQuery()) {
	            return rs.next();
	        }
		}
	}
}
