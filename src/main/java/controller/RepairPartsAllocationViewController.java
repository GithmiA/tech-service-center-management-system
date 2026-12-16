package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.dto.RepairAllocationDTO;

public class RepairPartsAllocationViewController {

    @FXML
    private Label lblAddress;

    @FXML
    private Label lblBrand;

    @FXML
    private Label lblCustomerId;

    @FXML
    private Label lblDeviceType;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblFullName;

    @FXML
    private Label lblModel;

    @FXML
    private Label lblPhoneNumber;

    @FXML
    private Label lblReceivedDate;

    @FXML
    private Label lblRepairId;

    @FXML
    private Label lblSerialNumber;


    public void getDetails(RepairAllocationDTO repairAllocationDTO) {

        lblAddress.setText(repairAllocationDTO.getAddress());
        lblCustomerId.setText(repairAllocationDTO.getCustomerId());
        lblFullName.setText(repairAllocationDTO.getFullName());
        lblEmail.setText(repairAllocationDTO.getEmail());
        lblPhoneNumber.setText(repairAllocationDTO.getPhoneNumber());
        lblRepairId.setText(repairAllocationDTO.getRepairId());
        lblModel.setText(repairAllocationDTO.getModel());
        lblBrand.setText(repairAllocationDTO.getBrand());
        lblDeviceType.setText(repairAllocationDTO.getDeviceType());
        lblReceivedDate.setText(repairAllocationDTO.getReceivedDate().toString());
        lblSerialNumber.setText(repairAllocationDTO.getSerialNumber());

    }
}
