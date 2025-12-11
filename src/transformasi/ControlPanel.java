package transformasi;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class ControlPanel extends VBox {

    public TextField tx = new TextField();
    public TextField ty = new TextField();
    public TextField angle = new TextField();
    public TextField sx = new TextField();
    public TextField sy = new TextField();
    public ComboBox<String> shapeBox = new ComboBox<>();

    public Button btnTranslate = new Button("Translate");
    public Button btnRotate = new Button("Rotate");
    public Button btnScale = new Button("Scale");
    public Button btnReset = new Button("Reset");

    public ControlPanel() {

        // PANEL STYLE
        setPadding(new Insets(22));
        setSpacing(20);
        setAlignment(Pos.CENTER);

        setStyle(
                "-fx-background-color: #1b1e24;" +
                        "-fx-background-radius: 18;" +
                        "-fx-border-radius: 18;" +
                        "-fx-border-color: rgba(255,255,255,0.05);" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.45), 25, 0, 0, 10);"
        );

        // SHAPE SELECTOR
        Label pilih = new Label("Pilih Objek:");
        pilih.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        shapeBox.getItems().addAll("Persegi Panjang", "Lingkaran", "Segitiga", "Jajargenjang");
        shapeBox.setValue("Persegi Panjang");

        shapeBox.setStyle(
                "-fx-background-color: #2a2e37;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: white;" +
                        "-fx-border-color: rgba(255,255,255,0.15);" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;"
        );

        shapeBox.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);
                    setStyle("-fx-text-fill: white; -fx-background-color: #2a2e37;");
                }
            }
        });

        shapeBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(item);
                setStyle("-fx-text-fill: white;");
            }
        });

        shapeBox.setPrefWidth(200);

        // GRID INPUT
        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(14);

        createInputRow(grid, "Translate X:", tx, 0);
        createInputRow(grid, "Translate Y:", ty, 1);
        createInputRow(grid, "Rotate (°):", angle, 2);
        createInputRow(grid, "Scale X:", sx, 3);
        createInputRow(grid, "Scale Y:", sy, 4);

        // BUTTON STYLING
        styleButton(btnTranslate);
        styleButton(btnRotate);
        styleButton(btnScale);
        styleButton(btnReset);

        // Tombol vertikal (berjejer ke bawah)
        btnTranslate.setMaxWidth(Double.MAX_VALUE);
        btnRotate.setMaxWidth(Double.MAX_VALUE);
        btnScale.setMaxWidth(Double.MAX_VALUE);
        btnReset.setMaxWidth(Double.MAX_VALUE);

        VBox btnRow = new VBox(12, btnTranslate, btnRotate, btnScale, btnReset);
        btnRow.setAlignment(Pos.CENTER);
        btnRow.setFillWidth(true);

        getChildren().addAll(pilih, shapeBox, grid, btnRow);
    }

    private void createInputRow(GridPane grid, String labelText, TextField field, int row) {
        Label l = new Label(labelText);
        l.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
        field.setStyle(
                "-fx-background-color: #2e323b; -fx-text-fill: white;" +
                        "-fx-background-radius: 6; -fx-border-radius: 6;" +
                        "-fx-border-color: rgba(255,255,255,0.1);"
        );
        field.setPrefWidth(100);

        grid.add(l, 0, row);
        grid.add(field, 1, row);
    }

    // Styling tombol
    private void styleButton(Button b) {

        b.setPrefWidth(Double.MAX_VALUE); // AGAR TIDAK TERPOTONG

        b.setStyle(
                "-fx-background-color: #2f3540;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: rgba(255,255,255,0.1);" +
                        "-fx-padding: 8 14 8 14;" +
                        "-fx-font-size: 13px;"
        );

        b.setOnMouseEntered(e -> b.setStyle(
                "-fx-background-color: #3b414d;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: rgba(255,255,255,0.15);" +
                        "-fx-padding: 8 14 8 14;" +
                        "-fx-font-size: 13px;"
        ));

        b.setOnMouseExited(e -> b.setStyle(
                "-fx-background-color: #2f3540;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: rgba(255,255,255,0.1);" +
                        "-fx-padding: 8 14 8 14;" +
                        "-fx-font-size: 13px;"
        ));
    }
}
