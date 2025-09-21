package view;

import controller.DictionaryController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class DictionaryView extends Application {
    private DictionaryController controller;

    public void init() {
        controller = new DictionaryController();
    }

    public void start(Stage stage) {
        Label prompt = new Label("Enter a word:");
        TextField wordField = new TextField();
        Label resultLabel = new Label();
        Button searchButton = new Button("Search");

        FlowPane pane = new FlowPane();
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.getChildren().addAll(prompt, wordField, searchButton, resultLabel);

        searchButton.setOnAction(e -> {
            String word = wordField.getText();
            String meaning = controller.searchWord(word);
            resultLabel.setText(meaning);
        });

        Scene scene = new Scene(pane, 400, 150);
        stage.setScene(scene);
        stage.setTitle("Virtual Dictionary");
        stage.show();
    }
}
