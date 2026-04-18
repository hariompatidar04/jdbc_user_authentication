package com.exp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.exp.authentication.model.User;

public class UserDAO {
	public static Connection getConnection() throws SQLException {
		// establish connection
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/authentication", "root", "hariom");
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

	public static void updateUsername(Connection con, String oldUsername, String newUsername) throws SQLException {
		User user = getUser(con, oldUsername);
		if (user != null) {
			int id = user.getId();
			System.out.println("ID: " + id);
			String sql = "UPDATE users SET username=? WHERE id=?";
			try (PreparedStatement statement = con.prepareStatement(sql)) {
				statement.setString(1, newUsername);
				statement.setInt(2, id);
				int rs = statement.executeUpdate();
				if (rs > 0) {
					System.out.println("username Updated Successfully");
				} else {
					System.out.println("Username updation failed");
				}
			}
		} else {
			System.out.println("Invalid Username");
		}

	}

	public static void updatePassword(Connection con, String username, String password) throws SQLException {
		User user = getUser(con, username);
		if (user != null) {
			int id = user.getId();
			String sql = "Update users set password=? where id=?";
			try (PreparedStatement statement = con.prepareStatement(sql)) {
				statement.setString(1, password);
				statement.setInt(2, id);

				int rs = statement.executeUpdate();
				if (rs > 0) {
					System.out.println("Password update successfully");
				} else {
					System.out.println("Failed to update Password");
				}
			}
		} else {
			System.out.println("user Not Found");
		}
	}
}
