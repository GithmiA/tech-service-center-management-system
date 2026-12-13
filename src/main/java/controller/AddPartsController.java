package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class AddPartsController {

    @FXML
    private Button btnAddPart;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnConfirmAllocation;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private TableColumn<?, ?> colAction;

    @FXML
    private TableColumn<?, ?> colLineTotal;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colQuantity;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private Label lblAvailableStock;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDevice;

    @FXML
    private Label lblLineTotal;

    @FXML
    private Label lblPartsCount;

    @FXML
    private Label lblRepairId;

    @FXML
    private Label lblTotalCost;

    @FXML
    private Label lblTotalParts;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private TableView<?> tblSelectedParts;

    @FXML
    private TextField txtQuantity;

    @FXML
    void addPartOnAction(ActionEvent event) {

    }

    @FXML
    void cancelOnAction(ActionEvent event) {

    }

    @FXML
    void confirmAllocationOnAction(ActionEvent event) {

    }

}
