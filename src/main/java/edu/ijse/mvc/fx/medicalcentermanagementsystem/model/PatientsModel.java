package edu.ijse.mvc.fx.medicalcentermanagementsystem.model;

import edu.ijse.mvc.fx.medicalcentermanagementsystem.db.DBConnection;
import edu.ijse.mvc.fx.medicalcentermanagementsystem.dto.PatientsDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientsModel {

    public static String addPatients(PatientsDTO patientsDTO) throws SQLException, ClassNotFoundException {

        Connection connection = DBConnection.getInstance().getConnection();
        String sql  = "INSERT INTO patient VALUES (?,?,?,?,?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1,patientsDTO.getPatientsId());
        pstm.setString(2,patientsDTO.getName());
        pstm.setInt(3,patientsDTO.getAge());
        pstm.setString(4,patientsDTO.getGender());
        pstm.setString(5,patientsDTO.getAddress());

        return pstm.executeUpdate() > 0 ? "Patient Saved Successfully" : "Patients Save Failed";

    }

    public static String updatePatients(PatientsDTO patientsDTO) throws  SQLException, ClassNotFoundException{

        Connection connection = DBConnection.getInstance().getConnection();
        String sql  = "UPDATE patient SET name = ? , age = ?, gender = ?, address= ? WHERE patient_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1,patientsDTO.getName());
        pstm.setInt(2,patientsDTO.getAge());
        pstm.setString(3,patientsDTO.getGender());
        pstm.setString(4,patientsDTO.getAddress());
        pstm.setInt(5,patientsDTO.getPatientsId());

        return pstm.executeUpdate() > 0 ? "Patient Updated Successfully" : "Patient Updated Failed";

    }

    public static String deletePatient(Integer patientsId) throws SQLException, ClassNotFoundException {

        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM patient WHERE patient_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1,patientsId);

        return pstm.executeUpdate() > 0 ? "Patient Deleted Successfully" : "Patient Deleted Failed";

    }

    public static ObservableList<PatientsDTO> getAllPatients() throws SQLException, ClassNotFoundException {

        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM patient";
        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet rs = pstm.executeQuery();

        ObservableList<PatientsDTO> list = FXCollections.observableArrayList();

        while (rs.next()) {
            list.add(new PatientsDTO(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("address")
            ));
        }
        return list;
    }
    public static PatientsDTO getPatientById(int id) throws Exception {
        Connection con = DBConnection.getInstance().getConnection();
        PreparedStatement stm = con.prepareStatement("SELECT * FROM patient WHERE patient_id=?");
        stm.setInt(1, id);
        ResultSet rs = stm.executeQuery();
        if (rs.next()) {
            return new PatientsDTO(
                    rs.getInt("patient_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("address")
            );
        } else {
            return null;
        }
    }



}
