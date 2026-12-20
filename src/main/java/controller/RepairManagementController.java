package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.dto.RepairDTO;
import service.RepairManagementService;

import java.io.IOException;
import java.math.BigDecimal;

public class RepairManagementController {

    @FXML
    private Button btnClear;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private TextField txtTechnician;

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

        cmbStatus.getItems().addAll(
                "Received",
                "Diagnosing",
                "In Progress",
                "Ready for Collection",
                "Collected",
                "Cancelled"
        );

        setUpActionColumn();
        tblRepairs.setItems(repairManagementService.loadTable());
    }

    @FXML
    void updateRepairOnAction(ActionEvent event) {

        String diagnosis = txtDiagnosis.getText();
        BigDecimal serviceCharge = new BigDecimal(txtServiceCharge.getText());
        String status = cmbStatus.getValue();
        String technicianNote = txtTechnicianNotes.getText();

        repairDTO.setTechnicianNotes(technicianNote);
        repairDTO.setDiagnosis(diagnosis);
        repairDTO.setStatus(status);
        repairDTO.setEstimatedServiceCharge(serviceCharge);
        repairDTO.setRepairId(txtRepairId.getText());

        if(repairManagementService.updateRepairDevice(repairDTO)) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Repair Updated Successfully!");
            alert.showAndWait();

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Unable to Update Repair!");
            alert.showAndWait();
        }

    }


    private void setUpActionColumn() {
        colAction.setCellFactory(column ->new TableCell<RepairDTO,Void>(){

            private final Button viewButton = new Button("View");
            private final HBox button = new HBox(5);

            {
                button.getChildren().addAll(viewButton);
                viewButton.setStyle(
                        "-fx-background-color: #0D6EFD;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );

                viewButton.setOnAction(event -> {
                   RepairDTO repairDTO1 =  getTableView().getItems().get(getIndex());

                   txtRepairId.setText(repairDTO1.getRepairId());
                   txtCustomerName.setText(repairDTO1.getCustomerName());
                   txtBrand.setText(repairDTO1.getBrand());
                   txtModel.setText(repairDTO1.getModel());
                   txtDeviceType.setText(repairDTO1.getDeviceType());
                   txtReportedFault.setText(repairDTO1.getReportedFault());
                   txtServiceCharge.setText(repairDTO1.getEstimatedServiceCharge().toString());
                   txtTechnician.setText(repairDTO1.getTechnician());
                   cmbStatus.setValue(repairDTO1.getStatus());
                   txtTechnicianNotes.setText(repairDTO1.getTechnicianNotes());
                   txtDiagnosis.setText(repairDTO1.getDiagnosis());
                });
            }
            @Override
            protected void updateItem(Void item,boolean empty){
                super.updateItem(item,empty);
                if(empty){
                    setGraphic(null);
                }else {
                    setGraphic(button);
                }
            }
        });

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
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairpartsallocation.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void paymentOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/invoiceandpayment_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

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
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairhistory_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void reportsOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/reports_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void spairPartsManagementOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }


}
