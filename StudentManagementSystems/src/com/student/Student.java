package com.student;
import java.util.Scanner;
import java.sql.Connection;
import java.util.List;

public class Student {
	private static Connection con;
	    private int id;
	    private String name;
	    private String email;
	    private String course;

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	    	return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getCourse() {
	        return course;
	    }

	    public void setCourse(String course) {
	        this.course = course;
	    }
	
	    

public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);
	    	    Studentdao dao = new Studentdao();

	    	    while (true) {
	    	        System.out.println("\n----- Student Management System -----");
	    	        System.out.println("1. Add Student");
	    	        System.out.println("2. View Students");
	    	        System.out.println("3. Update Student");
	    	        System.out.println("4. Delete Student");
	    	        System.out.println("5. Exit");
	    	        System.out.print("Enter your choice: ");

	    	        int choice = sc.nextInt();
	    	        sc.nextLine(); // consume newline

	    	        switch (choice) {

	    	            case 1:
	    	                Student s = new Student();

	    	                System.out.print("Enter Name: ");
	    	                s.setName(sc.nextLine());

	    	                System.out.print("Enter Email: ");
	    	                s.setEmail(sc.nextLine());

	    	                System.out.print("Enter Course: ");
	    	                s.setCourse(sc.nextLine());

	    	                dao.addStudent(s);
	    	                break;

	    	            case 2:
	    	                List<Student> students = dao.getAllStudents();
	    	                System.out.println("\nID | Name | Email | Course");
	    	                for (Student st : students) {
	    	                    System.out.println(
	    	                        st.getId() + " | " +
	    	                        st.getName() + " | " +
	    	                        st.getEmail() + " | " +
	    	                        st.getCourse()
	    	                    );
	    	                }
	    	                break;

	    	            case 3:
	    	                Student updateStudent = new Student();

	    	                System.out.print("Enter Student ID to update: ");
	    	                updateStudent.setId(sc.nextInt());
	    	                sc.nextLine();

	    	                System.out.print("Enter New Name: ");
	    	                updateStudent.setName(sc.nextLine());

	    	                System.out.print("Enter New Email: ");
	    	                updateStudent.setEmail(sc.nextLine());

	    	                System.out.print("Enter New Course: ");
	    	                updateStudent.setCourse(sc.nextLine());

	    	                dao.updateStudent(updateStudent);
	    	                break;

	    	            case 4:
	    	                System.out.print("Enter Student ID to delete: ");
	    	                int id = sc.nextInt();
	    	                dao.deleteStudent(id);
	    	                break;

	    	            case 5:
	    	                System.out.println("Thank you! Exiting program.");
	    	                System.exit(0);

	    	            default:
	    	                System.out.println("Invalid choice. Try again.");
	    	        }
	    	    }
	    	}
  
	    	}

	    

	    
	    












































































































































































	


