package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class SecondaryController {

    @FXML
    private TextField tfNama;

    @FXML
    private PasswordField pfPassword;

    @FXML
    private ComboBox<String> cbJurusan;

    @FXML
    private RadioButton rbL;

    @FXML
    private RadioButton rbP;

    @FXML
    private CheckBox cbSetuju;

    @FXML
    private Button btnSimpan;

    private ToggleGroup genderGroup;

    @FXML
    public void initialize() {
        cbJurusan.getItems().addAll("TI", "SI", "MI");

        genderGroup = new ToggleGroup();
        rbL.setToggleGroup(genderGroup);
        rbP.setToggleGroup(genderGroup);
    }

    @FXML
    private void handleSimpan() {
        if (tfNama.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Nama tidak boleh kosong");
            alert.show();
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Data berhasil disimpan");
            alert.show();
        }
    }
}
