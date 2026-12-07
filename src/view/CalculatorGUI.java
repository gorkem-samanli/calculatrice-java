package view;

import controler.CalculatorControler;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.util.List;

public class CalculatorGUI extends Scene implements CalculatorGUIInterface {

    private CalculatorControler controler;
    private Label accuLabel;
    private TextArea stackArea;

    public CalculatorGUI(Parent root, double width, double height, CalculatorControler controler) {
        super(root, width, height);
        this.controler = controler;
        buildUI((BorderPane) root);
    }

    private void buildUI(BorderPane root) {
        stackArea = new TextArea();
        stackArea.setEditable(false);
        stackArea.setPrefRowCount(5);

        accuLabel = new Label(""); 
        accuLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox topBox = new VBox(5, stackArea, accuLabel);
        topBox.setPadding(new Insets(10));
        root.setTop(topBox);

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));

        String[][] labels = {
            {"7", "8", "9"},
            {"4", "5", "6"},
            {"1", "2", "3"},
            {"0", ".", "+/-"}
        };

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 3; c++) {
                String txt = labels[r][c];
                Button btn = new Button(txt);
                btn.setPrefSize(50, 40);
                btn.setOnAction(e -> {
                    if (txt.equals("+/-")) {
                        controler.sendOpposite();
                    } else {
                        controler.sendChar(txt.charAt(0));
                    }
                });
                grid.add(btn, c, r);
            }
        }

        Button btnAdd = new Button("+");
        btnAdd.setOnAction(e -> controler.sendAdd());

        Button btnSub = new Button("-");
        btnSub.setOnAction(e -> controler.sendSubstract());

        Button btnMul = new Button("*");
        btnMul.setOnAction(e -> controler.sendMultiply());

        Button btnDiv = new Button("/");
        btnDiv.setOnAction(e -> controler.sendDivide());

        Button btnPush = new Button("Push");
        btnPush.setOnAction(e -> controler.sendPush());

        Button btnClear = new Button("Clear");
        btnClear.setOnAction(e -> controler.sendClear());

        Button btnSwap = new Button("Swap");
        btnSwap.setOnAction(e -> controler.sendSwap());

        Button btnDrop = new Button("Drop");
        btnDrop.setOnAction(e -> controler.sendDrop());

        grid.add(btnAdd, 3, 0);
        grid.add(btnSub, 3, 1);
        grid.add(btnMul, 3, 2);
        grid.add(btnDiv, 3, 3);
        
        grid.add(btnPush, 4, 0);
        grid.add(btnClear, 4, 1);
        grid.add(btnSwap, 4, 2);
        grid.add(btnDrop, 4, 3);

        root.setCenter(grid);
    }

    @Override
    public void affiche() {
    }

    @Override
    public void change(String accu) {
        accuLabel.setText(accu);
    }

    @Override
    public void change(List<Double> stackData) {
        StringBuilder sb = new StringBuilder();
        for (int i = stackData.size() - 1; i >= 0; i--) {
            sb.append(stackData.get(i)).append("\n");
        }
        stackArea.setText(sb.toString());
    }
}