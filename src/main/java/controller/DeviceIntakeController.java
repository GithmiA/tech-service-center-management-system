package controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.dto.CustomerDTO;
import model.dto.RepairDTO;
import service.DeviceIntakeService;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DeviceIntakeController {

    @FXML
    private ComboBox<CustomerDTO> cmbCustomer;

    @FXML
    private ComboBox<String> cmbDeviceType;

    @FXML
    private ComboBox<String> cmbTechnician;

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

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/deviceintake_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void registerRepairOnAction(ActionEvent event) {

        String repairId = txtRepairId.getText();
        String customerId = cmbCustomer.getValue().getCustomerId();
        String customerName = cmbCustomer.getValue().getFullName();
        String deviceType = cmbDeviceType.getValue();
        String brand = txtBrand.getText();
        String model = txtModel.getText();
        String serialNumber = txtSerialNumber.getText();
        String fault = txtReportedFault.getText();
        LocalDate receivedDate = dateReceived.getValue();
        LocalDate completion = dateEstimatedCompletion.getValue();
        String technician = cmbTechnician.getValue();
        BigDecimal serviceChange = new BigDecimal(txtEstimatedCharge.getText());

        if ((repairId.trim().isEmpty() && customerId.trim().isEmpty()
                && customerName.trim().isEmpty() && deviceType.trim().isEmpty()
                && brand.trim().isEmpty() && model.trim().isEmpty()
                && serialNumber.trim().isEmpty() && fault.trim().isEmpty()
                && technician.trim().isEmpty()) && (receivedDate == null && completion == null && serviceChange == null) ){

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("TextField is empty!");
            alert.showAndWait();

        } else {
            repairDTO.setRepairId(repairId);
            repairDTO.setCustomerId(customerId);
            repairDTO.setDeviceType(deviceType);
            repairDTO.setBrand(brand);
            repairDTO.setModel(model);
            repairDTO.setSerialNumber(serialNumber);
            repairDTO.setReportedFault(fault);
            repairDTO.setTechnician(technician);
            repairDTO.setEstimatedServiceCharge(serviceChange);
            repairDTO.setEstimatedCompletionDate(completion);
            repairDTO.setReceivedDate(receivedDate);
            repairDTO.setStatus("Received");

            deviceIntakeService.registerDivice(repairDTO);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Customer Added Successfully!");
            alert.showAndWait();
            clearOnAction();

        }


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

    @FXML
    public void initialize() {

        List<CustomerDTO> customerDTOS =  deviceIntakeService.getAllCustomers();
        cmbCustomer.setItems(FXCollections.observableArrayList(customerDTOS));

        cmbDeviceType.getItems().addAll(
                "Mobile Phone",
                "Laptop",
                "Desktop",
                "Tablet",
                "Printer"
        );
        cmbTechnician.getItems().addAll(
                "Technician 01 - Kasun",
                "Technician 02 - Nimal",
                "Technician 03 - Amal",
                "Technician 04 - Sunil"
        );
    }
    void clearOnAction() {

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
}
