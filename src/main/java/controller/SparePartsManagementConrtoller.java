package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import model.dto.SparePartsDTO;
import service.SparePartsManagementService;

import java.io.IOException;
import java.math.BigDecimal;

public class SparePartsManagementConrtoller {

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private ComboBox<String> cmbCompatibleDevice;

    @FXML
    private TableColumn<?, ?> colAction;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colReorderLevel;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colStockQuantity;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private Label lblTotalParts;

    @FXML
    private TableView<?> tblSpareParts;

    @FXML
    private TextField txtPartId;

    @FXML
    private TextField txtPartName;

    @FXML
    private TextField txtReorderLevel;

    @FXML
    private TextField txtSearch;

    @FXML
    private TextField txtStockQuantity;

    @FXML
    private TextField txtUnitPrice;

    SparePartsManagementService service = new SparePartsManagementService();
    SparePartsDTO sparePartsDTO =new SparePartsDTO();

    @FXML
    void savePartOnAction(ActionEvent event) {

        try {

            String partId = txtPartId.getText();
            String partName = txtPartName.getText();
            String compatibleDevice = cmbCompatibleDevice.getValue().toString();
            BigDecimal unitprice = new BigDecimal(txtUnitPrice.getText());
            String stockquantity = txtStockQuantity.getText();
            String reorderlevel = txtReorderLevel.getText();
            String category = cmbCategory.getValue().toString();

            if (partId.trim().isEmpty() || partName.trim().isEmpty() ||
                    compatibleDevice.trim().isEmpty() ||
                    stockquantity.trim().isEmpty() || reorderlevel.trim().isEmpty() ||category.trim().isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("TextField is empty!");
                alert.showAndWait();

            }

            try {

                if (unitprice.compareTo(BigDecimal.ZERO) < 0) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Service charge cannot be negative!");
                    alert.showAndWait();
                }

            } catch (NumberFormatException e) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Please enter a valid service charge!");
                alert.showAndWait();
            }

            sparePartsDTO.setPartId(partId);
            sparePartsDTO.setPartName(partName);
            sparePartsDTO.setCategory(category);
            sparePartsDTO.setCompatibleDevice(compatibleDevice);
            sparePartsDTO.setUnitPrice(unitprice);
            sparePartsDTO.setStockQuantity(stockquantity);
            sparePartsDTO.setReorderLevel(reorderlevel);

            service.saveSparePartsDetails(sparePartsDTO);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Device Added Successfully!");
            alert.showAndWait();


        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Unable to add Device!");
            alert.showAndWait();
        }

    }

    @FXML
    public void initialize() {

        cmbCategory.getItems().addAll(
                "Battery",
                "Memory",
                "Storage",
                "Display",
                "Connector",
                "Input Device",
                "Cooling",
                "Display"
        );

        cmbCompatibleDevice.getItems().addAll(
                "Laptop",
                "Phone"
        );
    }

    @FXML
    void addpartsOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void clearOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void customersOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void dashboardOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/maindashboard_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void deletePartOnAction(ActionEvent event) {

    }

    @FXML
    void deviceIntakeOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/deviceintake_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void generatePartIdOnAction(ActionEvent event) {

        txtPartId.setText(service.generateId(true));


    }

    @FXML
    void invoiceOnAction(ActionEvent event) {

    }

    @FXML
    void logoutOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/login_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void repairHistoryOnAction(ActionEvent event) {

    }

    @FXML
    void repairManagementOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void repairPartsAllocationOnAction(ActionEvent event) {

    }

    @FXML
    void reportsOnAction(ActionEvent event) {

    }

    @FXML
    void restockPartOnAction(ActionEvent event) {

    }

    @FXML
    void searchOnAction(KeyEvent event) {

    }

    @FXML
    void updatePartOnAction(ActionEvent event) {

    }

}
