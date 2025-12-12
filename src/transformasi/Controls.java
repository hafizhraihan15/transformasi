package transformasi;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class Controls extends VBox {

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

    public Controls() {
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

        Label l = new Label("Pilih Objek:");
        l.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        shapeBox.getItems().addAll("Persegi Panjang", "Lingkaran", "Segitiga", "Jajargenjang");
        shapeBox.setValue("Persegi Panjang");
        shapeBox.setPrefWidth(200);

        // STYLE UTAMA
        shapeBox.setStyle(
                "-fx-background-color: #2a2e37;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: white;" +
                        "-fx-border-color: rgba(255,255,255,0.15);" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;"
        );

        // AGAR TEKS COMBOBOX SELALU PUTIH
        shapeBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setTextFill(Color.WHITE);
                setStyle("-fx-background-color: #2a2e37;");
            }
        });

        shapeBox.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
                setTextFill(Color.WHITE);
                setStyle("-fx-background-color: #2a2e37;");
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(14);

        inputRow(grid, "Translate X:", tx, 0);
        inputRow(grid, "Translate Y:", ty, 1);
        inputRow(grid, "Rotate (°):", angle, 2);
        inputRow(grid, "Scale X:", sx, 3);
        inputRow(grid, "Scale Y:", sy, 4);

        style(btnTranslate);
        style(btnRotate);
        style(btnScale);
        style(btnReset);

        btnTranslate.setMaxWidth(Double.MAX_VALUE);
        btnRotate.setMaxWidth(Double.MAX_VALUE);
        btnScale.setMaxWidth(Double.MAX_VALUE);
        btnReset.setMaxWidth(Double.MAX_VALUE);

        VBox btnCol = new VBox(12, btnTranslate, btnRotate, btnScale, btnReset);
        btnCol.setAlignment(Pos.CENTER);
        btnCol.setFillWidth(true);

        getChildren().addAll(l, shapeBox, grid, btnCol);
    }

    private void inputRow(GridPane g, String label, TextField f, int r) {
        Label L = new Label(label);
        L.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
        f.setStyle(
                "-fx-background-color: #2e323b; -fx-text-fill: white;" +
                        "-fx-background-radius: 6; -fx-border-radius: 6;" +
                        "-fx-border-color: rgba(255,255,255,0.1);"
        );
        f.setPrefWidth(100);
        g.add(L, 0, r);
        g.add(f, 1, r);
    }

    private void style(Button b) {
        b.setPrefWidth(Double.MAX_VALUE);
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
