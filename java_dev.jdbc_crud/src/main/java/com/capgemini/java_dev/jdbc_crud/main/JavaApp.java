package com.capgemini.java_dev.jdbc_crud.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JavaApp {

	public static void execution() {

		Connection con = null;
		Scanner sc = null;

		try {

			con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/jdbc_practice",
					"root",
					"root");

			sc = new Scanner(System.in);

			System.out.println("Database Connected Successfully");

			while (true) {

				System.out.println("\n===== STUDENT CRUD MENU =====");
				System.out.println("1. Insert Student");
				System.out.println("2. View Students");
				System.out.println("3. Update Student");
				System.out.println("4. Delete Student");
				System.out.println("5. Exit");
				System.out.print("Enter Choice: ");

				int choice = sc.nextInt();

				switch (choice) {

				case 1:
					insertStudent(con, sc);
					break;

				case 2:
					viewStudents(con);
					break;

				case 3:
					updateStudent(con, sc);
					break;

				case 4:
					deleteStudent(con, sc);
					break;

				case 5:
					System.out.println("Program Ended");
					return;

				default:
					System.out.println("Invalid Choice");
				}
			}

		}

		catch (Exception e) {
			System.out.println("Error Occurred: " + e.getMessage());
		}

		finally {

			try {
				if (con != null)
					con.close();

				if (sc != null)
					sc.close();

			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	// INSERT
	private static void insertStudent(Connection con, Scanner sc) throws Exception {

		System.out.print("Enter ID: ");
		int id = sc.nextInt();

		System.out.print("Enter Name: ");
		String name = sc.next();

		System.out.print("Enter Age: ");
		int age = sc.nextInt();

		PreparedStatement ps = con.prepareStatement(
				"insert into student values(?,?,?)");

		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setInt(3, age);

		int rows = ps.executeUpdate();

		if (rows > 0)
			System.out.println("Student Inserted Successfully");
		else
			System.out.println("Insert Failed");

		ps.close();
	}

	// VIEW
	private static void viewStudents(Connection con) throws Exception {

		PreparedStatement ps = con.prepareStatement(
				"select * from student");

		ResultSet rs = ps.executeQuery();

		System.out.println("\n---- STUDENT LIST ----");

		while (rs.next()) {

			int id = rs.getInt("id");
			String name = rs.getString("name");
			int age = rs.getInt("age");

			System.out.println(id + " | " + name + " | " + age);
		}

		rs.close();
		ps.close();
	}

	// UPDATE
	private static void updateStudent(Connection con, Scanner sc) throws Exception {

		System.out.print("Enter ID to Update: ");
		int id = sc.nextInt();

		System.out.print("Enter New Name: ");
		String name = sc.next();

		PreparedStatement ps = con.prepareStatement(
				"update student set name=? where id=?");

		ps.setString(1, name);
		ps.setInt(2, id);

		int rows = ps.executeUpdate();

		if (rows > 0)
			System.out.println("Student Updated Successfully");
		else
			System.out.println("Student Not Found");

		ps.close();
	}

	// DELETE
	private static void deleteStudent(Connection con, Scanner sc) throws Exception {

		System.out.print("Enter ID to Delete: ");
		int id = sc.nextInt();

		PreparedStatement ps = con.prepareStatement(
				"delete from student where id=?");

		ps.setInt(1, id);

		int rows = ps.executeUpdate();

		if (rows > 0)
			System.out.println("Student Deleted Successfully");
		else
			System.out.println("Student Not Found");

		ps.close();
	}

}