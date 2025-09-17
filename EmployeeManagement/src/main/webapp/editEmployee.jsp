<%@ page import="java.sql.*,com.app.Util.DBConnection" %>
<%
    int empid = Integer.parseInt(request.getParameter("empid"));
    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM emp WHERE empid=?");
    ps.setInt(1, empid);
    ResultSet rs = ps.executeQuery();
    rs.next();
%>
<html>
<head><title>Edit Employee</title></head>
<body>
<h2>Edit Employee</h2>
<form action="UpdateEmployeeServlet" method="post">
    <input type="hidden" name="empid" value="<%= rs.getInt("empid") %>">
    Name: <input type="text" name="ename" value="<%= rs.getString("ename") %>"><br>
    Salary: <input type="text" name="salary" value="<%= rs.getDouble("salary") %>"><br>
    Department: <input type="text" name="department" value="<%= rs.getString("department") %>"><br>
    <input type="submit" value="Update Employee">
</form>
</body>
</html>
<%
    con.close();
%>

