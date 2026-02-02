<%@page import="com.student.sms.model.Student"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="StudentServlet" method="POST">
<%
String action=request.getParameter("action");
%>
<input type="hidden" name="action" value="update"/>
<%
Student student=(Student)session.getAttribute("student");

%>
<table>

<tr>
<td>Id</td>
<td><input type="text" name="id" id="id" value="<%=student.getId() %>" <%=action.equalsIgnoreCase("view")?"disabled":"" %> /></td>
</tr>


<tr>
<td>First Name</td>
<td><input type="text" name="firstName" id="firstName" value="<%=student.getFirstName() %>" <%=action.equalsIgnoreCase("view")?"disabled":"" %>  /></td>
</tr>


<tr>
<td>Last Name</td>
<td><input type="text" name="lastName" id="lastName" value="<%=student.getLastName() %>" <%=action.equalsIgnoreCase("view")?"disabled":"" %> /></td>
</tr>

<tr>
<td>DOB</td>
<td><input type="text" name="dob" id="dob" value="<%=student.getDob()%>" <%=action.equalsIgnoreCase("view")?"disabled":"" %>/></td>
</tr>

<tr>
<td>Gender</td>
<td><input type="text" name="gender" id="gender" value="<%=student.getGender() %>" <%=action.equalsIgnoreCase("view")?"disabled":"" %> /></td>
</tr>

<tr>
<td>Dept</td>
<td><input type="text" name="dept" id="dept" value="<%=student.getDept()%>" <%=action.equalsIgnoreCase("view")?"disabled":"" %>/></td>
</tr>

</table>
<%=action.equalsIgnoreCase("edit")?"<input type='submit' />":"" %><br/>
<a href="StudentServlet">List</a>



</form>

</body>
</html>