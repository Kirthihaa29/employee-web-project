package com.student.sms.service;

import java.util.List;

import com.student.sms.dao.StudentDAO;
import com.student.sms.dao.StudentDAOImp;
import com.student.sms.model.Student;

public class StudentServiceImp implements StudentService {
	private StudentDAO studentDAO=new StudentDAOImp();

	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return studentDAO.getAllStudents();
	}

	@Override
	public Student findById(int id) {
		// TODO Auto-generated method stub
		return studentDAO.findById(id);
	}

	@Override
	public Student save(Student student) {
		// TODO Auto-generated method stub
		return studentDAO.save(student);
	}

	@Override
	public Student update(Student student, int id) {
		// TODO Auto-generated method stub
		return studentDAO.update(student,id);
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		return studentDAO.delete(id);
	}

}
