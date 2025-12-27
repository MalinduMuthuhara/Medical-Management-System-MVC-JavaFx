package edu.ijse.mvc.fx.medicalcentermanagementsystem.view;

import edu.ijse.mvc.fx.medicalcentermanagementsystem.controller.PatientsController;
import edu.ijse.mvc.fx.medicalcentermanagementsystem.dto.PatientsDTO;
import edu.ijse.mvc.fx.medicalcentermanagementsystem.model.PatientsModel;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManagePatientsController {

    private final PatientsController patientsController = new PatientsController();

    @FXML
    private TextField addressTxt;

    @FXML
    private TextField ageTxt;

    @FXML
    private TableColumn<PatientsDTO, String> colAddress;

    @FXML
    private TableColumn<PatientsDTO, Integer> colAge;

    @FXML
    private TableColumn<PatientsDTO, String> colGender;

    @FXML
    private TableColumn<PatientsDTO, Integer> colId;

    @FXML
    private TableColumn<PatientsDTO, String> colName;

    @FXML
    private Button deleteBtn;

    @FXML
    private TableView<PatientsDTO> detailsTable;

    @FXML
    private ComboBox<String> genderPicker;

    @FXML
    private TextField idTxt;

    @FXML
    private TextField nameTxt;

    @FXML
    private Button resetBtn;

    @FXML
    private Button saveBtn;

    @FXML
    private Button updateBtn;



    @FXML
    void navigateDelete(ActionEvent event) {
        try {
            // Check if ID field is empty
            String idText = idTxt.getText().trim();
            if (idText.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please Enter Patient ID to Delete ! ").show();
                return;
            }

            Integer patientId = Integer.parseInt(idText);

            // Call the PatientsController to delete
            String response = patientsController.deletePatient(patientId);

            // Show feedback
            new Alert(Alert.AlertType.INFORMATION, response).show();

            loadTable();
            navigateReset(event);

            // Optionally refresh table if you're showing patients in TableView


        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Patient ID Must Be a Number!").show();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error Deleting Patient : " + e.getMessage()).show();
        }

    }

    @FXML
    void navigateReset(ActionEvent event) {
        idTxt.clear();
        nameTxt.clear();
        ageTxt.clear();
        genderPicker.getSelectionModel().clearSelection();
        addressTxt.clear();
    }

    @FXML
    void navigateSave(ActionEvent event) {
        try {
            PatientsDTO patientsDTO = new PatientsDTO(
              Integer.parseInt(idTxt.getText()),
              nameTxt.getText(),
              Integer.parseInt(ageTxt.getText()),
              genderPicker.getValue(),
              addressTxt.getText()
            );
            String rsp = patientsController.addPatient(patientsDTO);
            new Alert(Alert.AlertType.INFORMATION,rsp).show();
            loadTable();
            navigateReset(event);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR,e.getMessage()).show();
        }
    }
    @FXML
    void idTxtOnEnter(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            try {
                String idText = idTxt.getText().trim();
                if (idText.isEmpty()) {
                    new Alert(Alert.AlertType.WARNING, "Please enter Patient ID").show();
                    return;
                }

                int patientId = Integer.parseInt(idText);
                PatientsDTO dto = patientsController.getPatientById(patientId);

                if (dto != null) {
                    nameTxt.setText(dto.getName());
                    ageTxt.setText(String.valueOf(dto.getAge()));
                    genderPicker.setValue(dto.getGender());
                    addressTxt.setText(dto.getAddress());
                } else {
                    new Alert(Alert.AlertType.INFORMATION, "No patient found with ID " + patientId).show();
                    navigateReset(null);
                }

            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Patient ID must be a number!").show();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Error fetching patient: " + e.getMessage()).show();
            }
        }
    }


    @FXML
    void navigateUpdate(ActionEvent event) {
        try {
            String idText = idTxt.getText().trim();
            if (idText.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please enter Patient ID to update!").show();
                return;
            }

            PatientsDTO dto = new PatientsDTO(
                    Integer.parseInt(idTxt.getText()),
                    nameTxt.getText(),
                    Integer.parseInt(ageTxt.getText()),
                    genderPicker.getValue(),
                    addressTxt.getText()
            );

            String response = patientsController.updatePatient(dto);
            new Alert(Alert.AlertType.INFORMATION, response).show();

            loadTable();
            navigateReset(event);

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Patient ID and Age Must be Numbers!").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error Updating Patient: " + e.getMessage()).show();
        }
    }

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("patientsId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        loadTable();
    }
    private void loadTable() {
        try {
            ObservableList<PatientsDTO> list = patientsController.getAllPatients();
            detailsTable.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




}
