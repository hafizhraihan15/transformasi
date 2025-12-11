package transformasi;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

public class ShapeFactory {

    public static Shape createShape(String type) {

        switch (type) {

            case "Lingkaran":     // Circle
                Circle c = new Circle(0, 0, 60);
                c.setFill(Color.WHITE);
                return c;

            case "Persegi Panjang":   // Square/Rectangle
                Rectangle rect = new Rectangle(-60, -40, 120, 80); // pusat di 0,0
                rect.setFill(Color.WHITE);
                return rect;

            case "Segitiga":      // Triangle
                double size = 120;
                Polygon tri = new Polygon(
                        0, -size / Math.sqrt(3),                // atas
                        -size / 2, size / (2 * Math.sqrt(3)),   // kiri bawah
                        size / 2, size / (2 * Math.sqrt(3))     // kanan bawah
                );
                tri.setFill(Color.WHITE);
                return tri;

            case "Jajargenjang":  // Parallelogram
                double w = 140;
                double h = 100;
                double skew = 40;
                Polygon para = new Polygon(
                        -w/2, -h/2,
                        w/2, -h/2,
                        w/2 + skew, h/2,
                        -w/2 + skew, h/2
                );
                para.setFill(Color.WHITE);
                return para;

            default:
                // nama tidak dikenali → selalu fallback lingkaran
                Circle fallback = new Circle(0, 0, 50);
                fallback.setFill(Color.WHITE);
                return fallback;
        }
    }
}
