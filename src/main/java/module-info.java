module edu.ijse.mvc.fx.medicalcentermanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    requires javafx.base;
    requires javafx.graphics;
    //requires edu.ijse.mvc.fx.medicalcentermanagementsystem;


    exports edu.ijse.mvc.fx.medicalcentermanagementsystem.dto;
    exports edu.ijse.mvc.fx.medicalcentermanagementsystem.model;
    exports edu.ijse.mvc.fx.medicalcentermanagementsystem.view;

    opens edu.ijse.mvc.fx.medicalcentermanagementsystem to javafx.graphics, javafx.fxml;
    opens edu.ijse.mvc.fx.medicalcentermanagementsystem.view to javafx.fxml;
    opens edu.ijse.mvc.fx.medicalcentermanagementsystem.dto to javafx.base;
}
