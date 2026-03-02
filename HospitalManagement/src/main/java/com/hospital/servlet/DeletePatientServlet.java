package com.hospital.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deletePatient")
public class DeletePatientServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "Sathesh@31");

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM patients WHERE id=?");

            ps.setInt(1, Integer.parseInt(id));
            ps.executeUpdate();

            con.close();

            response.sendRedirect("viewPatients");

        } catch (Exception e) {
            response.getWriter().println(e);
        }
    }
}