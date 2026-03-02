package com.hospital.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/editPatient")
public class EditPatientServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "Sathesh@31");

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM patients WHERE id=?");

            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<h2>Edit Patient</h2>");
                out.println("<form action='updatePatient' method='post'>");

                out.println("<input type='hidden' name='id' value='" + rs.getInt("id") + "'>");

                out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'><br><br>");
                out.println("Age: <input type='number' name='age' value='" + rs.getInt("age") + "'><br><br>");
                out.println("Disease: <input type='text' name='disease' value='" + rs.getString("disease") + "'><br><br>");
                out.println("Doctor: <input type='text' name='doctor' value='" + rs.getString("doctor") + "'><br><br>");

                out.println("<input type='submit' value='Update Patient'>");
                out.println("</form>");
            }

            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }
}