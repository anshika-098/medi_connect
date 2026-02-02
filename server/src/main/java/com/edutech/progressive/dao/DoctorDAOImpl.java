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
import com.edutech.progressive.entity.Doctor;

public class DoctorDAOImpl implements DoctorDAO {

    private Connection connection;

    public DoctorDAOImpl() {
        try{
            connection = DatabaseConnectionManager.getConnection();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    @Override
    public int addDoctor(Doctor doctor) {
        String sql = "insert into doctor (full_name,specialty,contact_number,email,years_of_experience) values(?,?,?,?,?)";
        try(PreparedStatement ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getSpecialty());
            ps.setString(3, doctor.getContactNumber());
            ps.setString(4,doctor.getEmail());
            ps.setInt(5, doctor.getYearsOfExperience());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                int id = rs.getInt(1);
                doctor.setDoctorId(id);
                return id;
            }

        }catch(SQLException s){
            s.printStackTrace();
        }
        return 0;
    }

    @Override
    public Doctor getDoctorById(int doctorId) {
        String sql = "select * from doctor where doctor_id=?";
        Doctor d = null;
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int id = rs.getInt("doctor_id");
                String fname = rs.getString("full_name");
                String spcl = rs.getString("specialty");
                String number = rs.getString("contact_number");
                String email = rs.getString("email");
                int yoe = rs.getInt("years_of_experience");
                d = new Doctor(id,fname,spcl,number,email,yoe);
                return d;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return d;
    }

    @Override
    public void updateDoctor(Doctor doctor) {
        String sql = "update doctor set full_name=?,specialty=?,contact_number=?,email=?,years_of_experience=? where doctor_id=?";
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getSpecialty());
            ps.setString(3, doctor.getContactNumber());
            ps.setString(4,doctor.getEmail());
            ps.setInt(5, doctor.getYearsOfExperience());
            ps.setInt(5, doctor.getDoctorId());
            ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void deleteDoctor(int doctorId) {
        String sql = "delete from doctor where doctor_id=?";
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, doctorId);
            ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Doctor> getAllDoctors() {
        String sql = "select * from doctor";
        List<Doctor> dList = new ArrayList<>();
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("doctor_id");
                String fname = rs.getString("full_name");
                String spcl = rs.getString("specialty");
                String number = rs.getString("contact_number");
                String email = rs.getString("email");
                int yoe = rs.getInt("years_of_experience");
                Doctor doc = new Doctor(id,fname,spcl,number,email,yoe);
                dList.add(doc);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return dList;
    }

    
}
