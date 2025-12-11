package transformasi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class Main extends Application {

    private Shape currentShape;
    private Pane objectLayer;
    private ControlPanel controls;

    // =============== NEW: PANEL MATRIX DIKANAN ======================
    private TextArea matrixView;

    @Override
    public void start(Stage stage) {

        // --- CONTROL PANEL (kiri) ---
        controls = new ControlPanel();
        controls.setPrefWidth(320);

        // --- AREA GRID + OBJECT (tengah) ---
        double gridW = 720;
        double gridH = 680;
        GridBackground grid = new GridBackground(gridW, gridH);

        objectLayer = new Pane();
        objectLayer.setPrefSize(gridW, gridH);

        StackPane objectArea = new StackPane(grid, objectLayer);
        objectArea.setMaxSize(gridW, gridH);

        // =============== NEW: PANEL MATRIX DIKANAN ======================
        matrixView = new TextArea();
        matrixView.setEditable(false);
        matrixView.setPrefWidth(220);
        matrixView.setStyle("-fx-control-inner-background:#20232A; -fx-text-fill:white; -fx-font-family:consolas; -fx-font-size:13;");
        VBox matrixPane = new VBox(10, matrixView);
        matrixPane.setPadding(new Insets(10));
        matrixPane.setPrefWidth(240);
        matrixPane.setStyle("-fx-background-color:#1A1C22; -fx-border-color:#333;");

        // --- tata layout kiri → tengah → kanan ---
        HBox root = new HBox(20, controls, objectArea, matrixPane);
        root.setPadding(new Insets(18));
        root.setStyle("-fx-background-color: #111319;");
        root.setAlignment(Pos.CENTER_LEFT);

        // ====================================================

        // buat shape pertama
        createAndAddShape(controls.shapeBox.getValue());
        controls.shapeBox.setOnAction(e -> createAndAddShape(controls.shapeBox.getValue()));

        // =======================
        // TRANSLASI
        // =======================
        controls.btnTranslate.setOnAction(e -> {
            if (currentShape == null) return;
            addGhostFromCurrent();

            double tx = parseOrDefault(controls.tx.getText(), 0);
            double ty = parseOrDefault(controls.ty.getText(), 0);

            double targetX = currentShape.getTranslateX() + tx;
            double targetY = currentShape.getTranslateY() + ty;

            Timeline anim = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(currentShape.translateXProperty(), currentShape.getTranslateX()),
                            new KeyValue(currentShape.translateYProperty(), currentShape.getTranslateY())
                    ),
                    new KeyFrame(Duration.seconds(0.6),
                            new KeyValue(currentShape.translateXProperty(), targetX),
                            new KeyValue(currentShape.translateYProperty(), targetY)
                    )
            );
            anim.play();

            // =============== NEW: MATRIX ======================
            updateMatrix("Translasi", new double[][]{
                    {1, 0, tx},
                    {0, 1, ty},
                    {0, 0, 1}
            });
        });

        // =======================
        // ROTASI
        // =======================
        controls.btnRotate.setOnAction(e -> {
            if (currentShape == null) return;
            addGhostFromCurrent();

            double deg = parseOrDefault(controls.angle.getText(), 0);
            double targetRot = currentShape.getRotate() + deg;

            Timeline anim = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(currentShape.rotateProperty(), currentShape.getRotate())
                    ),
                    new KeyFrame(Duration.seconds(0.6),
                            new KeyValue(currentShape.rotateProperty(), targetRot)
                    )
            );
            anim.play();

            double rad = Math.toRadians(deg);

            // =============== NEW: MATRIX ======================
            updateMatrix("Rotasi", new double[][]{
                    {Math.cos(rad), -Math.sin(rad), 0},
                    {Math.sin(rad),  Math.cos(rad), 0},
                    {0, 0, 1}
            });
        });

        // =======================
        // SKALA
        // =======================
        controls.btnScale.setOnAction(e -> {
            if (currentShape == null) return;
            addGhostFromCurrent();

            double scx = parseOrDefault(controls.sx.getText(), 1);
            double scy = parseOrDefault(controls.sy.getText(), 1);

            double targetX = currentShape.getScaleX() * scx;
            double targetY = currentShape.getScaleY() * scy;

            Timeline anim = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(currentShape.scaleXProperty(), currentShape.getScaleX()),
                            new KeyValue(currentShape.scaleYProperty(), currentShape.getScaleY())
                    ),
                    new KeyFrame(Duration.seconds(0.6),
                            new KeyValue(currentShape.scaleXProperty(), targetX),
                            new KeyValue(currentShape.scaleYProperty(), targetY)
                    )
            );
            anim.play();

            // =============== NEW: MATRIX ======================
            updateMatrix("Skala", new double[][]{
                    {scx, 0, 0},
                    {0, scy, 0},
                    {0, 0, 1}
            });
        });

        // RESET
        controls.btnReset.setOnAction(e -> {
            objectLayer.getChildren().removeIf(node -> node != currentShape);

            if (currentShape != null) {
                currentShape.setTranslateX(0);
                currentShape.setTranslateY(0);
                currentShape.setRotate(0);
                currentShape.setScaleX(1);
                currentShape.setScaleY(1);
                centerCurrentShape();
            }

            controls.tx.setText("0");
            controls.ty.setText("0");
            controls.angle.setText("0");
            controls.sx.setText("1");
            controls.sy.setText("1");

            matrixView.setText("Matrix Reset\n\n[1 0 0]\n[0 1 0]\n[0 0 1]");
        });

        // ====================================================
        Scene scene = new Scene(root, 1250, 620, Color.BLACK);
        stage.setScene(scene);
        stage.setTitle("Transformasi Linear dengan Matrix Panel");
        stage.show();
    }


    // =====================================================================
    // ======================= METHOD TAMBAHAN MATRIX =======================
    // =====================================================================
    private void updateMatrix(String label, double[][] M) {
        matrixView.setText(
                label + ":\n\n" +
                        String.format("[ %.3f   %.3f   %.3f ]\n", M[0][0], M[0][1], M[0][2]) +
                        String.format("[ %.3f   %.3f   %.3f ]\n", M[1][0], M[1][1], M[1][2]) +
                        String.format("[ %.3f   %.3f   %.3f ]",   M[2][0], M[2][1], M[2][2])
        );
    }

    // =====================================================================

    private void createAndAddShape(String shapeType) {
        objectLayer.getChildren().clear();
        currentShape = ShapeFactory.createShape(shapeType);

        double cx = objectLayer.getPrefWidth() / 2.0;
        double cy = objectLayer.getPrefHeight() / 2.0;

        currentShape.setLayoutX(cx);
        currentShape.setLayoutY(cy);

        currentShape.setTranslateX(0);
        currentShape.setTranslateY(0);
        currentShape.setRotate(0);
        currentShape.setScaleX(1);
        currentShape.setScaleY(1);

        objectLayer.getChildren().add(currentShape);
        attachDragHandlers(currentShape);
    }

    private void centerCurrentShape() {
        if (currentShape == null) return;
        double cx = objectLayer.getWidth() / 2.0;
        double cy = objectLayer.getHeight() / 2.0;
        currentShape.setLayoutX(cx);
        currentShape.setLayoutY(cy);
    }

    private void attachDragHandlers(Shape shape) {
        final double[] press = new double[2];
        final double[] initTranslate = new double[2];

        shape.setOnMousePressed((MouseEvent e) -> {
            press[0] = e.getSceneX();
            press[1] = e.getSceneY();
            initTranslate[0] = shape.getTranslateX();
            initTranslate[1] = shape.getTranslateY();
            e.consume();
        });

        shape.setOnMouseDragged((MouseEvent e) -> {
            double dx = e.getSceneX() - press[0];
            double dy = e.getSceneY() - press[1];

            shape.setTranslateX(initTranslate[0] + dx);
            shape.setTranslateY(initTranslate[1] + dy);

            controls.tx.setText(String.format("%.1f", shape.getTranslateX()));
            controls.ty.setText(String.format("%.1f", shape.getTranslateY()));
            e.consume();
        });
    }

    private void addGhostFromCurrent() {
        if (currentShape == null) return;

        Shape ghost = ShapeFactory.createShape(controls.shapeBox.getValue());

        ghost.setLayoutX(currentShape.getLayoutX());
        ghost.setLayoutY(currentShape.getLayoutY());
        ghost.setTranslateX(currentShape.getTranslateX());
        ghost.setTranslateY(currentShape.getTranslateY());
        ghost.setRotate(currentShape.getRotate());
        ghost.setScaleX(currentShape.getScaleX());
        ghost.setScaleY(currentShape.getScaleY());

        ghost.setFill(Color.rgb(150,150,150,0.25));
        ghost.setStroke(Color.rgb(200,200,200,0.45));
        ghost.setStrokeWidth(2);

        objectLayer.getChildren().add(0, ghost);
    }

    private double parseOrDefault(String s, double def) {
        try { return Double.parseDouble(s); }
        catch (Exception e) { return def; }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
