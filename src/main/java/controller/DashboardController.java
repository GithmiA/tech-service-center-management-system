package controller;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DashboardController {

    @FXML
    private BarChart<?, ?> barMonthlyRevenue;

    @FXML
    private ComboBox<?> cmbRevenueYear;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDate;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colFault;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private Label lblActiveRepairs;

    @FXML
    private Label lblDate;

    @FXML
    private Label lblLowStock;

    @FXML
    private Label lblReadyRepairs;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private PieChart pieRepairStatus;

    @FXML
    private TableView<?> tblRecentRepairs;

}
