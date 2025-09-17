package com.app.controller;


import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

import com.app.Util.DBConnection;
@WebServlet("/DeleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int empid = Integer.parseInt(req.getParameter("empid"));

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM emp WHERE empid=?");
            ps.setInt(1, empid);
            ps.executeUpdate();

            resp.sendRedirect("viewEmployees.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

