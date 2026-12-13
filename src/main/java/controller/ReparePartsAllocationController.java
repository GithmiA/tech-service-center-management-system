package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ReparePartsAllocationController {

    @FXML
    private Button btnAddPart;

    @FXML
    private Button btnConfirmAllocation;

    @FXML
    private ComboBox<?> cmbRepairId;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colLineTotal;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colPartsCount;

    @FXML
    private TableColumn<?, ?> colQuantity;

    @FXML
    private TableColumn<?, ?> colRemoveAction;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colTotalCost;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private TableColumn<?, ?> colViewAction;

    @FXML
    private Label lblTotalCost;

    @FXML
    private Label lblTotalParts;

    @FXML
    private TableView<?> tblAllocatedParts;

    @FXML
    private TableView<?> tblRepairAllocations;

    @FXML
    private TextField txtAvailableStock;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtSearchParts;

    @FXML
    private TextField txtUnitPrice;

    @FXML
    void addPartOnAction(ActionEvent event) {

    }

    @FXML
    void confirmAllocationOnAction(ActionEvent event) {

    }

    @FXML
    void customerOnAction(ActionEvent event) {

    }

    @FXML
    void dashboardOnAction(ActionEvent event) {

    }

    @FXML
    void deviceIntakeOnAction(ActionEvent event) {

    }

    @FXML
    void logoutOnAction(ActionEvent event) {

    }

    @FXML
    void paymentOnAction(ActionEvent event) {

    }

    @FXML
    void refreshOnAction(ActionEvent event) {

    }

    @FXML
    void repairHistoryOnAction(ActionEvent event) {

    }

    @FXML
    void repairManagementOnAction(ActionEvent event) {

    }

    @FXML
    void reportsOnAction(ActionEvent event) {

    }

    @FXML
    void spairPartsManagementOnAction(ActionEvent event) {

    }

}
