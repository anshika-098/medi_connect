package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Patient;

public class PatientDAOImpl implements PatientDAO{

    private Connection connection;

    public PatientDAOImpl() {
        try{
            connection = DatabaseConnectionManager.getConnection();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public int addPatient(Patient patient) {
        String sql ="insert into patient(full_name,date_of_birth,contact_number,email,address) values(?,?,?,?,?)";
        try(PreparedStatement ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,patient.getFullName());
            ps.setDate(2,new Date(patient.getDateOfBirth().getTime()));
            ps.setString(3, patient.getContactNumber());
            ps.setString(4,patient.getEmail());
            ps.setString(5, patient.getAddress());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                int id = rs.getInt(1);
                patient.setPatientId(id);
                return id;
            }
        }catch(SQLException s){
            s.printStackTrace();
        }
        return 0;
    }   

    @Override
    public Patient getPatientById(int patientId) {
        String sql = "select * from patient where patient_id=?";
        Patient p = null;
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int id = rs.getInt("patient_id");
                String fname = rs.getString("full_name");
                Date date = rs.getDate("date_of_birth");
                String number = rs.getString("contact_number");
                String email = rs.getString("email");
                String address = rs.getString("address");
                p = new Patient(id,fname,date,number,email,address);
                return p;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return p;

    }

    @Override
    public void updatePatient(Patient patient) {
        String sql = "update patient set full_name=?,date_of_birth=?,contact_number=?,email=?,address=? where patient_id=?";
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1,patient.getFullName());
            ps.setDate(2,new Date(patient.getDateOfBirth().getTime()));
            ps.setString(3, patient.getContactNumber());
            ps.setString(4,patient.getEmail());
            ps.setString(5, patient.getAddress());
            ps.setInt(6, patient.getPatientId());
            ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void deletePatient(int patientId) {
        String sql = "delete from patient where patient_id=?";
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, patientId);
            ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Patient> getAllPatients() {
        String sql = "select * from patient";
        List<Patient> pList = new ArrayList<>();
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("patient_id");
                String fname = rs.getString("full_name");
                Date date = rs.getDate("date_of_birth");
                String number = rs.getString("contact_number");
                String email = rs.getString("email");
                String address = rs.getString("address");
                Patient pa = new Patient(id,fname,date,number,email,address);
                pList.add(pa);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return pList;
    }

}
