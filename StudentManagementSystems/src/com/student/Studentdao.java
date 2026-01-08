package com.student;
import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.util.ArrayList;
	import java.util.List;

public class Studentdao {
public void addStudent(Student student) {
	        try {
	            Connection con = DBConnection.getConnection();

	            String sql = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, student.getName());
	            ps.setString(2, student.getEmail());
	            ps.setString(3, student.getCourse());

	            ps.executeUpdate();
	            System.out.println("Student added successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }



public List<Student> getAllStudents() {
    List<Student> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM students";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setCourse(rs.getString("course"));
            list.add(s);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

public void updateStudent(Student student) {
    try {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());
        ps.setString(3, student.getCourse());
        ps.setInt(4, student.getId());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void deleteStudent(int id) {
    try {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}





	
	
	
	
	
	
	
	
	
	
	
	
}
