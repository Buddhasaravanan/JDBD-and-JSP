package src;

import java.sql.*;
import java.util.Scanner;

public class JDBCCRUD {
	
	static final String url = "jdbc:mysql://localhost:3306/studentdb";
	static final String username = "root";
	static final String password = "Saravanan@9";
	
	public static void main (String[]args) {
		
		Scanner sc = new Scanner(System.in);
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url, username, password);
			
			while(true)
			{
				try 
				{
					System.out.println("..Student details Mene..");
					System.out.println("1. Insert Student");
					System.out.println("2. View Student");
					System.out.println("3. Update Student");
					System.out.println("4. Delete Student");
					System.out.println("5. Close");
					System.out.println("Enter the choice");
					
					 String input = sc.nextLine();
	                 if (input.trim().isEmpty()) continue;
	                 int choice = Integer.parseInt(input);
					
					switch(choice)
					{
					case 1:
						insertstudent(con,sc); break;
					case 2:	
						viewstudent(con,sc); break;
					case 3:	
						updatestudent(con,sc); break;
					case 4:	
						deletestudent(con,sc); break;
					case 5:
						con.close();
						System.out.println("Exit Connection");
					System.exit(0);
					default: System.out.println("Invalid Choice");
					}
					
				}
				
				catch (NumberFormatException e) {
                    System.out.println("❌ Please enter a valid number (1–5).");
			
				}
					
		}
			
		}
		
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}
	
	public static void insertstudent (Connection con, Scanner sc) throws SQLException
	
	{
	        System.out.print("Enter name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter age: ");
	        int age = Integer.parseInt(sc.nextLine());

	        System.out.print("Enter course: ");
	        String course = sc.nextLine();

	        System.out.print("Enter department: ");
	        String dept = sc.nextLine();

	        String sql = "INSERT INTO student (name, age, course, department) VALUES (?, ?, ?, ?)";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, name);
	        ps.setInt(2, age);
	        ps.setString(3, course);
	        ps.setString(4, dept);
	        ps.executeUpdate();

	        System.out.println("✅ Student added successfully!");
	    }
	
//		System.out.println("Enter Name");
//		String name = sc.nextLine();
//		
//		System.out.println("Enter Course");
//		String course = sc.nextLine();
//		
//		System.out.println("Enter Age");
//		int age = Integer.parseInt(sc.nextLine());
//		
//		System.out.println("Enter Department");
//		String department = sc.nextLine();
//		
//		String sql = "INSERT INTO student (name, course, age, department) values(?,?,?,?)";
//		
//		PreparedStatement ps = con.prepareStatement(sql);
//		
//		ps.setString(1, name);
//		ps.setString(2, course);
//		ps.setInt(3, age);
//		ps.setString(4, department);
//		ps.executeUpdate();
//		
//		System.out.println("Students added successfully");
//		
//		
//	}
	
	
	
	
	public static void viewstudent (Connection con, Scanner sc) throws SQLException
		
	{
			String sql = "SELECT * FROM student";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql);
			
			System.out.println("Students Record");
			System.out.printf("%-5s %-15s %-5s %-15s %-15s\n", "ID", "Name", "Age", "Course", "Department");
			System.out.println("----------------------------------------------------------");
			
			while(rs.next())
			{
				System.out.printf("%-5d %-15s %-5d %-15s %-15s\n",
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("course"),
	                    rs.getString("department"));
			}
			
	}
	
	public static void updatestudent (Connection con, Scanner sc) throws SQLException
	
	{
		System.out.println("Enter Name");
		String name = sc.nextLine();
		
		System.out.println("Enter Course");
		String course = sc.nextLine();
		
		System.out.println("Enter Age");
		int age = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Department");
		String department = sc.nextLine();
		
		String sql = "UPDATE student set name = ?, course =?, age = ?, department = ?";
		
		
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, name);
		ps.setString(1, course);
		ps.setInt(1, age);
		ps.setString(1, department);
		
		int rows = ps.executeUpdate();
		
		if(rows >0)
		{
			System.out.println("Students Updated Successfully");
		}
		
		else
		{
			System.out.println("Students Not Found");
		}
		
	}
	
	public static void deletestudent (Connection con, Scanner sc) throws SQLException
	
	{
		System.out.println("Enter Student Id to be Delete");
		
		int id = sc.nextInt();
		
		String sql = "DELETE FROM student where id =?";
		
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setInt(1, id);
		ps.setInt(3, id);
		
		System.out.println("Students deleted Successfully");

		
		
	}
	
	}
