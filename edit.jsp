<%@ page import="java.sql.*" %>
<%@ page import="com.DBConnection" %>

<%
int id = Integer.parseInt(request.getParameter("id"));
Connection con = DBConnection.getConnection();
PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE id=?");
ps.setInt(1, id);
ResultSet rs = ps.executeQuery();
rs.next();
%>

<h1>Edit Student</h1>

<form action="StudentServlet" method="post">
<input type="hidden" name="action" value="update">
<input type="hidden" name="id" value="<%=id%>">

Name: <input type="text" name="name" value="<%=rs.getString("name")%>"><br>
Age: <input type="number" name="age" value="<%=rs.getInt("age")%>"><br>
Course: <input type="text" name="course" value="<%=rs.getString("course")%>"><br>
date:<input type="text" name="course" value="<%=rs.getInt("date")%>"><br>

<button type="submit">Update</button>
</form>
