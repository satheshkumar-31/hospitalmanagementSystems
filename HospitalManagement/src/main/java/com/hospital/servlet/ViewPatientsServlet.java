package com.hospital.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/viewPatients")
public class ViewPatientsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Patient List</h2>");
        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Age</th><th>Disease</th><th>Doctor</th><th>Action</th></tr>");        	
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
            	    "jdbc:mysql://localhost:3306/hospital_db",
            	    "root",
            	    "Sathesh@31");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patients");

            while (rs.next()) {
            	out.println("<tr>");
            	out.println("<td>" + rs.getInt("id") + "</td>");
            	out.println("<td>" + rs.getString("name") + "</td>");
            	out.println("<td>" + rs.getInt("age") + "</td>");
            	out.println("<td>" + rs.getString("disease") + "</td>");
            	out.println("<td>" + rs.getString("doctor") + "</td>");
            	out.println("<td>");
            	out.println("<a href='editPatient?id=" + rs.getInt("id") + "'>Edit</a> | ");
            	out.println("<a href='deletePatient?id=" + rs.getInt("id") + "'>Delete</a>");
            	out.println("</td>");
            	out.println("</tr>");;
            }

            out.println("</table>");
            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }
}