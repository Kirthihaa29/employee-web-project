package com.student.sms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.student.sms.model.Student;
import com.student.sms.service.StudentService;
import com.student.sms.service.StudentServiceImp;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	StudentService studentService=new StudentServiceImp();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
		String action=request.getParameter("action");
		
		HttpSession httpSession=request.getSession();
		
		if(null!=action && action.equalsIgnoreCase(""
				+ "delete")) {
			int id=Integer.parseInt(request.getParameter("id"));
			studentService.delete(id);
			
			response.sendRedirect("StudentServlet?action=list");
		}
		else if(null!=action && action.equalsIgnoreCase("edit")) {
			int id=Integer.parseInt(request.getParameter("id"));
			Student student=studentService.findById(id);
			httpSession.setAttribute("student", student);
			response.sendRedirect("student.jsp?action="+action);
		}
		else if(null!=action && action.equalsIgnoreCase("view"))
		{
			int id=Integer.parseInt(request.getParameter("id"));
			Student student=studentService.findById(id);
			httpSession.setAttribute("student", student);
			response.sendRedirect("student.jsp?action="+action);
			
		}
		else if(null!=action && action.equalsIgnoreCase("update")) {
			int id=Integer.parseInt(request.getParameter("id"));
			String firstName=request.getParameter("firstName");
			String lastName=request.getParameter("lastName");
			String dob=request.getParameter("dob");
			String gender=request.getParameter("gender");
			String dept=request.getParameter("dept");
			Student student=new Student(id, firstName, lastName, dob, gender, dept);
			studentService.update(student, id);			
			httpSession.setAttribute("student", student);
			response.sendRedirect("student.jsp?action="+action);
		}
		else {
			List<Student> studentList=studentService.getAllStudents();
			httpSession.setAttribute("StudentList", studentList);
			response.sendRedirect("StudentList.jsp");
		}
	}
	

}
