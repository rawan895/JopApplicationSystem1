package jobapplicationsystem1;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import java.io.File;
import java.time.LocalDate;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;

public class TestController implements Initializable {

    @FXML
    private TextField nameField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField phoneField;

    @FXML
    private ComboBox<String> statusBox;

    @FXML
    private DatePicker birthdatePicker;

    @FXML
    private ImageView imageView;

    @FXML
    private void handleUploadImage(ActionEvent event) {

        FileChooser fileChooser = new FileChooser();

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            Image image = new Image(file.toURI().toString());
            imageView.setImage(image);
        }
    }

    @FXML
    private ListView<String> List1;

    @FXML
    private ListView<String> List2;

    @FXML
    private void moveToSelected(ActionEvent event) {

        String skill = List1.getSelectionModel().getSelectedItem();

        if (skill != null) {
            List2.getItems().add(skill);
            List1.getItems().remove(skill);
        }
    }

    @FXML
    private void moveToAvailable(ActionEvent event) {

        String skill = List2.getSelectionModel().getSelectedItem();

        if (skill != null) {
            List1.getItems().add(skill);
            List2.getItems().remove(skill);
        }
    }

    @FXML
    private TextArea coverLetterArea;

    @FXML
    private void handleUploadCoverLetter(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        File file = fileChooser.showOpenDialog(coverLetterArea.getScene().getWindow());

        if (file != null) {
            try {
                String content = new String(java.nio.file.Files.readAllBytes(file.toPath()));
                coverLetterArea.setText(content);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private Slider fontSizeSlider;

    @FXML
    private javafx.scene.control.ColorPicker colorPicker;

    @FXML
    private javafx.scene.layout.AnchorPane rootPane;

    @FXML
    private void handleExit(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    private void handleAbout(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Job Application System");
        alert.setContentText("Application: Job System\nPurpose: Job Applications\nDeveloper: Rawan");
        alert.showAndWait();
    }

    @FXML
    private void setArial(ActionEvent event) {
        fontFamily = "Arial";
        updateStyle();
    }

    @FXML
    private void setTimes(ActionEvent event) {
        fontFamily = "Times New Roman";
        updateStyle();
    }

    @FXML
    private void setBold(ActionEvent event) {
        fontWeight = "bold";
        updateStyle();
    }

    @FXML
    private void setItalic(ActionEvent event) {
        fontStyle = "italic";
        updateStyle();
    }

    @FXML
    private void setSize10(ActionEvent e) {
        fontSize = "10px";
        updateStyle();
    }

    @FXML
    private void setSize15(ActionEvent e) {
        fontSize = "15px";
        updateStyle();
    }

    @FXML
    private void setSize25(ActionEvent e) {
        fontSize = "25px";
        updateStyle();
    }

    @FXML
    private void setSize20(ActionEvent e) {
        fontSize = "20px";
        updateStyle();
    }

    String fontFamily = "Arial";
    String fontWeight = "normal";
    String fontStyle = "normal";
    String fontSize = "12px";

    @FXML
    private void setVerdana(ActionEvent event) {
        fontFamily = "Verdana";
        updateStyle();
    }

    private void updateStyle() {

        String style
                = "-fx-font-family: " + fontFamily + ";"
                + "-fx-font-weight: " + fontWeight + ";"
                + "-fx-font-style: " + fontStyle + ";"
                + "-fx-font-size: " + fontSize + ";";

        rootPane.setStyle(style);
    }

    @FXML
    private void handleSave(ActionEvent event) {

        String name = nameField.getText();
        String address = addressField.getText();
        String phone = phoneField.getText();
        String status = statusBox.getValue();
        LocalDate birthdate = birthdatePicker.getValue();
        String coverLetter = coverLetterArea.getText();

        if (name == null || name.isEmpty()) {
            showAlert("Error", "Name is required");
            return;
        }

        if (address == null || address.isEmpty()) {
            showAlert("Error", "Address is required");
            return;
        }

        if (phone == null || !phone.matches("\\d+")) {
            showAlert("Error", "Invalid phone number");
            return;
        }

        if (status == null) {
            showAlert("Error", "Select marital status");
            return;
        }

        if (birthdate == null) {
            showAlert("Error", "Select birthdate");
            return;
        }

        if (List2.getItems().isEmpty()) {
            showAlert("Error", "Select at least one skill");
            return;
        }

        if (coverLetter == null || coverLetter.isEmpty()) {
            showAlert("Error", "Cover letter is required");
            return;
        }

        if (imageView.getImage() == null) {
            showAlert("Error", "Upload image first");
            return;
        }

        try {
            int random = (int) (Math.random() * 1000);
            String fileName = name + "_" + random + ".txt";

            File file = new File(fileName);

            String data
                    = "Name: " + name + "\n"
                    + "Address: " + address + "\n"
                    + "Phone: " + phone + "\n"
                    + "Status: " + status + "\n"
                    + "Birthdate: " + birthdate + "\n"
                    + "Skills: " + List2.getItems() + "\n"
                    + "Cover Letter:\n" + coverLetter;

            java.nio.file.Files.write(file.toPath(), data.getBytes());

            showAlert("Success", "Data saved successfully!");

        } catch (Exception e) {
            showAlert("Error", "Failed to save file");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        statusBox.getItems().addAll("Single", "Married", "Divorced");
        List1.getItems().addAll(
                "Java",
                "C++",
                "HTML",
                "CSS",
                "Python"
        );

        // Birthdate restriction (after 1 Jan 2010 disabled)
        LocalDate maxDate = LocalDate.of(2010, 1, 1);

        birthdatePicker.setDayCellFactory(picker -> new javafx.scene.control.DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);

                if (date.isAfter(maxDate)) {
                    setDisable(true);
                    setStyle("-fx-background-color: #ffc0cb;");
                }
            }
        });

        fontSizeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
    fontSize = newVal.intValue() + "px";
    updateStyle();
});

        colorPicker.setOnAction(e -> {
    String color = colorPicker.getValue().toString().replace("0x", "#");

    rootPane.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-font-family: " + fontFamily + ";" +
            "-fx-font-weight: " + fontWeight + ";" +
            "-fx-font-style: " + fontStyle + ";" +
            "-fx-font-size: " + fontSize + ";"
    );
});
        
        
        System.out.println("Controller initialized");
    }

}
