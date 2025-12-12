package transformasi;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * App - entry point. Menggabungkan Controls (kiri), Grid+shapes (tengah), Matrix (kanan).
 * Versi ini menyimpan matriks akumulatif (total) sehingga panel matriks berubah setiap klik.
 */
public class App extends Application {

    private Shape current;              // shape aktif
    private Pane layer;                 // layer untuk menaruh shape
    private Controls controls;
    private Matrix matrixView;

    // MATRICS AKUMULATIF (homogen 3x3, hanya menyimpan 2x3 karena baris terakhir selalu [0 0 1])
    private Transform.Matrix3 accumulated = Transform.Matrix3.id();

    @Override
    public void start(Stage stage) {
        controls = new Controls();
        controls.setPrefWidth(320);

        // grid area (tengah)
        double gridW = 720;
        double gridH = 680;
        Grid grid = new Grid(gridW, gridH);

        layer = new Pane();
        layer.setPrefSize(gridW, gridH);

        StackPane canvas = new StackPane(grid, layer);
        canvas.setMaxSize(gridW, gridH);

        // matrix panel (kanan) — gunakan komponen Matrix
        matrixView = new Matrix();
        matrixView.setPrefWidth(240);
        matrixView.show("Matrix (Total):\n\n" + MatrixFmt.format(accumulated));

        // layout: kiri - tengah - kanan
        HBox root = new HBox(20, controls, canvas, matrixView);
        root.setPadding(new Insets(18));
        root.setStyle("-fx-background-color: #111319;");
        root.setAlignment(Pos.CENTER_LEFT);

        // buat shape awal
        spawn(controls.shapeBox.getValue());
        controls.shapeBox.setOnAction(e -> spawn(controls.shapeBox.getValue()));

        // TRANSLATE
        controls.btnTranslate.setOnAction(e -> {
            if (current == null) return;
            addGhost();

            double dx = toNum(controls.tx.getText(), 0);
            double dy = toNum(controls.ty.getText(), 0);

            // incremental matrix N
            Transform.Matrix3 N = Transform.translation(dx, dy);

            // update accumulated: accumulated = accumulated * N (apply N after accumulated)
            accumulated = accumulated.multiply(N);

            // Tampilkan incremental + total
            matrixView.show(
                    "Incremental (Translation):\n" +
                            MatrixFmt.format(N) +
                            "\n\nTotal Matrix:\n" +
                            MatrixFmt.format(accumulated)
            );

            // Dekomposisi untuk animasi properti JavaFX
            Transform.Decomposed d = Transform.decompose(accumulated);

            Timeline anim = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(current.translateXProperty(), current.getTranslateX()),
                            new KeyValue(current.translateYProperty(), current.getTranslateY())
                    ),
                    new KeyFrame(Duration.seconds(0.6),
                            new KeyValue(current.translateXProperty(), d.tx),
                            new KeyValue(current.translateYProperty(), d.ty)
                    )
            );
            anim.play();
        });

        // ROTATE
        controls.btnRotate.setOnAction(e -> {
            if (current == null) return;
            addGhost();

            double deg = toNum(controls.angle.getText(), 0);

            Transform.Matrix3 N = Transform.rotation(deg);

            accumulated = accumulated.multiply(N);

            matrixView.show(
                    "Incremental (Rotation " + deg + "°):\n" +
                            MatrixFmt.format(N) +
                            "\n\nTotal Matrix:\n" +
                            MatrixFmt.format(accumulated)
            );

            Transform.Decomposed d = Transform.decompose(accumulated);

            Timeline anim = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(current.rotateProperty(), current.getRotate())
                    ),
                    new KeyFrame(Duration.seconds(0.6),
                            new KeyValue(current.rotateProperty(), d.rotationDeg)
                    )
            );
            anim.play();
        });

        // SCALE
        controls.btnScale.setOnAction(e -> {
            if (current == null) return;
            addGhost();

            double sx = toNum(controls.sx.getText(), 1);
            double sy = toNum(controls.sy.getText(), 1);

            Transform.Matrix3 N = Transform.scale(sx, sy);

            accumulated = accumulated.multiply(N);

            matrixView.show(
                    "Incremental (Scale):\n" +
                            MatrixFmt.format(N) +
                            "\n\nTotal Matrix:\n" +
                            MatrixFmt.format(accumulated)
            );

            Transform.Decomposed d = Transform.decompose(accumulated);

            Timeline anim = new Timeline(
                    new KeyFrame(Duration.ZERO,
                            new KeyValue(current.scaleXProperty(), current.getScaleX()),
                            new KeyValue(current.scaleYProperty(), current.getScaleY())
                    ),
                    new KeyFrame(Duration.seconds(0.6),
                            new KeyValue(current.scaleXProperty(), d.scaleX),
                            new KeyValue(current.scaleYProperty(), d.scaleY)
                    )
            );
            anim.play();
        });

        // RESET
        controls.btnReset.setOnAction(e -> {
            layer.getChildren().removeIf(n -> n != current);

            if (current != null) {
                current.setTranslateX(0);
                current.setTranslateY(0);
                current.setRotate(0);
                current.setScaleX(1);
                current.setScaleY(1);
                center();
            }

            // reset accumulated matrix
            accumulated = Transform.Matrix3.id();

            controls.tx.setText("0");
            controls.ty.setText("0");
            controls.angle.setText("0");
            controls.sx.setText("1");
            controls.sy.setText("1");

            matrixView.show("Matrix Reset\n\n[ 1 0 0 ]\n[ 0 1 0 ]\n[ 0 0 1 ]");
        });

        Scene scene = new Scene(root, 1250, 620, Color.BLACK);
        stage.setScene(scene);
        stage.setTitle("Transformasi Linear - Refactor (Singkat)");
        stage.show();
    }

    /**
     * spawn - membuat shape baru, menaruh di tengah layer, dan mereset state transform local
     * juga mereset accumulated agar transform untuk shape baru dimulai dari identitas.
     */
    private void spawn(String type) {
        layer.getChildren().clear();
        current = Factory.create(type);

        double cx = layer.getPrefWidth() / 2.0;
        double cy = layer.getPrefHeight() / 2.0;

        current.setLayoutX(cx);
        current.setLayoutY(cy);

        current.setTranslateX(0);
        current.setTranslateY(0);
        current.setRotate(0);
        current.setScaleX(1);
        current.setScaleY(1);

        layer.getChildren().add(current);
        attachDrag(current);

        // reset accumulated ketika spawn shape baru
        accumulated = Transform.Matrix3.id();
        matrixView.show("Matrix (Total):\n\n" + MatrixFmt.format(accumulated));
    }

    private void center() {
        if (current == null) return;
        double cx = layer.getWidth() / 2.0;
        double cy = layer.getHeight() / 2.0;
        current.setLayoutX(cx);
        current.setLayoutY(cy);
    }

    private void attachDrag(Shape s) {
        final double[] press = new double[2];
        final double[] init = new double[2];

        s.setOnMousePressed((MouseEvent e) -> {
            press[0] = e.getSceneX();
            press[1] = e.getSceneY();
            init[0] = s.getTranslateX();
            init[1] = s.getTranslateY();
            e.consume();
        });

        s.setOnMouseDragged((MouseEvent e) -> {
            double dx = e.getSceneX() - press[0];
            double dy = e.getSceneY() - press[1];

            s.setTranslateX(init[0] + dx);
            s.setTranslateY(init[1] + dy);

            controls.tx.setText(String.format("%.1f", s.getTranslateX()));
            controls.ty.setText(String.format("%.1f", s.getTranslateY()));

            // === TAMPILKAN MATRICS SAAT DRAG ===
            Transform.Matrix3 M = Transform.compose(
                    s.getScaleX(),
                    s.getScaleY(),
                    s.getRotate(),
                    s.getTranslateX(),
                    s.getTranslateY()
            );
            matrixView.show("Current Transform (Drag):\n\n" + MatrixFmt.format(M));

            e.consume();
        });
    }


    private void addGhost() {
        if (current == null) return;
        Shape ghost = Factory.create(controls.shapeBox.getValue());
        ghost.setLayoutX(current.getLayoutX());
        ghost.setLayoutY(current.getLayoutY());
        ghost.setTranslateX(current.getTranslateX());
        ghost.setTranslateY(current.getTranslateY());
        ghost.setRotate(current.getRotate());
        ghost.setScaleX(current.getScaleX());
        ghost.setScaleY(current.getScaleY());
        ghost.setFill(Color.rgb(150,150,150,0.25));
        ghost.setStroke(Color.rgb(200,200,200,0.45));
        ghost.setStrokeWidth(2);
        layer.getChildren().add(0, ghost);
    }

    private double toNum(String s, double def) {
        try { return Double.parseDouble(s); }
        catch (Exception e) { return def; }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
