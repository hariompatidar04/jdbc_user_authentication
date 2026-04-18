package com.exp.authentication.service;

import java.sql.Connection;
import java.sql.SQLException;
import com.exp.authentication.model.User;
import com.exp.dao.UserDAO;

public class Account {

	static void login(String username, String password) throws SQLException {
		if (username == null || password == null) {
			return;
		}

		try (Connection con = UserDAO.getConnection()) {
			User user = UserDAO.getUser(con, username);

			if (user != null) {
				if (password.equals(user.getPassword())) {
					System.out.println("Loggin Successfully.");
				} else {
					System.out.println("Please enter valid password.");
				}
			} else {
				System.out.println("Invalid Username");
			}
		}
	}

	public static boolean register(String name, String username, String password) throws SQLException {
		if (username == null || password == null || username.isBlank() || password.isBlank()) {
			return false;
		}

		User user = null;
		if (name != null && !name.isBlank()) {
			user = new User(name, username, password);
		} else {
			user = new User(username, password);
		}
		try (Connection con = UserDAO.getConnection()) {
			return UserDAO.save(con, user);
		}
	}

	public static boolean validateUser(String username) throws SQLException {
		if (username == null || username.isBlank()) {
			return false;
		}

		try (Connection con = UserDAO.getConnection()) {
			User user = UserDAO.getUser(con, username);
			if (user != null) {
				return true;
			}
		}
		return false;
	}

	public static void changeUsername(String oldUsername, String newUsername) throws SQLException {
		try (Connection con = UserDAO.getConnection()) {
			UserDAO.updateUsername(con, oldUsername, newUsername);
		}
	}

	public static void changePassword(String username, String password) throws SQLException {
		try (Connection con = UserDAO.getConnection()) {
			UserDAO.updatePassword(con, username, password);
		}
	}
}
