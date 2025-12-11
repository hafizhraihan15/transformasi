package transformasi;

import javafx.beans.InvalidationListener;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class GridBackground extends Pane {

    private final Canvas canvas = new Canvas();
    private final double CELL = 50; // grid spacing

    public GridBackground() {
        getChildren().add(canvas);

        // canvas mengikuti ukuran pane
        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());

        InvalidationListener redraw = obs -> draw();
        widthProperty().addListener(redraw);
        heightProperty().addListener(redraw);

        draw();
    }

    public GridBackground(double w, double h) {
        this();
        setPrefSize(w, h);
    }

    private void draw() {
        double w = Math.max(1, canvas.getWidth());
        double h = Math.max(1, canvas.getHeight());
        GraphicsContext g = canvas.getGraphicsContext2D();

        g.clearRect(0, 0, w, h);

        // background
        g.setFill(Color.web("#1A1D24"));
        g.fillRect(0, 0, w, h);

        // grid lines
        g.setStroke(Color.web("#2A303A"));
        g.setLineWidth(0.6);

        for (double x = 0; x <= w; x += CELL) {
            g.strokeLine(x, 0, x, h);
        }

        for (double y = 0; y <= h; y += CELL) {
            g.strokeLine(0, y, w, y);
        }
    }
}
