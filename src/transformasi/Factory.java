package transformasi;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

/** Factory - membuat shape dengan pusat di (0,0) agar transform konsisten */
public final class Factory {

    private Factory() { }

    public static Shape create(String type) {
        switch (type) {
            case "Lingkaran":
            case "Circle":
                Circle c = new Circle(0, 0, 60);
                c.setFill(Color.WHITE);
                return c;

            case "Persegi Panjang":
            case "Rectangle":
                Rectangle r = new Rectangle(-60, -40, 120, 80);
                r.setFill(Color.WHITE);
                return r;

            case "Segitiga":
            case "Triangle":
                double size = 120;
                Polygon t = new Polygon(
                        0, -size / Math.sqrt(3),
                        -size / 2, size / (2 * Math.sqrt(3)),
                        size / 2, size / (2 * Math.sqrt(3))
                );
                t.setFill(Color.WHITE);
                return t;

            case "Jajargenjang":
            case "Parallelogram":
                double w = 140, h = 100, skew = 40;
                Polygon p = new Polygon(
                        -w/2, -h/2,
                        w/2, -h/2,
                        w/2 + skew, h/2,
                        -w/2 + skew, h/2
                );
                p.setFill(Color.WHITE);
                return p;

            default:
                Circle fallback = new Circle(0,0,50);
                fallback.setFill(Color.WHITE);
                return fallback;
        }
    }
}
