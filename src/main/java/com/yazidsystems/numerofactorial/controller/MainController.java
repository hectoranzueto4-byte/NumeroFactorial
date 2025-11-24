package com.yazidsystems.numerofactorial.controller;

import com.yazidsystems.numerofactorial.funciiones.Funciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblResultado;

    @FXML
    private Button OnResultado;

    @FXML
    private TextField txtNumero;
    public void OnResultado(ActionEvent actionEvent){
        Funciones factorial1 = new Funciones();
        factorial1.Factorial(Integer.parseInt(txtNumero.getText()));
        lblResultado.setText(String.valueOf(factorial1.Factorial(Integer.parseInt(txtNumero.getText()))));
    }
}

