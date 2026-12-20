package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.dto.RepairAllocationDTO;
import model.dto.RepairDTO;
import model.dto.RepairPartsDTO;
import service.AddPartsService;
import service.RepairPartsAllocationService;

import java.io.IOException;

public class RepairPartsAllocationController {

    @FXML
    private Button btnConfirmAllocation;

    @FXML
    private Button btnRefresh;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colCustomer;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colDevice;

    @FXML
    private TableColumn<RepairPartsDTO, String> colLineTotal;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPartId;

    @FXML
    private TableColumn<RepairPartsDTO, String> colPartName;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colPartsCount;

    @FXML
    private TableColumn<RepairPartsDTO, String> colQuantity;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colRepairId;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colTotalCost;

    @FXML
    private TableColumn<RepairPartsDTO, String> colUnitPrice;

    @FXML
    private TableColumn<RepairAllocationDTO,Void> colViewAction;

    @FXML
    private Label lblTotalCost;

    @FXML
    private Label lblTotalParts;

    @FXML
    private TableView<RepairPartsDTO> tblAllocatedParts;

    @FXML
    private TableView<RepairAllocationDTO> tblRepairAllocations;

    @FXML
    private TextField txtSearchParts;

    RepairPartsAllocationService service = new RepairPartsAllocationService();
    RepairPartsDTO repairPartsDTO = new RepairPartsDTO();
    AddPartsService addPartsService = new AddPartsService();

    @FXML
    public void initialize() {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colPartsCount.setCellValueFactory(new PropertyValueFactory<>("partsCount"));
        colTotalCost.setCellValueFactory(new PropertyValueFactory<>("totalCost"));

        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        setupActionColumn();
        tblRepairAllocations.setItems(service.loadTable());

        tblRepairAllocations.getSelectionModel().selectedItemProperty()
                .addListener((obs,oldvalue,newvalue) -> {

                    if (newvalue != null) {
                        RepairAllocationDTO repairAllocationDTO = newvalue;

                        lblTotalCost.setText(repairAllocationDTO.getTotalCost().toString());
                        lblTotalParts.setText(repairAllocationDTO.getPartsCount().toString());
                        tblAllocatedParts.setItems(service.getAllRepairParts(repairAllocationDTO.getRepairId()));
                    }
                });

    }

    private void setupActionColumn() {

        colViewAction.setCellFactory(column -> new TableCell<RepairAllocationDTO,Void>(){

            private final Button addButton = new Button("Add Parts");
            private final Button viewButton = new Button("View");

            private final HBox button = new HBox(5);
            {
                button.getChildren().addAll(addButton,viewButton);

                viewButton.setStyle(
                        "-fx-background-color: #0D6EFD;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );

                addButton.setStyle(
                        "-fx-background-color: #0D6EFD;" +
                                "-fx-text-fill: white;" +
                                "-fx-background-radius: 5px;" +
                                "-fx-cursor: hand;"
                );

                addButton.setOnAction(event -> {

                    RepairAllocationDTO repairAllocationDTO = getTableView().getItems().get(getIndex());

                    try {
                        FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/view/addpartstopup_page.fxml")
                        );

                        Parent root = loader.load();

                        AddPartsController controller = loader.getController();

                        controller.addSpareParts(repairAllocationDTO);

                        Stage stage = new Stage();
                        stage.setScene(new Scene(root));
                        stage.setTitle("Add Spare Parts");

                        stage.initModality(Modality.APPLICATION_MODAL);
                        stage.showAndWait();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                });

                viewButton.setOnAction(event -> {

                    RepairAllocationDTO repairAllocationDTO = getTableView().getItems().get(getIndex());

                    try {
                        FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/view/repairpartsallocationview_page.fxml")
                        );

                        Parent root = loader.load();

                        RepairPartsAllocationViewController controller = loader.getController();

                        controller.getDetails(repairAllocationDTO);

                        Stage stage = new Stage();
                        stage.setScene(new Scene(root));
                        stage.setTitle("Add Spare Parts");

                        stage.initModality(Modality.APPLICATION_MODAL);
                        stage.showAndWait();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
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


    @FXML
    void customerOnAction(ActionEvent event) {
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
    void paymentOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/invoiceandpayment_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairpartsallocation.fxml"))));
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
    void reportsOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/reports_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    void spairPartsManagementOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();

    }

}
