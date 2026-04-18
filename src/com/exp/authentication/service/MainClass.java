package com.exp.authentication.service;

import java.sql.SQLException;
import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("""
				  Select Any One
				  1. register with username and password
				  2. register with name, username and password
				  3. Login
				  4. Change Username
				  5. Forgot password
				""");

		int n = sc.nextInt();
		sc.nextLine();

		switch (n) {
		case 1: {
			System.out.println("Enter username");
			String username = sc.next();

			System.out.println("Enter password");
			String password = sc.next();

			try {
				boolean res = Account.register(null, username, password);

				if (res) {
					System.out.println("User registered Successfully");
				} else {
					System.out.println("Registration Failed");
				}
			} catch (SQLException e) {
				e.printStackTrace();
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

			try {
				boolean res = Account.register(name, username, password);

				if (res) {
					System.out.println("User registered Successfully");
				} else {
					System.out.println("Registration Failed");
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;
		}

		case 3: {
			System.out.println("Enter Username");
			String username = sc.next();
			System.out.println("Enter password");
			String password = sc.next();
			try {
				Account.login(username, password);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;
		}
		// change userName
		case 4: {
			System.out.println("Enter current Username");
			String currentUsername = sc.next();
			System.out.println("Enter New Username");
			String newUserName = sc.next();

			try {
				Account.changeUsername(currentUsername, newUserName);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;
		}
		case 5: {
			System.out.println("Enter Username");
			String username = sc.next();

			try {
				boolean isValid = Account.validateUser(username);
				if (isValid) {
					System.out.println("Enter new Password");
					String password = sc.next();

					System.out.println("Re-Enter new Password");
					String re_password = sc.next();
					if (password.equals(re_password)) {
						Account.changePassword(username, password);
					} else {
						System.out.println("Password is Not Matched");
					}
				} else {
					System.out.println("User Not Found");
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;

		}

		default: {
			throw new IllegalArgumentException("Unexpected value: " + n);
		}
		}
	}
}
		