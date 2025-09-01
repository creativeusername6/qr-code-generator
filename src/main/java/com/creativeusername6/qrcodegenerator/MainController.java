package com.creativeusername6.qrcodegenerator;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.stage.FileChooser;
import java.io.File;

public class MainController {
    @FXML
    private TextField inputField;

    @FXML
    private ImageView qrImageView;

    @FXML
    private Button saveButton;

    @FXML
    private Label statusLabel;

    @FXML
    public void onGenerateClicked() throws WriterException {
        String url = inputField.getText();
        BitMatrix bitMatrix = QRCodeMatrixGenerator.generateMatrix(url);
        WritableImage image = MatrixToImageConverter.toImage(bitMatrix);
        qrImageView.setImage(image);
        saveButton.setVisible(true);
    }

    @FXML
    public void onSaveClicked() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Files", "*.png"));
        File file = fileChooser.showSaveDialog(saveButton.getScene().getWindow());

        if (file != null) {
            boolean success = ImageSaver.saveImageToFile(qrImageView.getImage(), file);
            if (success) {
                statusLabel.setText("QR code saved.");
                statusLabel.setStyle("-fx-text-fill: green;");
            } else {
                statusLabel.setText("Failed to save QR code.");
                statusLabel.setStyle("-fx-text-fill: red;");
            }
        } else {
            statusLabel.setText("Failed to save QR code.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
}
