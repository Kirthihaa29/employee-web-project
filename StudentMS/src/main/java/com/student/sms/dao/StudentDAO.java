package com.student.sms.dao;

import java.util.List;

import com.student.sms.model.Student;

public interface StudentDAO {

	List<Student> getAllStudents();
	Student findById(int id);
	Student save(Student student);
	Student update(Student student,int id);
	boolean delete(int id);
}
