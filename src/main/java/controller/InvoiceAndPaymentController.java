package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ToggleGroup;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class InvoiceAndPaymentController {

    @FXML
    private Button btnConfirmPayment;

    @FXML
    private Button btnGenerateInvoice;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnSearch;

    @FXML
    private TableColumn<?, ?> colBrand;

    @FXML
    private TableColumn<?, ?> colCustomerName;

    @FXML
    private TableColumn<?, ?> colDeviceType;

    @FXML
    private TableColumn<?, ?> colLineTotal;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colQuantity;

    @FXML
    private TableColumn<?, ?> colReceivedDate;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colTechnician;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private Label lblAddress;

    @FXML
    private Label lblBalance;

    @FXML
    private Label lblBrand;

    @FXML
    private Label lblChange;

    @FXML
    private Label lblCollectionMessage;

    @FXML
    private Label lblCustomerId;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDeviceType;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblGrandTotal;

    @FXML
    private Label lblInvoiceDate;

    @FXML
    private Label lblInvoiceId;

    @FXML
    private Label lblModel;

    @FXML
    private Label lblPartsTotal;

    @FXML
    private Label lblPaymentMessage;

    @FXML
    private Label lblPaymentStatus;

    @FXML
    private Label lblPhone;

    @FXML
    private Label lblRepairCount;

    @FXML
    private Label lblRepairId;

    @FXML
    private Label lblRepairReceivedDate;

    @FXML
    private Label lblRepairTechnician;

    @FXML
    private Label lblSerialNumber;

    @FXML
    private Label lblSummaryPaid;

    @FXML
    private Label lblSummaryPartsTotal;

    @FXML
    private Label lblSummaryServiceCharge;

    @FXML
    private ToggleGroup paymentMethodGroup;

    @FXML
    private RadioButton rbtnCard;

    @FXML
    private RadioButton rbtnCash;

    @FXML
    private Tab tabCustomerDevice;

    @FXML
    private Tab tabInvoicePayment;

    @FXML
    private TabPane tabPaneDetails;

    @FXML
    private Tab tabRepairParts;

    @FXML
    private TableView<?> tblReadyRepairs;

    @FXML
    private TableView<?> tblRepairParts;

    @FXML
    private TextField txtAmountPaid;

    @FXML
    private TextField txtSearchRepair;

    @FXML
    private TextField txtServiceCharge;

    @FXML
    public void initialize() {

        paymentMethodGroup = new ToggleGroup();

        rbtnCash.setToggleGroup(paymentMethodGroup);
        rbtnCard.setToggleGroup(paymentMethodGroup);

        rbtnCash.setSelected(true);
    }

    @FXML
    void handleConfirmPayment(ActionEvent event) {

    }

    @FXML
    void handleGenerateInvoice(ActionEvent event) {

    }

    @FXML
    void handleRefresh(ActionEvent event) {

    }

    @FXML
    void handleSearch(ActionEvent event) {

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

    public void customerPageOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    public void deviceIntakePageOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/deviceintake_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    public void repairManagementOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    public void sparePartsManagementOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    public void repairPartsAllocationOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairpartsallocation.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    public void repairHistoryOnAction(ActionEvent event) {
    }

    public void reportsOnAction(ActionEvent event) {
    }
}

