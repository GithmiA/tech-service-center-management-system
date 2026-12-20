package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.dto.InvoicePaymentDTO;
import model.dto.RepairAllocationDTO;
import model.dto.RepairPartsDTO;
import service.RepairHistoryService;
import service.RepairHistoryViewService;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RepairHistoryViewController {

    @FXML
    private Button btnClose;

    @FXML
    private TableColumn<RepairPartsDTO, String> colLineTotal;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPartId;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPartName;

    @FXML
    private TableColumn<RepairPartsDTO, String> colQuantity;

    @FXML
    private TableColumn<RepairPartsDTO, String> colUnitPrice;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPaymentId;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPaymentDate;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPaymentMethod;

    @FXML
    private TableColumn<RepairPartsDTO, String> colAmountPaid;

    @FXML
    private TableColumn<RepairPartsDTO, String> colChange;

    @FXML
    private Label lblAddress;

    @FXML
    private Label lblBalance;

    @FXML
    private Label lblBrand;

    @FXML
    private Label lblCustomerId;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDeviceType;

    @FXML
    private Label lblDiagnosis;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblEstimatedDate;

    @FXML
    private Label lblGrandTotal;

    @FXML
    private Label lblInvoiceDate;

    @FXML
    private Label lblInvoiceId;

    @FXML
    private Label lblPartTotal;

    @FXML
    private Label lblServiceCharge;

    @FXML
    private Label lblModel;

    @FXML
    private Label lblPartsTotal;

    @FXML
    private Label lblPaymentMethod;

    @FXML
    private Label lblServiceChange;

    @FXML
    private Label lblPaymentStatus;

    @FXML
    private Label lblPhone;

    @FXML
    private Label lblReceivedDate;

    @FXML
    private Label lblRepairId;

    @FXML
    private Label lblRepairStatus;

    @FXML
    private Label lblReportedFault;

    @FXML
    private Label lblSerialNumber;

    @FXML
    private Label lblTechnician;

    @FXML
    private Label lblTechnicianNotes;

    @FXML
    private TabPane tabRepairDetails;

    @FXML
    private TableView<RepairPartsDTO> tblAllocatedParts;

    RepairHistoryViewService service = new RepairHistoryViewService();


    @FXML
    public void initialize() {
        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    }

    @FXML
    void closePopup(ActionEvent event) {

    }

    public void getAllDetails(RepairAllocationDTO dto) {

        tblAllocatedParts.setItems(service.loadTable(dto.getRepairId()));

        InvoicePaymentDTO invoiceDetails = service.getAllInvoiceDetails(dto.getRepairId());
        lblRepairId.setText(dto.getRepairId());
        lblCustomerId.setText(dto.getCustomerId());
        lblCustomerName.setText(dto.getFullName());
        lblEmail.setText(dto.getEmail());
        lblAddress.setText(dto.getAddress());
        lblPhone.setText(dto.getPhoneNumber());
        lblDeviceType.setText(dto.getDeviceType());
        lblBrand.setText(dto.getBrand());
        lblModel.setText(dto.getModel());
        lblSerialNumber.setText(dto.getSerialNumber());
        lblReceivedDate.setText(dto.getReceivedDate().toString());
        lblEstimatedDate.setText(dto.getEstimatedCompletionDate().toString());
        lblDiagnosis.setText(dto.getDiagnosis());
        lblTechnician.setText(dto.getTechnician());
        lblReportedFault.setText(dto.getFault());
        lblServiceCharge.setText(dto.getEstimatedServiceCharge().toString());
        lblRepairStatus.setText(dto.getStatus());
        lblTechnicianNotes.setText(dto.getTechnicianNotes());
        lblInvoiceId.setText(invoiceDetails.getInvoiceId());
        lblPaymentStatus.setText(invoiceDetails.getPaymentStatus());

        if (invoiceDetails.getBalance() == null || invoiceDetails.getInvoiceDate() == null || invoiceDetails.getGrandTotal() == null
               || invoiceDetails.getPartsTotal() == null || invoiceDetails.getServiceChange() == null) {
            lblInvoiceDate.setText(" - ");
            lblBalance.setText(BigDecimal.ZERO.toString());
            lblGrandTotal.setText(BigDecimal.ZERO.toString());
            lblPartsTotal.setText(BigDecimal.ZERO.toString());
            lblPartTotal.setText(BigDecimal.ZERO.toString());
            lblServiceChange.setText(BigDecimal.ZERO.toString());
        } else {
            lblInvoiceDate.setText(invoiceDetails.getInvoiceDate().toString());
            lblBalance.setText(invoiceDetails.getBalance().toString());
            lblGrandTotal.setText(invoiceDetails.getGrandTotal().toString());
            lblPartsTotal.setText(invoiceDetails.getPartsTotal().toString());
            lblPartTotal.setText(invoiceDetails.getPartsTotal().toString());
            lblServiceChange.setText(invoiceDetails.getServiceChange().toString());
        }

    }
}
