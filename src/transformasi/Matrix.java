package transformasi;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/** Matrix - panel kanan yang menampilkan matriks dengan gaya UI */
public class Matrix extends VBox {

    private final Label title;
    private final Label body;

    public Matrix() {
        setPrefWidth(260);
        setSpacing(12);
        setPadding(new Insets(16));
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #1A1D24; -fx-background-radius: 8;");

        title = new Label("Matrix Transformasi");
        title.setFont(Font.font(16));
        title.setTextFill(Color.WHITE);

        body = new Label("[ 1 0 0 ]\n[ 0 1 0 ]\n[ 0 0 1 ]");
        body.setFont(Font.font(14));
        body.setTextFill(Color.web("#00E1FF"));

        getChildren().addAll(title, body);
    }

    public void show(String text) {
        body.setText(text);
    }
}
