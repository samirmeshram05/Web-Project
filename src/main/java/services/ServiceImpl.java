package services;

import java.util.ArrayList;

import dao.StdDao;
import entity.Student;
import factory.DaoFactory;

public class ServiceImpl implements StdService {

    StdDao dao = DaoFactory.getdao();
	
	@Override
	public String addStudent(Student std) {
		
		String student = dao.addStudent(std);
		return student;
	}

	@Override
	public Student searchStudent(Integer id) {
		
		Student search = dao.searchStudent(id);
		
		return search;
	}

	@Override
	public String updateStudent(Student std) {
		
		return dao.updateStudent(std);
	}

	@Override
	public String deleteStudent(Integer id) {
		// TODO Auto-generated method stub
		return dao.deleteStudent(id);
	}

	@Override
	public ArrayList<Student> getdata() {
		return dao.getdata();
	}
	
	@Override
	public ArrayList<Student> searchByName(String name) {
	    return dao.searchByName(name);
	}

}
