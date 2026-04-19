package com.exp.authentication.service;

import java.sql.SQLException;
import java.util.Scanner;

import com.authentication.exception.InvalidInputException;
import com.authentication.exception.UserNotFoundException;

public class MainClass {
	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("""
						================ USER AUTHENTICATION SYSTEM ================

					Select an option:

					1. Register (Username + Password)
					2. Register (Name + Username + Password)
					3. Login
					4. Change Username
					5. Reset Password

					============================================================
					""");

			int n = sc.nextInt();
			sc.nextLine();

			switch (n) {
			case 1: {
				System.out.println("Enter username");
				String username = sc.next();

				System.out.println("Enter password");
				String password = sc.next();

				boolean res = Account.register(null, username, password);

				if (res) {
					System.out.println("User registered successfully.");
				} else {
					System.out.println("Registration failed. Please try again.");
				}
				break;
			}

			case 2: {
				System.out.println("Enter name");
				String name = sc.nextLine();

				System.out.println("Enter username");
				String username = sc.next();

				System.out.println("Enter password");
				String password = sc.next();

				boolean res = Account.register(name, username, password);

				if (res) {
					System.out.println("User registered Successfully");
				} else {
					System.out.println("Registration failed. Please try again.");
				}
				break;
			}

			case 3: {
				System.out.println("Enter Username");
				String username = sc.next();
				System.out.println("Enter password");
				String password = sc.next();

				boolean res = Account.login(username, password);
				if (res) {
					System.out.println("Login Successful");
				} 
				else {
					System.out.println("Invalid username or password.");
				}
				break;
			}
			// change userName
			case 4: {
				System.out.println("Enter current Username");
				String currentUsername = sc.next();
				System.out.println("Enter New Username");
				String newUserName = sc.next();

				boolean res = Account.changeUsername(currentUsername, newUserName);
				if (res) {
					System.out.println("Username Updated Successfully");
				} else {
					System.out.println("Unable to update username. Please try again.");
				}

				break;
			}
			case 5: {
				System.out.println("Enter Username");
				String username = sc.next();

				boolean isValid = Account.validateUser(username);
				if (isValid) {
					System.out.println("Enter new Password");
					String password = sc.next();

					System.out.println("Re-Enter new Password");
					String re_password = sc.next();
					if (password.equals(re_password)) {
						boolean res = Account.changePassword(username, password);
						if (res) {
							System.out.println("Password reset successfully.");
						} else {
							System.out.println("Password reset failed. Please try again.");
						}
					} else {
						System.out.println("Passwords do not match.");
					}
				} else {
					System.out.println("User Not Found");
				}
				
				break;

			}

			default: {
				System.out.println("Invalid option selected. Please try again.");
			}
			}

		} catch (InvalidInputException | UserNotFoundException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (SQLException e) {
			System.out.println("SQLException Occurred");
		}
	}
}
		