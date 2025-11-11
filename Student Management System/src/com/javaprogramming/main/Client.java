package com.javaprogramming.main;

import java.util.Scanner;

import com.javaprogramming.model.Student;
import com.javaprogramming.dao.StudentDao;
import com.javaprogramming.dao.StudentDaointerface;

public class Client {
public static void main(String[] args) {
	StudentDaointerface dao = new StudentDao();
	Scanner scn = new Scanner(System.in);
	System.out.println("Welcome To Student Management Application");
	System.out.println("*****************************************");
//	System.out.println();
	while(true) {
		System.out.println();
		System.out.println("1.Add Student\n2.Show All Students\n3.Get student based on the roll number\n4.Delete Student\n5.Update Student\n6.Exit");
		System.out.println("===Enter a Choice===");
		System.out.println("********************");
		int ch =scn.nextInt();
		switch(ch) {
		case 1:
			System.out.println("Add Student");
			System.out.println("Enter a Student Name:");
			String name=scn.next();
			System.out.println("Enter a Student clg Name:");
			String clgname=scn.next();
			System.out.println("Enter a city:");
			String city=scn.next();
			System.out.println("Enter a percentage:");
			double percentage=scn.nextDouble();
			Student st=new Student(name,clgname,city,percentage); 
			boolean ans=dao.insertStudent(st);
			if(ans) { 
				System.out.println("Record inserted successfully!!!");
			}
			else {
				System.out.println("Something went wrong please try again...");
			}
			break;
		case 2:
			System.out.println("Show all  Students");
			System.out.println("******************");
			dao.showAllStudent();
			
			break;
		case 3:
			System.out.println("Get student based on the roll number");
			System.out.println("Enter a Rollnumber:");
			int roll = scn.nextInt();
			boolean f =dao.showStudentById(roll);
			if(!f) {
				System.out.println("Student with this id is not available...");
			}
			break;
		case 4:
			System.out.println("Enter Roll Number To Delete");
			int rollnum=scn.nextInt();
			boolean ff=dao.delete(rollnum);
			if(ff)
			{
				System.out.println("Record Deleted Succesfully...");
			}
			else {
				System.out.println("Something Went Wrong...");
			}
			break;
		case 5:
		    System.out.println("Update Student Details");
		    System.out.println("**********************");
		    System.out.println("1.Update Name\n2.Update Clg Name\n3.Update Percentage\n4.Update Roll Number");
		    System.out.println();
		    System.out.println("===Enter Your Choice===");
		    System.out.println("***********************");
		    int choice=scn.nextInt();

		    if(choice==1) {
		        System.out.println("Enter Roll Number");
		        int rnum=scn.nextInt();
		        System.out.println("Enter New Name");
		        String sname = scn.next();
		        Student std=new Student();
		        std.setName(sname);
		        boolean flag=dao.update(rnum,sname,choice,std);
		        if(flag) System.out.println("Name Updated Successfully...");
		        else System.out.println("Something Went Wrong...");
		    }
		    else if(choice==2) {
		        System.out.println("Enter Roll Number");
		        int rnum=scn.nextInt();
		        System.out.println("Enter Your Clg Name");
		        String clgName = scn.next();
		        Student std=new Student();
		        std.setClgname(clgName);
		        boolean flag=dao.update(rnum,clgName,choice,std);
		        if(flag) System.out.println("ClgName Updated Successfully...");
		        else System.out.println("Something Went Wrong...");
		    }
		    else if(choice==3) {
		        System.out.println("Enter Roll Number");
		        int rnum=scn.nextInt();
		        System.out.println("Enter Your Percentage");
		        Double per = scn.nextDouble();
		        Student std=new Student();
		        std.setPercentage(per);
		        boolean flag=dao.update(rnum,String.valueOf(per),choice,std);
		        if(flag) System.out.println("Percentage Updated Successfully...");
		        else System.out.println("Something Went Wrong...");
		    }
		    else if(choice==4) {
		        System.out.println("Enter Current Roll Number");
		        int oldRoll=scn.nextInt();
		        System.out.println("Enter New Roll Number");
		        int newRoll=scn.nextInt();
		        Student std=new Student();
		        boolean flag=dao.update(oldRoll,String.valueOf(newRoll),choice,std);
		        if(flag) System.out.println("Roll Number Updated Successfully...");
		        else System.out.println("Something Went Wrong...");
		    }
		    else {
		        System.out.println("Invalid Choice...");
		    }
		    break;

		case 6:
			System.out.println("Thank You for using Student managementapplication !!!");
			System.exit(0);
		default:
			System.out.println("Please Enter valid choice...");
		}
	}
	
	
}
}
