package com.javaprogramming.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.javaprogramming.db.DBConnection;
import com.javaprogramming.model.Student;
public class StudentDao implements StudentDaointerface{

	@Override
	public boolean insertStudent(Student s) {
		boolean flag=false;
		try {
			Connection con = DBConnection.createConnection();
			String query="insert into student_details(sname,clgname,city,percentage) values(?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1,s.getRollnum());
			ps.setString(1,s.getName());
			ps.setString(2,s.getClgname());
			ps.setString(3, s.getCity());
			ps.setDouble(4,s.getPercentage());
			ps.executeUpdate();
			flag =true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public boolean delete(int roll) {
		boolean flag=false;
		try {
			Connection con=DBConnection.createConnection();
			String query="delete from student_details where rollnum="+roll;
			PreparedStatement pst=con.prepareStatement(query);
			pst.executeUpdate();
			flag=true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public boolean update(int roll, String update, int ch, Student s) {
	    boolean flag = false;
	    try {
	        Connection con = DBConnection.createConnection();
	        PreparedStatement ps = null;

	        if (ch == 1) {   // Update student name
	            String query = "UPDATE student_details SET sname=? WHERE rollnum=?";
	            ps = con.prepareStatement(query);
	            ps.setString(1, update);
	            ps.setInt(2, roll);
	        } 
	        else if (ch == 2) {   // Update college name
	            String query = "UPDATE student_details SET clgname=? WHERE rollnum=?";
	            ps = con.prepareStatement(query);
	            ps.setString(1, update);
	            ps.setInt(2, roll);
	        }
	        else if(ch==3) { 	// Update Percentage
	            String query="UPDATE student_details SET percentage=? WHERE rollnum=?";
	            ps=con.prepareStatement(query);
	            ps.setDouble(1,Double.parseDouble(update));
	            ps.setInt(2,roll);
	        }
	        else if(ch==4) {   // ✅ Update Roll Number
	            String query="UPDATE student_details SET rollnum=? WHERE rollnum=?";
	            ps=con.prepareStatement(query);
	            ps.setInt(1,Integer.parseInt(update)); // new roll
	            ps.setInt(2,roll); // old roll
	        }

	        if (ps != null) {
	            int rows = ps.executeUpdate();
	            if (rows > 0) {
	                flag = true;
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return flag;
	}


	@Override
	public void showAllStudent() {
		try {
			Connection con=DBConnection.createConnection();
			String query="select * from student_details";
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery(query);
			while(rs.next()) {
				System.out.println("RollNumber:"+rs.getInt(1)+"\n"+"Name:"+rs.getString(2)+"\n"+"ClgName:"+rs.getNString(3)+"\n"+"City:"+rs.getString(4)+"\n"+"Percentage:"+rs.getString(5));
				System.out.println("----------------------------------------------------");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean showStudentById(int roll) {
	    boolean flag = false;
	    try {
	        Connection con = DBConnection.createConnection();
	        String query = "SELECT * FROM student_details WHERE rollnum=?";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, roll);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            System.out.println("RollNumber: " + rs.getInt("rollnum"));
	            System.out.println("Name: " + rs.getString("sname"));
	            System.out.println("ClgName: " + rs.getString("clgname"));
	            System.out.println("City: " + rs.getString("city"));
	            System.out.println("Percentage: " + rs.getDouble("percentage"));
	            System.out.println("----------------------------------------------------");
	            flag = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return flag;
	}
 
}
