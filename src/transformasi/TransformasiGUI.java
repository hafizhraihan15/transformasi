package transformasi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class TransformasiGUI extends Application {

    @Override
    public void start(Stage stage) {

        // =======================
        //   OBJEK BEFORE & AFTER
        // =======================
        Rectangle rectBefore = new Rectangle(120, 70, Color.web("#4A90E2"));
        rectBefore.setArcWidth(20);
        rectBefore.setArcHeight(20);

        Rectangle rectAfter = new Rectangle(120, 70, Color.web("#FFB74D"));
        rectAfter.setArcWidth(20);
        rectAfter.setArcHeight(20);

        // Label + Rectangle dalam VBox
        VBox beforeBox = new VBox(20, new Label("Sebelum Transformasi"), rectBefore);
        VBox afterBox = new VBox(20, new Label("Sesudah Transformasi"), rectAfter);

        beforeBox.setAlignment(Pos.CENTER);
        afterBox.setAlignment(Pos.CENTER);

        HBox objekBox = new HBox(60, beforeBox, afterBox);
        objekBox.setAlignment(Pos.CENTER);

        // =======================
        //        INPUT
        // =======================
        TextField tx = new TextField();
        TextField ty = new TextField();
        TextField angle = new TextField();
        TextField sx = new TextField();
        TextField sy = new TextField();

        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);

        inputGrid.add(new Label("Translate X:"), 0, 0);
        inputGrid.add(tx, 1, 0);

        inputGrid.add(new Label("Translate Y:"), 0, 1);
        inputGrid.add(ty, 1, 1);

        inputGrid.add(new Label("Rotate (°):"), 0, 2);
        inputGrid.add(angle, 1, 2);

        inputGrid.add(new Label("Scale X:"), 0, 3);
        inputGrid.add(sx, 1, 3);

        inputGrid.add(new Label("Scale Y:"), 0, 4);
        inputGrid.add(sy, 1, 4);

       //membuat tombol
        Button btnTranslate = new Button("Translate");
        Button btnRotate = new Button("Rotate");
        Button btnScale = new Button("Scale");
        Button btnReset = new Button("Reset");

        btnTranslate.setPrefWidth(90);
        btnRotate.setPrefWidth(90);
        btnScale.setPrefWidth(90);
        btnReset.setPrefWidth(90);

        HBox btnBox = new HBox(12, btnTranslate, btnRotate, btnScale, btnReset);
        btnBox.setAlignment(Pos.CENTER);

        //memberi aksi terhadap tombol dibuat
        btnTranslate.setOnAction(e -> {
            rectAfter.setTranslateX(Double.parseDouble(tx.getText()));
            rectAfter.setTranslateY(Double.parseDouble(ty.getText()));
        });

        btnRotate.setOnAction(e -> {
            rectAfter.setRotate(Double.parseDouble(angle.getText()));
        });

        btnScale.setOnAction(e -> {
            rectAfter.setScaleX(Double.parseDouble(sx.getText()));
            rectAfter.setScaleY(Double.parseDouble(sy.getText()));
        });

        btnReset.setOnAction(e -> {
            rectAfter.setTranslateX(0);
            rectAfter.setTranslateY(0);
            rectAfter.setRotate(0);
            rectAfter.setScaleX(1);
            rectAfter.setScaleY(1);
        });


        VBox panel = new VBox(15, inputGrid, btnBox);
        panel.setPadding(new Insets(18));
        panel.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.20), 12, 0, 0, 4);"
        );

       //background
        VBox root = new VBox(40, objekBox, panel);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.TOP_CENTER);

        // background gradasi lembut
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #eef2f7, #d9e4f0);"
        );

        Scene scene = new Scene(root, 780, 550);
        stage.setTitle("Transformasi GUI");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
