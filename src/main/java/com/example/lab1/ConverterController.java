package com.example.lab1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.ConverterModel;

public class ConverterController {
    @FXML private TextField inputField;
    @FXML private Label resultLabel;
    private final ConverterModel model = new ConverterModel();

    private double getInputValue() throws Exception {
        String text = inputField.getText().trim().replace(",", ".");
        if (text.contains("/")) {
            String[] p = text.split("/");
            return Double.parseDouble(p[0]) / Double.parseDouble(p[1]);
        }
        return Double.parseDouble(text);
    }

    @FXML
    private void percentToDecimal() {
        try { resultLabel.setText("Коэффициент: " + model.percentToDecimal(getInputValue())); }
        catch (Exception e) { resultLabel.setText("Ошибка!"); }
    }

    @FXML
    private void decimalToPercent() {
        try { resultLabel.setText("Проценты: " + model.decimalToPercent(getInputValue()) + "%"); }
        catch (Exception e) { resultLabel.setText("Ошибка!"); }
    }

    @FXML
    private void percentToFraction() {
        try { resultLabel.setText("Дробь: " + model.percentToFraction(getInputValue())); }
        catch (Exception e) { resultLabel.setText("Ошибка!"); }
    }

    @FXML
    private void fractionToPercent() {
        try { resultLabel.setText("Проценты: " + model.fractionToPercent(getInputValue()) + "%"); }
        catch (Exception e) { resultLabel.setText("Ошибка!"); }
    }

    @FXML
    private void decimalToFraction() {
        try { resultLabel.setText("Дробь: " + model.decimalToFraction(getInputValue())); }
        catch (Exception e) { resultLabel.setText("Ошибка!"); }
    }

    @FXML
    private void fractionToDecimal() {
        try { resultLabel.setText("Коэффициент: " + model.fractionToDecimal(getInputValue())); }
        catch (Exception e) { resultLabel.setText("Ошибка!"); }
    }
}