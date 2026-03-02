		package com.hospital.servlet;
		
		import java.io.IOException;
		import java.io.PrintWriter;
		import java.sql.Connection;
		import java.sql.DriverManager;
		import java.sql.PreparedStatement;
		
		import javax.servlet.ServletException;
		import javax.servlet.annotation.WebServlet;
		import javax.servlet.http.*;
		
		@WebServlet("/addPatient")
		public class AddPatientServlet extends HttpServlet {
		
		    protected void doPost(HttpServletRequest request, HttpServletResponse response)
		            throws ServletException, IOException {
		
		        String name = request.getParameter("name");
		        String age = request.getParameter("age");
		        String disease = request.getParameter("disease");
		        String doctor = request.getParameter("doctor");
		
		        response.setContentType("text/html");
		        PrintWriter out = response.getWriter();
		
		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		
		            Connection con = DriverManager.getConnection(
		            	    "jdbc:mysql://localhost:3306/hospital_db",
		            	    "root",
		            	    "Sathesh@31");
		
		            PreparedStatement ps = con.prepareStatement(
		                "INSERT INTO patients(name, age, disease, doctor) VALUES (?, ?, ?, ?)");
		
		            ps.setString(1, name);
		            ps.setString(2, age);
		            ps.setString(3, disease);
		            ps.setString(4, doctor);
		
		            int rows = ps.executeUpdate();
		
		            if (rows > 0) {
		                out.println("<h3>Patient Added Successfully</h3>");
		            } else {
		                out.println("<h3>Insert Failed</h3>");
		            }
		
		            con.close();
		
		        } catch (Exception e) {
		            out.println(e);
		        }
		    }
		}