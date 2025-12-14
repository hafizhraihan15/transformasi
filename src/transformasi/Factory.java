package transformasi;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

public final class Factory {

    private Factory() { }

    public static Shape create(String type) {

        switch (type) {

            // 🔵 LINGKARAN (sudah benar)
            case "Lingkaran":
            case "Circle":
                Circle c = new Circle(0, 0, 60);
                c.setFill(Color.WHITE);
                return c;

            // 🟥 PERSEGI PANJANG (sudah benar)
            case "Persegi Panjang":
            case "Rectangle":
                Rectangle r = new Rectangle(-60, -40, 120, 80);
                r.setFill(Color.WHITE);
                return r;

            // 🔺 SEGITIGA — diperbaiki agar centroid = (0,0)
            case "Segitiga":
            case "Triangle":
                double s = 120;
                double h = Math.sqrt(3) / 2 * s; // tinggi segitiga

                // centroid berada 1/3 dari alas → geser ke atas
                double cyShift = h / 3;

                Polygon t = new Polygon(
                        0, -(h - cyShift),   // atas
                        -s/2, cyShift,       // kiri bawah
                        s/2, cyShift         // kanan bawah
                );
                t.setFill(Color.WHITE);
                return t;

            // 🔷 JAJARGENJANG — diperbaiki agar centroid tepat di (0,0)
            case "Jajargenjang":
            case "Parallelogram":
                double width = 140;
                double height = 100;
                double skew = 40;

                double hw = width / 2;
                double hh = height / 2;
                double halfSkew = skew / 2;

                Polygon p = new Polygon(
                        -hw + halfSkew, -hh,   // kiri atas
                        hw + halfSkew, -hh,   // kanan atas
                        hw - halfSkew,  hh,   // kanan bawah
                        -hw - halfSkew,  hh    // kiri bawah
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
