
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeCombo;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Label messageLabel;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label avgLevelLabel;

    @FXML
    private Label statusLabel;

    private CharacterManager manager;

    @FXML
    public void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );

        statusLabel.setText("Ready - Character Manager v0.7");
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void refreshList() {
        if (manager == null) {
            return;
        }

        cardsBox.getChildren().clear();

        for (com.unpri.charactermanager.model.Character character
                : manager.getAllCharacters()) {

            VBox card = new VBox(8);

            Label nameLabel = new Label(character.getName());
            Label typeLabel = new Label("Type: " + character.getType());
            Label levelLabel = new Label("Level: " + character.getLevel());

            card.getChildren().addAll(
                nameLabel,
                typeLabel,
                levelLabel
            );

            card.setStyle(
                "-fx-padding: 12;" +
                "-fx-background-color: #f1f5f9;" +
                "-fx-background-radius: 8;"
            );

            cardsBox.getChildren().add(card);
        }

        countLabel.setText(
            String.valueOf(manager.getTotalCharacters())
        );

        avgLevelLabel.setText(
            String.format("%.1f", manager.getAverageLevel())
        );

        statusLabel.setText("Character data loaded successfully");
    }

    @FXML
    private void handleSave() {
        if (manager == null) {
            messageLabel.setText("Character Manager is not ready!");
            return;
        }

        String name = nameField.getText();
        CharacterType type = typeCombo.getValue();
        int level = levelSpinner.getValue();

        try {
            com.unpri.charactermanager.model.Character character =
                new com.unpri.charactermanager.model.Character(
                    name, type, level
                );

            boolean added = manager.addCharacter(character);

            if (added) {
                messageLabel.setText("Character saved successfully!");
                refreshList();
                handleReset();
            } else {
                messageLabel.setText("Character name already exists!");
            }

        } catch (IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void handleReset() {
        nameField.clear();
        typeCombo.getSelectionModel().clearSelection();
        levelSpinner.getValueFactory().setValue(1);
        messageLabel.setText("");
    }
}
