package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.dto.RepairAllocationDTO;
import model.dto.RepairPartsDTO;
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
    private TableColumn<?, ?> colLineTotal;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colPartsCount;

    @FXML
    private TableColumn<?, ?> colQuantity;

    @FXML
    private TableColumn<?, ?> colRemoveAction;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colRepairId;

    @FXML
    private TableColumn<RepairAllocationDTO, String> colTotalCost;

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
    private TableView<RepairAllocationDTO> tblRepairAllocations;

    @FXML
    private TextField txtSearchParts;

    RepairPartsAllocationService service = new RepairPartsAllocationService();
    RepairPartsDTO repairPartsDTO = new RepairPartsDTO();

    @FXML
    public void initialize() {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colPartsCount.setCellValueFactory(new PropertyValueFactory<>("partsCount"));
        colTotalCost.setCellValueFactory(new PropertyValueFactory<>("totalCost"));

        tblRepairAllocations.setItems(service.loadTable());

    }

    @FXML
    void confirmAllocationOnAction(ActionEvent event) {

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
