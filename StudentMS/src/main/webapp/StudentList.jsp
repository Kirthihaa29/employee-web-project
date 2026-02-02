<%@page import="com.student.sms.model.Student"%>
<%@page import="java.util.List"%>
<%@page import="com.student.sms.service.StudentServiceImp"%>
<%@page import="com.student.sms.service.StudentService"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
table,tr,th,td{
border:1px solid black; 
padding:20px;
}
</style>
</head>
<body>
<table style="border-collapse:collapse;">
<tr>
<th>Id</th>
<th>FirstName</th>
<th>LastName</th>
<th>Dob</th>
<th>Gender</th>
<th>Dept</th>
<th>Action</th>
<%!
public void display(){
	
}
%>
<%

List<Student> studentList=(List<Student>)session.getAttribute("StudentList");
for(Student student:studentList)
{
	%>
	<tr style="border:1px solid black;">
	<td><%=student.getId() %></td>
	<td><%=student.getFirstName() %></td>
	<td><%=student.getLastName() %></td>
	<td><%=student.getDob() %></td>
	<td><%=student.getGender() %></td>
	<td><%=student.getDept() %></td>
	<td>
		<a href="StudentServlet?action=edit&id=<%=student.getId()%>">Edit</a>&nbsp;
		<a href="StudentServlet?action=delete&id=<%=student.getId()%>">Delete</a>&nbsp;
		<a href="StudentServlet?action=view&id=<%=student.getId()%>">View</a>&nbsp;
	</td>
	</tr>
	<%
}
%>
</table>
</body>
</html>