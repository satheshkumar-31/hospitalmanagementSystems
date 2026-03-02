package com.hospital.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.hospital.model.Patient;
import com.hospital.util.DBConnection;

public class PatientDAO {

    public void addPatient(Patient p) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patient(name,age,disease,doctor) VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getDisease());
            ps.setString(4, p.getDoctor());

            ps.executeUpdate();

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}