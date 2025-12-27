package edu.ijse.mvc.fx.medicalcentermanagementsystem.controller;

import edu.ijse.mvc.fx.medicalcentermanagementsystem.dto.PatientsDTO;
import edu.ijse.mvc.fx.medicalcentermanagementsystem.model.PatientsModel;
import javafx.collections.ObservableList;

public class PatientsController {

    //private PatientsModel patientsModel = new PatientsModel();

    public String addPatient(PatientsDTO patientsDTO) throws Exception{
        return PatientsModel.addPatients(patientsDTO);
    }

    public String deletePatient(Integer id) throws Exception {
        return PatientsModel.deletePatient(id);
    }
    
    public String updatePatient(PatientsDTO patientsDTO)throws Exception{
        return PatientsModel.updatePatients(patientsDTO);
    }

    public ObservableList<PatientsDTO> getAllPatients() throws Exception {
        return PatientsModel.getAllPatients();
    }

    public PatientsDTO getPatientById(int id) throws Exception {
        return PatientsModel.getPatientById(id);
    }



}
