package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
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
    private TableColumn<SparePartsDTO,Void> colAction;

    @FXML
    private TableColumn<SparePartsDTO, String> colCategory;

    @FXML
    private TableColumn<SparePartsDTO, String> colDevice;

    @FXML
    private TableColumn<SparePartsDTO, String> colPartId;

    @FXML
    private TableColumn<SparePartsDTO, String> colPartName;

    @FXML
    private Button generateButton;

    @FXML
    private TableColumn<SparePartsDTO, String> colReorderLevel;

    @FXML
    private TableColumn<SparePartsDTO, String> colStatus;

    @FXML
    private TableColumn<SparePartsDTO, String> colStockQuantity;

    @FXML
    private TableColumn<SparePartsDTO, String> colUnitPrice;

    @FXML
    private Label lblTotalParts;

    @FXML
    private TableView<SparePartsDTO> tblSpareParts;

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
    void restockPartOnAction(ActionEvent event) {
        sparePartsDTO.setPartId(txtPartId.getText());
        sparePartsDTO.setStockQuantity(Integer.valueOf (txtStockQuantity.getText()));

        if (service.restockPart(sparePartsDTO)) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Restock Successfully!");
            alert.showAndWait();
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText("Restock Failed!");
        alert.showAndWait();

    }


    @FXML
    void searchOnAction(KeyEvent event) {

    }

    @FXML
    void savePartOnAction(ActionEvent event) {

        try {

            String partId = txtPartId.getText();
            String partName = txtPartName.getText();
            String compatibleDevice = cmbCompatibleDevice.getValue().toString();
            BigDecimal unitprice = new BigDecimal(txtUnitPrice.getText());
            Integer stockquantity = Integer.valueOf(txtStockQuantity.getText());
            Integer reorderlevel = Integer.valueOf(txtReorderLevel.getText());
            String category = cmbCategory.getValue().toString();

            if (partId.trim().isEmpty() || partName.trim().isEmpty() ||
                    compatibleDevice.trim().isEmpty() ||
                    stockquantity.equals(0) || reorderlevel.equals(0) ||category.trim().isEmpty()) {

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
            sparePartsDTO.setStockQuantity(Integer.valueOf(stockquantity));
            sparePartsDTO.setReorderLevel(Integer.valueOf(reorderlevel));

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
    void updatePartOnAction(ActionEvent event) {

        sparePartsDTO.setPartId(txtPartId.getText());
        sparePartsDTO.setPartName(txtPartName.getText());
        sparePartsDTO.setCompatibleDevice(cmbCompatibleDevice.getValue());
        sparePartsDTO.setCategory(cmbCategory.getValue());
        sparePartsDTO.setUnitPrice(new BigDecimal(txtUnitPrice.getText()));
        sparePartsDTO.setStockQuantity(Integer.valueOf(txtStockQuantity.getText()));
        sparePartsDTO.setReorderLevel(Integer.valueOf(txtReorderLevel.getText()));

        service.updatePartsDetails(sparePartsDTO);
    }

    @FXML
    public void initialize() {

        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("compatibleDevice"));
        colReorderLevel.setCellValueFactory(new PropertyValueFactory<>("reorderLevel"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colStockQuantity.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));

        cmbCategory.getItems().addAll(
                "Battery",
                "Memory",
                "Storage",
                "Display",
                "Connector",
                "Input Device",
                "Cooling",
                "Display",
                "Keyboard",
                "Charger",
                "Network",
                "Port",
                "Audio",
                "Peripheral"
        );

        cmbCompatibleDevice.getItems().addAll(
                "Laptop",
                "Phone"
        );

        setUpActionColumn();
        tblSpareParts.setItems(service.loadTable());
    }

    private void setUpActionColumn() {
        colAction.setCellFactory(column -> new TableCell<SparePartsDTO,Void>(){

            private final Button updateButton = new Button("Update");
            private final Button deleteButton = new Button("Delete");
            private final Button viewButton = new Button("View");

            private final HBox topButton = new HBox(5);
            private final HBox bottomButton = new HBox(5);
            private  final VBox buttons = new VBox(5);

            {

                topButton.getChildren().addAll(updateButton,deleteButton);
                bottomButton.getChildren().addAll(viewButton);

                updateButton.setStyle(
                        "-fx-background-color: #0D6EFD;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );

                deleteButton.setStyle(
                        "-fx-background-color: #DC3545;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );

                viewButton.setStyle(
                        "-fx-background-color: #05ED09;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );
                buttons.getChildren().addAll(topButton,bottomButton);
                buttons.setAlignment(Pos.CENTER);
                bottomButton.setAlignment(Pos.CENTER);

                updateButton.setMaxWidth(Double.MAX_VALUE);
                deleteButton.setMaxWidth(Double.MAX_VALUE);
                viewButton.setMaxWidth(Double.MAX_VALUE);

                updateButton.setOnAction(event -> {
                    SparePartsDTO sparePartsDTO1 = getTableView().getItems().get(getIndex());

                    generateButton.setDisable(true);

                    txtPartId.setText(sparePartsDTO1.getPartId());
                    txtPartName.setText(sparePartsDTO1.getPartName());
                    cmbCategory.setValue(sparePartsDTO1.getCategory());
                    cmbCompatibleDevice.setValue(sparePartsDTO1.getCompatibleDevice());
                    txtUnitPrice.setText(sparePartsDTO1.getUnitPrice().toString());
                    txtStockQuantity.setText(sparePartsDTO1.getStockQuantity().toString());
                    txtReorderLevel.setText(sparePartsDTO1.getReorderLevel().toString());

                });

                deleteButton.setOnAction(event -> {
                    SparePartsDTO sparePartsDTO1 = getTableView().getItems().get(getIndex());

                    generateButton.setDisable(true);
                    txtPartId.setText(sparePartsDTO1.getPartId());
                    txtPartName.setText(sparePartsDTO1.getPartName());
                    cmbCategory.setValue(sparePartsDTO1.getCategory());
                    cmbCompatibleDevice.setValue(sparePartsDTO1.getCompatibleDevice());
                    txtUnitPrice.setText(sparePartsDTO1.getUnitPrice().toString());
                    txtStockQuantity.setText(sparePartsDTO1.getStockQuantity().toString());
                    txtReorderLevel.setText(sparePartsDTO1.getReorderLevel().toString());

                });
                viewButton.setOnAction(event -> {
                    SparePartsDTO sparePartsDTO1 = getTableView().getItems().get(getIndex());

                    generateButton.setDisable(true);
                    txtPartId.setText(sparePartsDTO1.getPartId());
                    txtPartName.setText(sparePartsDTO1.getPartName());
                    cmbCategory.setValue(sparePartsDTO1.getCategory());
                    cmbCompatibleDevice.setValue(sparePartsDTO1.getCompatibleDevice());
                    txtUnitPrice.setText(sparePartsDTO1.getUnitPrice().toString());
                    txtStockQuantity.setText(sparePartsDTO1.getStockQuantity().toString());
                    txtReorderLevel.setText(sparePartsDTO1.getReorderLevel().toString());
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

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/invoiceandpayment_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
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
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairhistory_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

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
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairpartsallocation.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void reportsOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/reports_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }
}
