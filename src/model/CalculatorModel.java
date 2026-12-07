package model;

import java.util.Stack;

public class CalculatorModel implements CalculatorModelInterface {

    private String accu;
    private Stack<Double> memory;

    public CalculatorModel() {
        this.accu = ""; // Valeur par défaut vide 
        this.memory = new Stack<>();
    }

    public String getAccu() {
        return accu;
    }

    public void setAccu(String accu) {
        this.accu = accu;
    }

    public Stack<Double> getMemory() {
        return memory;
    }

    private double parseAccu() {
        if (accu == null || accu.isEmpty() || accu.startsWith("Erreur")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(accu);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    @Override
    public void push() {
        if (!accu.isEmpty() && !accu.startsWith("Erreur")) {
            double val = parseAccu();
            memory.push(val);
            this.accu = "";
        }
    }

    @Override
    public void pop() {
        if (!memory.isEmpty()) {
            double val = memory.pop();
            this.accu = String.valueOf(val);
        }
    }

    @Override
    public void drop() {
        if (!memory.isEmpty()) {
            memory.pop();
        }
    }

    @Override
    public void swap() {
        if (memory.size() >= 2) {
            double first = memory.pop();
            double second = memory.pop();
            memory.push(first);
            memory.push(second);
        }
    }

    @Override
    public void clear() {
        this.accu = "";
        this.memory.clear();
    }

    @Override
    public void opposite() {
        if (!accu.isEmpty() && !accu.startsWith("Erreur")) {
            double val = parseAccu();
            val = -val;
            this.accu = String.valueOf(val);
        } else if (!memory.isEmpty()) {
            double topVal = memory.pop();
            memory.push(-topVal);
        }
    }

    @Override
    public void add() {
        if (memory.size() >= 2) {
            double val2 = memory.pop();
            double val1 = memory.pop();
            this.accu = String.valueOf(val1 + val2);
        } else if (memory.size() == 1 && !accu.isEmpty() && !accu.startsWith("Erreur")) {
            double val2 = parseAccu();
            double val1 = memory.pop();
            this.accu = String.valueOf(val1 + val2);
        }
    }

    @Override
    public void substract() {
        if (memory.size() >= 2) {
            double val2 = memory.pop();
            double val1 = memory.pop();
            this.accu = String.valueOf(val1 - val2);
        } else if (memory.size() == 1 && !accu.isEmpty() && !accu.startsWith("Erreur")) {
            double val2 = parseAccu();
            double val1 = memory.pop();
            this.accu = String.valueOf(val1 - val2);
        }
    }

    @Override
    public void multiply() {
        if (memory.size() >= 2) {
            double val2 = memory.pop();
            double val1 = memory.pop();
            this.accu = String.valueOf(val1 * val2);
        } else if (memory.size() == 1 && !accu.isEmpty() && !accu.startsWith("Erreur")) {
            double val2 = parseAccu();
            double val1 = memory.pop();
            this.accu = String.valueOf(val1 * val2);
        }
    }

    @Override
    public void divide() {
        if (memory.size() >= 2) {
            double val2 = memory.pop();
            if (val2 != 0.0) {
                double val1 = memory.pop();
                this.accu = String.valueOf(val1 / val2);
            } else {
                this.accu = "Erreur: Div par 0";
            }
        } else if (memory.size() == 1 && !accu.isEmpty() && !accu.startsWith("Erreur")) {
            double val2 = parseAccu();
            if (val2 != 0.0) {
                double val1 = memory.pop();
                this.accu = String.valueOf(val1 / val2);
            } else {
                this.accu = "Erreur: Div par 0";
            }
        }
    }
}