package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.app.Util.DBConnection;
/*CREATE TABLE emp (
	    empid NUMBER PRIMARY KEY,
	    ename VARCHAR2(50),
	    salary NUMBER,
	    department VARCHAR2(30)
	);
*/

@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int empid = Integer.parseInt(req.getParameter("empid"));
		String ename = req.getParameter("ename");
		double salary = Double.parseDouble(req.getParameter("salary"));
		String dept = req.getParameter("department");

		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement("INSERT INTO emp VALUES(?,?,?,?)");
			ps.setInt(1, empid);
			ps.setString(2, ename);
			ps.setDouble(3, salary);
			ps.setString(4, dept);
			ps.executeUpdate();

			resp.sendRedirect("viewEmployees.jsp"); // redirect to view page
		} catch (Exception e) {
			//throw new ServletException(e);
			e.printStackTrace();
		}
	}
}
