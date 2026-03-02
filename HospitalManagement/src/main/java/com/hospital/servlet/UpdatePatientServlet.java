package com.hospital.servlet;

import java.io.IOException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/updatePatient")
public class UpdatePatientServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String disease = request.getParameter("disease");
        String doctor = request.getParameter("doctor");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "Sathesh@31");

            PreparedStatement ps = con.prepareStatement(
                "UPDATE patients SET name=?, age=?, disease=?, doctor=? WHERE id=?");

            ps.setString(1, name);
            ps.setString(2, age);
            ps.setString(3, disease);
            ps.setString(4, doctor);
            ps.setInt(5, Integer.parseInt(id));

            ps.executeUpdate();
            con.close();

            response.sendRedirect("viewPatients");

        } catch (Exception e) {
            response.getWriter().println(e);
        }
    }
}