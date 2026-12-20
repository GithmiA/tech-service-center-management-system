package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.dto.RepairAllocationDTO;
import model.dto.RepairDTO;
import service.RepairHistoryService;

import java.io.IOException;

public class RepairHistoryController {

    @FXML
    private Button btnClear;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnSearch;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private TableColumn<RepairAllocationDTO, Void> colAction;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colBrand;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colCompletedDate;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colCustomerName;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colDevice;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colFinalStatus;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colInvoiceTotal;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colReceivedDate;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colRepairId;

    @FXML
    private DatePicker dateFrom;

    @FXML
    private DatePicker dateTo;

    @FXML
    private Label lblCancelled;

    @FXML
    private Label lblCompleted;

    @FXML
    private Label lblCurrentDate;

    @FXML
    private Label lblRecordCount;

    @FXML
    private Label lblTotalRepairs;

    @FXML
    private TableView<RepairAllocationDTO> tblRepairHistory;

    @FXML
    private TextField txtSearchRepairId;

    RepairHistoryService service = new RepairHistoryService();
    RepairHistoryViewController controller = new RepairHistoryViewController();

    @FXML
    public void initialize() {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colCompletedDate.setCellValueFactory(new PropertyValueFactory<>("estimatedCompletionDate"));
        colFinalStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colInvoiceTotal.setCellValueFactory(new PropertyValueFactory<>("totalCost"));

        tblRepairHistory.setItems(service.loadTable());
        setUpActionColumn();
        int count = tblRepairHistory.getItems().size();
        lblRecordCount.setText("Showing " + count +" records");

        cmbStatus.getItems().addAll(
                "Received",
                "Diagnosing",
                "In Progress",
                "Ready for Collection",
                "Collected",
                "Cancelled"
        );
    }

    private void setUpActionColumn() {

        colAction.setCellFactory(column ->new TableCell<RepairAllocationDTO,Void>(){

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

                    RepairAllocationDTO dto =  getTableView().getItems().get(getIndex());

                    try {
                        FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/view/repairhistoryview_page.fxml")
                        );

                        Parent root = loader.load();

                        RepairHistoryViewController controller = loader.getController();

                        controller.getAllDetails(dto);

                        Stage stage = new Stage();
                        stage.setScene(new Scene(root));
                        stage.setTitle("Add Spare Parts");

                        stage.initModality(Modality.APPLICATION_MODAL);
                        stage.showAndWait();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }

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
    void clearFilters(ActionEvent event) {


    }

    @FXML
    void logout(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/login_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void navigateCustomers(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void navigateDashboard(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/maindashboard_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateDeviceIntake(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/deviceintake_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateInvoice(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/invoiceandpayment_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateRepairHistory(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairhistory_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateRepairManagement(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateRepairParts(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairpartsallocation.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateReports(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/reports_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void navigateSpareParts(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void refreshRepairHistory(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairhistory_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void searchRepairHistory(ActionEvent event) {

    }

}
