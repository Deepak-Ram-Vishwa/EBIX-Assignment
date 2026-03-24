package com.student.service;
import java.util.*;
import java.util.stream.Collectors;
import com.student.exception.InvalidMarksException;
import com.student.model.Student;
public class StudentService 
{
	private List<Student> students = new ArrayList<>();
	public void addStudent(Student student)throws InvalidMarksException
	{
		if(student.getMarks() < 0 || student.getMarks() > 100)
		{
			throw new InvalidMarksException("Marks must be between 0 and 100");
		}
		students.add(student);
	}
	public void displayAll()
	{
		if(students.isEmpty())
		{
			System.out.println("No students available");
			return;
		}
		for(int i = 0 ; i < students.size(); i++)
		{
			students.get(i).display();
		}
	}
	public void getTopStudents()
	{
		List<Student> top = students.stream().filter(s -> s.getMarks() > 70).collect(Collectors.toList());
	    top.forEach(Student::display);
	}
	public void groupByCourse()
	{
		Map<String, List<Student>> groupCourse = students.stream().collect(Collectors.groupingBy(Student::getCourse));
		for(String course : groupCourse.keySet())
		{
			System.out.println("\nCourse: " + course);
			groupCourse.get(course).forEach(Student::display);
		}
	}
	public void sortByMarks()
	{
		students.stream().sorted((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks())).forEach(Student::display);
	}
}
