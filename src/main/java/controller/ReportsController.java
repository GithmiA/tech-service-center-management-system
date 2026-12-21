package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.dto.SparePartsDTO;
import service.ReportsService;

import java.io.IOException;
import java.time.LocalDate;

public class ReportsController {

    @FXML
    private BarChart<?, ?> barRepairStatus;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnGenerate;

    @FXML
    private Button btnRefresh;

    @FXML
    private TableColumn<SparePartsDTO, String> colCurrentStock;

    @FXML
    private TableColumn<SparePartsDTO, String> colPartId;

    @FXML
    private TableColumn<SparePartsDTO, String> colPartName;

    @FXML
    private TableColumn<SparePartsDTO, String> colReorderLevel;

    @FXML
    private TableColumn<SparePartsDTO, String> colStockStatus;

    @FXML
    private DatePicker dateFrom;

    @FXML
    private DatePicker dateTo;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblCurrentDate;

    @FXML
    private Label lblLowStockCount;

    @FXML
    private Label lblLowStockRecords;

    @FXML
    private Label lblServiceRevenue;

    @FXML
    private Label lblTotalRevenue;

    @FXML
    private PieChart pieRepairStatus;

    @FXML
    private TableView<SparePartsDTO> tblLowStock;

    ReportsService service = new ReportsService();

    @FXML
    public void initialize() {
        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colReorderLevel.setCellValueFactory(new PropertyValueFactory<>("reorderLevel"));
        colStockStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colCurrentStock.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));
        lblCurrentDate.setText(LocalDate.now().toString());
        lblLowStockRecords.setText("Showing " + tblLowStock.getItems().size() + "records");
        tblLowStock.setItems(service.loadTable());
    }

    @FXML
    void clearFilters(ActionEvent event) {

    }

    @FXML
    void generateReport(ActionEvent event) {

        LocalDate fromDate = dateFrom.getValue();
        LocalDate toDate = dateTo.getValue();

        if (fromDate != null || toDate != null) {

            lblTotalRevenue.setText(service.getTotalRevenue(fromDate,toDate).toString());
            lblServiceRevenue.setText(service.getTotalServiceChange(fromDate,toDate).toString());
            lblCompletedRepairs.setText(service.getCompletedRepairs(fromDate,toDate).toString());
            lblLowStockCount.setText(service.getSparParts().toString());
        }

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
    void refreshReport(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/reports_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

}
