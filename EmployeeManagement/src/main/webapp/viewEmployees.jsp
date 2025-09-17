<%@page import="com.app.Util.DBConnection"%>
<%@ page import="java.sql.*,com.app.Util.DBConnection" %>
<html>
<head><title>Employee List</title></head>
<body>
<h2>Employee Records</h2>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Salary</th><th>Department</th><th>Actions</th></tr>
<%
    try {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM emp");
        while (rs.next()) {
%>
<tr>
    <td><%= rs.getInt("empid") %></td>
    <td><%= rs.getString("ename") %></td>
    <td><%= rs.getDouble("salary") %></td>
    <td><%= rs.getString("department") %></td>
    <td>
        <a href="editEmployee.jsp?empid=<%=rs.getInt("empid")%>">Edit</a> | 
        <a href="DeleteEmployeeServlet?empid=<%=rs.getInt("empid")%>">Delete</a>
    </td>
</tr>
<%
        }
        con.close();
    } catch (Exception e) {
        out.println("Error: " + e.getMessage());
    }
%>
</table>
<br>
<a href="addEmployee.html">Add New Employee</a>
</body>
</html>
