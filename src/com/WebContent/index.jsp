<%@ page import="java.sql.*" %>
<%@ page import="com.DBConnection" %>

<link rel="stylesheet" href="style.css">

<h1>Student List</h1>
<a href="add.jsp">Add Student</a>

<table>
<tr>
<th>ID</th><th>Name</th><th>Age</th><th>Course</th><th>Action</th>
</tr>

<%
Connection con = DBConnection.getConnection();
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM students");

while(rs.next()) {
%>

<tr>
<td><%= rs.getInt("id") %></td>
<td><%= rs.getString("name") %></td>
<td><%= rs.getInt("age") %></td>
<td><%= rs.getString("course") %></td>
<td>
<a href="edit.jsp?id=<%=rs.getInt("id")%>">Edit</a>
<a href="StudentServlet?action=delete&id=<%=rs.getInt("id")%>">Delete</a>
</td>
</tr>

<% } %>

</table>
