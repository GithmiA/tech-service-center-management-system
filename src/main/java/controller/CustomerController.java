package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.dto.CustomerDTO;
import service.CustomerService;

import java.io.IOException;

public class CustomerController {

    @FXML
    private Button btnSave;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnFilter;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button generateButton;

    @FXML
    private TableColumn<CustomerDTO, Void> colAction;

    @FXML
    private TableColumn<CustomerDTO, String> colAddress;

    @FXML
    private TableColumn<CustomerDTO, String> colCustomerId;

    @FXML
    private TableColumn<CustomerDTO, String> colEmail;

    @FXML
    private TableColumn<CustomerDTO, String> colFullName;

    @FXML
    private TableColumn<CustomerDTO, String> colPhoneNumber;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private TableView<CustomerDTO> tblCustomers;

    @FXML
    private TextArea txtAddress;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtPhoneNumber;

    @FXML
    private TextField txtSearch;

    CustomerService customerService = new CustomerService();
    CustomerDTO customerDTO = new CustomerDTO();

    @FXML
    public void initialize() {

        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        setUpActionColumn();
        tblCustomers.setItems(customerService.loadTable());
    }

    @FXML
    void saveCustomerOnAction(ActionEvent event) {
        
        String cutomerId = txtCustomerId.getText();
        String fullname = txtFullName.getText();
        String email = txtEmail.getText();
        String phonenumber = txtPhoneNumber.getText();
        String address = txtAddress.getText();

        try {

            if(cutomerId.trim().isEmpty() || fullname.trim().isEmpty() || email.trim().isEmpty() || phonenumber.trim().isEmpty() || address.trim().isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("TextField is empty!");
                alert.showAndWait();

            }else {
                customerDTO.setCustomerId(cutomerId);
                customerDTO.setFullName(fullname);
                customerDTO.setEmail(email);
                customerDTO.setPhoneNumber(phonenumber);
                customerDTO.setAddress(address);

                customerService.saveCustomerDetails(customerDTO);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Customer Added Successfully!");
                alert.showAndWait();
                clearOnAction();
            }

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Unable to add customer!");
            alert.showAndWait();
        }

    }

    @FXML
    void clearOnAction(ActionEvent event) {
        clearOnAction();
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
    void deleteCustomerOnAction(ActionEvent event) {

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
    void updateCustomerOnAction(ActionEvent event) {

        customerDTO.setCustomerId(txtCustomerId.getText());
        customerDTO.setFullName(txtFullName.getText());
        customerDTO.setEmail(txtEmail.getText());
        customerDTO.setPhoneNumber(txtPhoneNumber.getText());
        customerDTO.setAddress(txtAddress.getText());

        customerService.updateCustomerDetails(customerDTO);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Customer Update Successfully!");
        alert.showAndWait();
        clearOnAction();

    }

    @FXML
    public void generateCustomerIdOnAction(ActionEvent event) {
        txtCustomerId.setText(customerService.generateId(true));
    }

    public void clearOnAction() {
        txtCustomerId.clear();
        txtFullName.clear();
        txtEmail.clear();
        txtPhoneNumber.clear();
        txtAddress.clear();
    }

    private void setUpActionColumn() {
        colAction.setCellFactory(column -> new TableCell<CustomerDTO,Void>(){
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

                    CustomerDTO customerDTO1 = getTableView().getItems().get(getIndex());
                    generateButton.setDisable(true);

                    txtCustomerId.setText(customerDTO1.getCustomerId());
                    txtFullName.setText(customerDTO1.getFullName());
                    txtEmail.setText(customerDTO1.getEmail());
                    txtPhoneNumber.setText(customerDTO1.getPhoneNumber());
                    txtAddress.setText(customerDTO1.getAddress());
                });
                deleteButton.setOnAction(event -> {
                    CustomerDTO customerDTO1 = getTableView().getItems().get(getIndex());
                    generateButton.setDisable(true);

                    txtCustomerId.setText(customerDTO1.getCustomerId());
                    txtFullName.setText(customerDTO1.getFullName());
                    txtEmail.setText(customerDTO1.getEmail());
                    txtPhoneNumber.setText(customerDTO1.getPhoneNumber());
                    txtAddress.setText(customerDTO1.getAddress());

                });
                viewButton.setOnAction(event -> {
                    CustomerDTO customerDTO1 = getTableView().getItems().get(getIndex());

                    generateButton.setDisable(true);

                    txtCustomerId.setText(customerDTO1.getCustomerId());
                    txtFullName.setText(customerDTO1.getFullName());
                    txtEmail.setText(customerDTO1.getEmail());
                    txtPhoneNumber.setText(customerDTO1.getPhoneNumber());
                    txtAddress.setText(customerDTO1.getAddress());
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
    public void addCustomerOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void refreschOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }
    @FXML
    public void deviceIntakeOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/deviceintake_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void repairManagementOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void sparePartsManagementOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sparepartsmanagement_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void partsAllocationOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairpartsallocation.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void paymentOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/invoiceandpayment_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void repairHistoryOnAction(ActionEvent event) {
        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/repairhistory_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }

    @FXML
    public void reportsOnAction(ActionEvent event) {

        Stage stage=(Stage)((Node) event.getSource()).getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/reports_page.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
    }
}
