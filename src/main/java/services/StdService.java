package services;

import java.util.ArrayList;

import entity.Student;

public interface StdService {

	public String addStudent(Student std);
	public Student searchStudent(Integer id);
	public String updateStudent(Student std);
	public String deleteStudent(Integer id);
	public ArrayList<Student> getdata();
	public ArrayList<Student> searchByName(String name);
	
	
}