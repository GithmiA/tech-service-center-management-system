package controller;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

public class InvoiceAndPaymentController {

    @FXML
    private ToggleGroup paymentMethodGroup;

    @FXML
    private RadioButton rbtnCash;

    @FXML
    private RadioButton rbtnCard;

    @FXML
    public void initialize() {

        ToggleGroup paymentGroup = new ToggleGroup();

        rbtnCash.setToggleGroup(paymentGroup);
        rbtnCard.setToggleGroup(paymentGroup);

        rbtnCash.setSelected(true);
    }

}
