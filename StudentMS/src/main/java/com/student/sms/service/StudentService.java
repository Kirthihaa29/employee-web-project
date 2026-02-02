package com.student.sms.service;

import java.util.List;

import com.student.sms.model.Student;

public interface StudentService {

	List<Student> getAllStudents();
	Student findById(int id);
	Student save(Student student);
	Student update(Student student,int id);
	boolean delete(int id);
}
