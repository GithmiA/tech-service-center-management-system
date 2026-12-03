package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.dto.RepairDTO;
import service.RepairManagementService;

import java.io.IOException;

public class RepairManagementController {

    @FXML
    private Button btnClear;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private ComboBox<?> cmbTechnician;

    @FXML
    private TableColumn<RepairDTO, Void> colAction;

    @FXML
    private TableColumn<RepairDTO, String> colCustomer;

    @FXML
    private TableColumn<RepairDTO, String> colDevice;

    @FXML
    private TableColumn<RepairDTO, String> colReceivedDate;

    @FXML
    private TableColumn<RepairDTO, String> colRepairId;

    @FXML
    private TableColumn<RepairDTO, String> colStatus;

    @FXML
    private TableColumn<RepairDTO, String> colTechnician;

    @FXML
    private Label lblTotalRepairs;

    @FXML
    private TableView<RepairDTO> tblRepairs;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtCustomerName;

    @FXML
    private TextField txtDeviceType;

    @FXML
    private TextArea txtDiagnosis;

    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtRepairId;

    @FXML
    private TextArea txtReportedFault;

    @FXML
    private TextField txtSearch;

    @FXML
    private TextField txtServiceCharge;

    @FXML
    private TextArea txtTechnicianNotes;

    RepairManagementService repairManagementService = new RepairManagementService();
    RepairDTO repairDTO = new RepairDTO();

    @FXML
    public void initialize() {

        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        setUpActionColumn();
        tblRepairs.setItems(repairManagementService.loadTable());
    }

    private void setUpActionColumn() {

    }

    @FXML
    void clearOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void customerOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void dashboardOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/maindashboard_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void deviceIntakeOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/deviceintake_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void logoutOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/login_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void partsAllocationOnAction(ActionEvent event) {

    }

    @FXML
    void paymentOnAction(ActionEvent event) {

    }

    @FXML
    void refreshOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void repairHistoryOnAction(ActionEvent event) {

    }

    @FXML
    void reportsOnAction(ActionEvent event) {

    }

    @FXML
    void spairPartsManagementOnAction(ActionEvent event) {

    }

    @FXML
    void updateRepairOnAction(ActionEvent event) {

    }

}
