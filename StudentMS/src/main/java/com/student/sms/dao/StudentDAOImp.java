package com.student.sms.dao;

import java.util.ArrayList;
import java.util.List;

import com.student.sms.model.Student;

public class StudentDAOImp implements StudentDAO{
	
	List<Student> studentList=new ArrayList<>();

	public StudentDAOImp() {
		super();
		studentList.add(new Student(101,"Aaa","Bbb","27/09/2004","M","CSE"));
		studentList.add(new Student(102,"Ccc","Ddd","29/08/2005","F","CSE"));
		studentList.add(new Student(103,"Eee","Fff","30/07/1995","F","IT"));
		studentList.add(new Student(104,"Ggg","Hhh","30/10/2004","F","ENGLISH"));
	}

	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return studentList;
	}

	@Override
	public Student findById(int id) {
		// TODO Auto-generated method stub
		for(int i=0;i<studentList.size();i++) {
			if(studentList.get(i).getId()==id) {
				return studentList.get(i);
			}
		}
		return null;
	}

	@Override
	public Student save(Student student) {
		// TODO Auto-generated method stub
		studentList.add(student);
		return student;
	}

	@Override
	public Student update(Student student, int id) {
		// TODO Auto-generated method stub
		for(int i=0;i<studentList.size();i++) {
			if(studentList.get(i).getId()==id) {
				studentList.set(i, student);
			}
		}
		return student;
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		boolean flag=false;
		for(int i=0;i<studentList.size();i++) {
			if(studentList.get(i).getId()==id) {
				studentList.remove(i);
				flag=true;
			}
		}
		return flag;
	}

}
