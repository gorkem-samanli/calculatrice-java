package application;

import controler.CalculatorControler;
import javafx.application.Application;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.CalculatorModel;
import view.CalculatorGUI;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            CalculatorModel model = new CalculatorModel();
            CalculatorControler controler = new CalculatorControler(model);
            
            BorderPane root = new BorderPane();
            CalculatorGUI gui = new CalculatorGUI(root, 350, 450, controler);
            
            controler.setView(gui);

            primaryStage.setTitle("Ma calculette NPI");
            primaryStage.setScene(gui);
            primaryStage.setResizable(false);
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}