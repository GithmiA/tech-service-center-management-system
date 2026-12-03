package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.dto.RepairDTO;
import service.DeviceIntakeService;

import java.io.IOException;

public class DeviceIntakeController {

    @FXML
    private ComboBox<?> cmbCustomer;

    @FXML
    private ComboBox<?> cmbDeviceType;

    @FXML
    private ComboBox<?> cmbTechnician;

    @FXML
    private DatePicker dateEstimatedCompletion;

    @FXML
    private DatePicker dateReceived;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtEstimatedCharge;

    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtRepairId;

    @FXML
    private TextArea txtReportedFault;

    @FXML
    private TextField txtSerialNumber;

    @FXML
    private Button generateButton;

    DeviceIntakeService deviceIntakeService = new DeviceIntakeService();
    RepairDTO repairDTO = new RepairDTO();

    @FXML
    void clearOnAction(ActionEvent event) {

        txtRepairId.clear();
        cmbCustomer.getSelectionModel().clearSelection();
        cmbDeviceType.getSelectionModel().clearSelection();
        cmbTechnician.getSelectionModel().clearSelection();
        txtBrand.clear();
        txtModel.clear();
        txtSerialNumber.clear();
        txtEstimatedCharge.clear();
        txtReportedFault.clear();
        dateReceived.setValue(null);
        dateEstimatedCompletion.setValue(null);
    }

    @FXML
    void registerRepairOnAction(ActionEvent event) {

    }

    public void dashboardOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/maindashboard_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    public void customerOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }
    @FXML
    public void generateRepairIdOnAction(ActionEvent event) {
        String generatedId = deviceIntakeService.generateRepairId(true);

        txtRepairId.setText(generatedId);
    }
}
