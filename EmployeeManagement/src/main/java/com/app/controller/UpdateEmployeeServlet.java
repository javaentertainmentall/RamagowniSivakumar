package com.app.controller;

import java.io.*;
import java.sql.*;
import com.app.Util.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int empid = Integer.parseInt(req.getParameter("empid"));
		String ename = req.getParameter("ename");
		double salary = Double.parseDouble(req.getParameter("salary"));
		String dept = req.getParameter("department");

		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement("UPDATE emp SET ename=?, salary=?, department=? WHERE empid=?");
			ps.setString(1, ename);
			ps.setDouble(2, salary);
			ps.setString(3, dept);
			ps.setInt(4, empid);
			ps.executeUpdate();

			resp.sendRedirect("viewEmployees.jsp");
		} catch (Exception e) {
			throw new ServletException(e);
		}
	}
}
