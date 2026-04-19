package com.exp.authentication.service;

import java.sql.Connection;
import java.sql.SQLException;

import com.authentication.exception.InvalidInputException;
import com.authentication.exception.UserNotFoundException;
import com.exp.authentication.model.User;
import com.exp.dao.UserDAO;

public class Account {

	static boolean login(String username, String password) throws SQLException {
		if (username == null ||username.isBlank()) {
			throw new InvalidInputException("Please Enter valid username and password(username should not be null or blank)");
		}
		
		else if (password == null ||username.isBlank()) {
			throw new InvalidInputException("Please Enter valid password(password should not be null or blank)");
		}

		try (Connection con = UserDAO.getConnection()) {
			User user = UserDAO.getUser(con, username);

			if (user != null) {
				if (password.equals(user.getPassword())) {
					return true;
				} 
				else {
					return false;
				}
			} 
			else 
			{
				throw new UserNotFoundException("User Not Found");
			}
		}
	}

	public static boolean register(String name, String username, String password) throws SQLException {
		if (username == null || password == null || username.isBlank() || password.isBlank()) {
 			throw new InvalidInputException("Enter valid username , password");
		}

		User user = null;
		if (name != null && !name.isBlank()) {
			user = new User(name, username, password);
		} 
		else {
			user = new User(username, password);
		}
		try (Connection con = UserDAO.getConnection()) {
			boolean isExist=UserDAO.isDuplicateUser(con,username);
			if(isExist) 
			{
				throw new InvalidInputException("User Already Exist");
			}			
			return UserDAO.save(con, user);
		}
	}

	public static boolean validateUser(String username) throws SQLException {
		if (username == null || username.isBlank()) {
//			return false;
			throw new InvalidInputException("Enter valid username");
		}

		try (Connection con = UserDAO.getConnection()) {
			User user = UserDAO.getUser(con, username);
			return user!=null;
		}
	}

	public static boolean changeUsername(String oldUsername, String newUsername) throws SQLException {
		try (Connection con = UserDAO.getConnection()) {
			return UserDAO.updateUsername(con, oldUsername, newUsername);
		}
	}

	public static boolean changePassword(String username, String password) throws SQLException {
		try (Connection con = UserDAO.getConnection()) {
			return UserDAO.updatePassword(con, username, password);
		}
	}
}
