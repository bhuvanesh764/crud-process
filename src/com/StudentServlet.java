package com;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

public class StudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null) action = "list";

        switch (action) {
            case "delete":
                deleteStudent(req, res);
                break;
            default:
                listStudents(req, res);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action.equals("insert")) {
            insertStudent(req, res);
        } else if (action.equals("update")) {
            updateStudent(req, res);
        }
    }

    private void insertStudent(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(name, age, course) VALUES(?,?,?)"
            );

            ps.setString(1, req.getParameter("name"));
            ps.setInt(2, Integer.parseInt(req.getParameter("age")));
            ps.setString(3, req.getParameter("course"));

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        res.sendRedirect("index.jsp");
    }

    private void updateStudent(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE students SET name=?, age=?, course=? WHERE id=?"
            );

            ps.setString(1, req.getParameter("name"));
            ps.setInt(2, Integer.parseInt(req.getParameter("age")));
            ps.setString(3, req.getParameter("course"));
            ps.setInt(4, Integer.parseInt(req.getParameter("id")));

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        res.sendRedirect("index.jsp");
    }

    private void deleteStudent(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM students WHERE id=?"
            );

            ps.setInt(1, Integer.parseInt(req.getParameter("id")));
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        res.sendRedirect("index.jsp");
    }

    private void listStudents(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            req.setAttribute("students", rs);
            RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
            rd.forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
