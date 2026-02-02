package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Clinic;

public class ClinicDAOImpl implements ClinicDAO {

    private Connection connection;
    
    public ClinicDAOImpl(Connection connection) {
        try{
            connection = DatabaseConnectionManager.getConnection();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public int addClinic(Clinic clinic) {
        String sql = "insert into clinic (clinic_name,location,doctor_id,contact_number,established_year) values(?,?,?,?,?)";
        try(PreparedStatement ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,clinic.getClinicName());
            ps.setString(2, clinic.getLocation());
            ps.setInt(3, clinic.getDoctorId());
            ps.setString(4, clinic.getContactNumber());
            ps.setInt(5, clinic.getEstablishedYear());
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                int id = rs.getInt(1);
                clinic.setClinicId(id);
                return id;
            }    
        }catch(SQLException s){
            s.printStackTrace();
        }
        return 0;
    }

    @Override
    public Clinic getClinicById(int clinicId) {
        String sql = "select * from clinic where clinic_id=?";
        Clinic  c= null;
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, clinicId);
            ResultSet rs = ps.executeQuery();
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        

    }

    @Override
    public void updateClinic(Clinic clinic) {
       
    }

    @Override
    public void deleteClinic(int clinicId) {
        
    }

    @Override
    public List<Clinic> getAllClinics() {
       return new ArrayList<>();
    }

}
