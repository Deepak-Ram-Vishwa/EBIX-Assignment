package com.student.app;
import java.util.*;

import com.student.exception.InvalidMarksException;
import com.student.model.Student;
import com.student.service.StudentService;
public class StudentApp 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		StudentService service = new StudentService();
		int choice;
		do
		{
			System.out.println("\n      Student Menu ");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Students with Marks > 70");
            System.out.println("4. Group Students by Course");
            System.out.println("5. Sort Students by Marks");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            try
            {
            	switch(choice)
            	{
            	    case 1:
            	    	System.out.println("Enter ID: ");
            	    	int id = sc.nextInt();
            	    	sc.nextLine();
            	    	System.out.println("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.println("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.println("Enter Marks: ");
                        double marks = sc.nextDouble();

                        Student s = new Student(id, name, course, marks);
                        service.addStudent(s);

                        System.out.println("Student added successfully!");
                        break;

                    case 2:
                        service.displayAll();
                        break;

                    case 3:
                        service.getTopStudents();
                        break;

                    case 4:
                        service.groupByCourse();
                        break;

                    case 5:
                        service.sortByMarks();
                        break;

                    case 6:
                        System.out.println("Exiting... Thank You");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
            catch(InvalidMarksException e)
            {
            	System.out.println("Error: " + e.getMessage());
            }
		}while(choice != 6);
	}
}
