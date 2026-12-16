package controller;

import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import model.dto.CustomerDTO;
import model.dto.RepairAllocationDTO;
import model.dto.RepairPartsDTO;
import model.dto.SparePartsDTO;
import service.AddPartsService;

import java.math.BigDecimal;
import java.util.List;

public class AddPartsController {

    @FXML
    private Button btnAddPart;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnConfirmAllocation;

    @FXML
    private ComboBox<SparePartsDTO> cmbSparePart;

    @FXML
    private TableColumn<RepairPartsDTO, Void> colAction;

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
    private TableView<RepairPartsDTO> tblSelectedParts;

    @FXML
    private TextField txtQuantity;

    AddPartsService addPartsService = new AddPartsService();

    ObservableList<RepairPartsDTO> repairDTOS = FXCollections.observableArrayList();
    BigDecimal total = BigDecimal.ZERO;
    Integer rowcount;

    @FXML
    void addPartOnAction(ActionEvent event) {

        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));

        setUpActionColumn();

        try {

            if (cmbSparePart.getValue() == null ||
                    txtQuantity.getText().isBlank()) {

                new Alert(Alert.AlertType.WARNING,
                        "Please select a spare part and enter quantity!")
                        .showAndWait();

                return;
            }

            Integer quantity = Integer.parseInt(txtQuantity.getText());

            if (quantity <= 0) {

                new Alert(Alert.AlertType.WARNING,
                        "Quantity must be greater than zero!")
                        .showAndWait();

                return;
            }

            String partId = cmbSparePart.getValue().getPartId();
            String partName = cmbSparePart.getValue().getPartName();
            BigDecimal unitPrice = new BigDecimal(lblUnitPrice.getText());
            BigDecimal lineTotal = new BigDecimal(lblLineTotal.getText());
            Integer availableStock =Integer.parseInt(lblAvailableStock.getText());


            if (quantity > availableStock) {

                new Alert(Alert.AlertType.WARNING,
                        "Insufficient stock available!")
                        .showAndWait();

                return;
            }
                RepairPartsDTO repairPartsDTO = new RepairPartsDTO();

                repairPartsDTO.setPartId(partId);
                repairPartsDTO.setPartName(partName);
                repairPartsDTO.setQuantity(quantity);
                repairPartsDTO.setUnitPrice(unitPrice);
                repairPartsDTO.setLineTotal(lineTotal);

                repairDTOS.add(repairPartsDTO);

                tblSelectedParts.setItems(repairDTOS);

                clearSparePartDetails();

                rowcount = tblSelectedParts.getItems().size();

            lblTotalParts.setText(rowcount.toString());
            calculateTotalCost();

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR,
                    "Please enter valid numbers!").showAndWait();
        }

    }

    private void clearSparePartDetails() {

        cmbSparePart.getSelectionModel().clearSelection();
        lblAvailableStock.setText("0");
        lblUnitPrice.setText("0.00");
        txtQuantity.clear();
        lblLineTotal.setText("0.00");

    }

    private void setUpActionColumn() {

        colAction.setCellFactory(column -> new TableCell<RepairPartsDTO,Void>(){

            private final Button removeButton = new Button("Remove");
            private  final VBox buttons = new VBox(5);

            {
             buttons.getChildren().addAll(removeButton);

                removeButton.setStyle(
                        "-fx-background-color: #DC3545;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );
                removeButton.setOnAction(event -> {
                    RepairPartsDTO repairPartsDTO = getTableView().getItems().get(getIndex());
                    repairDTOS.remove(repairPartsDTO);
                    calculateTotalCost();
                    rowcount = rowcount - 1;
                    lblTotalParts.setText(rowcount.toString());
                });
            }
            @Override
            protected void updateItem(Void item,boolean empty){
                super.updateItem(item,empty);
                if(empty){
                    setGraphic(null);
                }else {
                    setGraphic(buttons);
                }
            }
        });

    }

    @FXML
    void cancelOnAction(ActionEvent event) {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        stage.close();
    }

    @FXML
    void confirmAllocationOnAction(ActionEvent event) {

        if (repairDTOS.isEmpty()) {
            new Alert(Alert.AlertType.WARNING,
                    "Please add spare parts first!").showAndWait();
            return;
        }

        String repairId = lblRepairId.getText();

        Boolean isSaved = addPartsService.saveSparePartsDetails(repairId,repairDTOS);
        addPartsService.updateStock(repairId,repairDTOS);

        if (isSaved) {
            new Alert(Alert.AlertType.INFORMATION,
                    "Spare parts allocated successfully!").showAndWait();
        } else {
            new Alert(Alert.AlertType.ERROR,
                    "Failed to allocate spare parts!").showAndWait();
        }

    }

    public void addSpareParts(RepairAllocationDTO repairAllocationDTO) {
        lblRepairId.setText(repairAllocationDTO.getRepairId());
        lblCustomerName.setText(repairAllocationDTO.getFullName());
        lblDevice.setText(repairAllocationDTO.getDeviceType());

        List<SparePartsDTO> sparePartsDTOS = addPartsService.getAllSpareParts();

        cmbSparePart.setItems(FXCollections.observableArrayList(sparePartsDTOS));

        txtQuantity.textProperty().addListener((observable, oldValue, newValue) -> {

            calculateLineTotal();
        });
    }

    private void calculateLineTotal() {

        try {

            if (txtQuantity.getText() == null ||
                    txtQuantity.getText().isBlank() ||
                    lblUnitPrice.getText() == null ||
                    lblUnitPrice.getText().isBlank()) {

                lblLineTotal.setText("0.00");
                return;
            }

            int quantity = Integer.parseInt(txtQuantity.getText());

            BigDecimal unitPrice =
                    new BigDecimal(lblUnitPrice.getText());

            BigDecimal linetotal = addPartsService.calculateLineTotal(quantity,unitPrice);

            lblLineTotal.setText(linetotal.toString());

        } catch (NumberFormatException e) {

            lblLineTotal.setText("0.00");
        }
    }

    @FXML
    void sparePartsOnAction(ActionEvent event) {

        if (cmbSparePart.getValue() == null) {

            lblAvailableStock.setText("0");
            lblUnitPrice.setText("0.00");
            lblLineTotal.setText("0.00");

            return;
        }

       SparePartsDTO sparePartsDTO = addPartsService.getSpareParts(cmbSparePart.getValue().getPartId());

       lblAvailableStock.setText(sparePartsDTO.getStockQuantity().toString());
       lblUnitPrice.setText(sparePartsDTO.getUnitPrice().toString());
    }

    private void calculateTotalCost() {
        total = BigDecimal.ZERO;

        for (RepairPartsDTO dto : repairDTOS) {
            total = total.add(dto.getLineTotal());
        }

        lblTotalCost.setText(total.toString());
    }
}
