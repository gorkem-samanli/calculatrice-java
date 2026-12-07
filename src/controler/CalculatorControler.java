package controler;

import model.CalculatorModel;
import view.CalculatorGUIInterface;
import java.util.List;

public class CalculatorControler implements CalculatorControlerInterface {

    private CalculatorModel model;
    private CalculatorGUIInterface view;
    private boolean isNewInput = false;

    public CalculatorControler(CalculatorModel model) {
        this.model = model;
    }

    public void setView(CalculatorGUIInterface view) {
        this.view = view;
    }

    public void sendChar(char c) {
        String current = model.getAccu();

        if (current.startsWith("Erreur")) {
            current = "";
            isNewInput = false;
        }

        if (isNewInput) {
            model.push();
            current = "";
            isNewInput = false;
        }

        if (c == '.') {
            if (current.contains(".")) {
                model.setAccu("Erreur: Trop de virgules");
                notifyView();
                return;
            } else if (current.isEmpty()) {
                current = "0";
            }
        }

        model.setAccu(current + c);
        notifyView();
    }

    public void sendAdd() {
        model.add();
        isNewInput = true;
        notifyView();
    }

    public void sendSubstract() {
        model.substract();
        isNewInput = true;
        notifyView();
    }

    public void sendMultiply() {
        model.multiply();
        isNewInput = true;
        notifyView();
    }

    public void sendDivide() {
        model.divide();
        isNewInput = true;
        notifyView();
    }

    public void sendPush() {
        model.push();
        isNewInput = false;
        notifyView();
    }

    public void sendPop() {
        model.pop();
        isNewInput = true;
        notifyView();
    }

    public void sendDrop() {
        model.drop();
        notifyView();
    }

    public void sendSwap() {
        model.swap();
        notifyView();
    }

    public void sendClear() {
        model.clear();
        isNewInput = false;
        notifyView();
    }

    public void sendOpposite() {
        model.opposite();
        notifyView();
    }

    @Override
    public void change(String accu) {
        model.setAccu(accu);
        notifyView();
    }

    @Override
    public void change(List<Double> stackData) {
        notifyView();
    }

    private void notifyView() {
        if (view != null) {
            view.change(model.getAccu());
            view.change(model.getMemory());
        }
    }
}
