package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.dto.RepairAllocationDTO;
import model.dto.RepairDTO;
import model.dto.RepairPartsDTO;
import service.InvoiceAndPaymentService;

import java.io.IOException;
import java.math.BigDecimal;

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
    private TableColumn<RepairAllocationDTO, String> colBrand;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colCustomerName;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colDeviceType;

    @FXML
    private TableColumn<RepairPartsDTO, String> colLineTotal;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPartId;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPartName;

    @FXML
    private TableColumn<RepairPartsDTO, String> colQuantity;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colReceivedDate;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colRepairId;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colStatus;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colTechnician;

    @FXML
    private TableColumn<RepairAllocationDTO, Void> colAction;

    @FXML
    private TableColumn<RepairPartsDTO, String> colUnitPrice;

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
    private TableView<RepairAllocationDTO> tblReadyRepairs;

    @FXML
    private TableView<RepairPartsDTO> tblRepairParts;

    @FXML
    private TextField txtAmountPaid;

    @FXML
    private TextField txtSearchRepair;

    @FXML
    private TextField txtServiceCharge;

    String invoiceId = null;

    InvoiceAndPaymentService service = new InvoiceAndPaymentService();

    @FXML
    public void initialize() {

        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colDeviceType.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));
        colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        tblReadyRepairs.setItems(service.getAllReadyRepair());

        paymentMethodGroup = new ToggleGroup();

        rbtnCash.setToggleGroup(paymentMethodGroup);
        rbtnCard.setToggleGroup(paymentMethodGroup);

        rbtnCash.setSelected(true);
        
        setUpActionColumn();

        txtAmountPaid.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    lblSummaryPaid.setText(newValue);

                    calculateBalance(newValue,lblGrandTotal.getText());
                }
        );

        tabPaneDetails.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldtab, newtab) -> {
            if (newtab == tabInvoicePayment) {

                if (invoiceId == null) {
                    generateInvoiceId();
                }
            }
        }));
    }

    private void generateInvoiceId() {

        service.genarateInviceId();
    }


    private void calculateBalance(String newValue, String grandTotal) {

        if (newValue == null || newValue.isBlank()) {
            newValue = "0.00";
        }

        if (grandTotal == null || grandTotal.isBlank()) {
            grandTotal = "0.00";
        }

        BigDecimal balance = service.calculateBalance(newValue,grandTotal);
        lblBalance.setText(balance.toString());

        if(balance.signum() >=  0) {
            lblPaymentStatus.setText("Full Payment");
        } else {
            lblPaymentStatus.setText("Pending");
        }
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
                    RepairAllocationDTO repairAllocationDTO =  getTableView().getItems().get(getIndex());

                    lblCustomerId.setText(repairAllocationDTO.getCustomerId());
                    lblCustomerName.setText(repairAllocationDTO.getFullName());
                    lblPhone.setText(repairAllocationDTO.getPhoneNumber());
                    lblEmail.setText(repairAllocationDTO.getEmail());
                    lblAddress.setText(repairAllocationDTO.getAddress());
                    lblDeviceType.setText(repairAllocationDTO.getDeviceType());
                    lblBrand.setText(repairAllocationDTO.getBrand());
                    lblModel.setText(repairAllocationDTO.getModel());
                    lblSerialNumber.setText(repairAllocationDTO.getSerialNumber());

                    setUpRepairAndSparePartsDetails(repairAllocationDTO);

                });
            }

            public void setUpRepairAndSparePartsDetails(RepairAllocationDTO repairAllocationDTO) {
                        loadRepairParts(repairAllocationDTO);
                        loadPaymentDetails(repairAllocationDTO);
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

    private void loadPaymentDetails(RepairAllocationDTO repairAllocationDTO) {
    }

    private void loadRepairParts(RepairAllocationDTO repairAllocationDTO) {

        lblRepairId.setText(repairAllocationDTO.getRepairId());
        lblRepairTechnician.setText(repairAllocationDTO.getTechnician());
        lblRepairReceivedDate.setText(repairAllocationDTO.getReceivedDate().toString());
        txtServiceCharge.setText(repairAllocationDTO.getEstimatedServiceCharge().toString());
        lblSummaryServiceCharge.setText(repairAllocationDTO.getEstimatedServiceCharge().toString());

        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));

        tblRepairParts.setItems(service.loadSparePartsTable(repairAllocationDTO.getRepairId()));
        BigDecimal totalLineCost =  service.getTotalLineCost(repairAllocationDTO.getRepairId());
        lblSummaryPartsTotal.setText(totalLineCost.toString());
        lblPartsTotal.setText(totalLineCost.toString());
        lblGrandTotal.setText(calculateGrandTotal(repairAllocationDTO.getEstimatedServiceCharge(),totalLineCost).toString());
    }

    private BigDecimal calculateGrandTotal(BigDecimal estimatedServiceCharge, BigDecimal totalLineCost) {
        return estimatedServiceCharge.add(totalLineCost);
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

