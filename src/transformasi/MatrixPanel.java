package transformasi;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class MatrixPanel extends VBox {

    private final Label title;
    private final Label matrixLabel;

    public MatrixPanel() {
        setPrefWidth(260);
        setSpacing(15);
        setPadding(new Insets(18));
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #1A1D24; -fx-background-radius: 8;");

        title = new Label("Matrix Transformasi");
        title.setFont(Font.font(18));
        title.setTextFill(Color.WHITE);

        matrixLabel = new Label("[ 1 0 0 ]\n[ 0 1 0 ]\n[ 0 0 1 ]");
        matrixLabel.setFont(Font.font(16));
        matrixLabel.setTextFill(Color.valueOf("#00E1FF"));

        getChildren().addAll(title, matrixLabel);
    }

    public void showMatrix(String matrixText) {
        matrixLabel.setText(matrixText);
    }
}
