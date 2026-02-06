package com.example.android_assignment1;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private List<String> elements;
    private List<String> history;
    private boolean advanceMode;

    public Calculator() {
        elements = new ArrayList<>();
        history = new ArrayList<>();
        advanceMode = false;
    }

    public void push(String value) {
        elements.add(value);
    }

    public int calculate() {
        if (elements.isEmpty()) {
            return 0;
        }

        try {
            int result = Integer.parseInt(elements.get(0));

            for (int i = 1; i < elements.size(); i += 2) {
                if (i + 1 >= elements.size()) {
                    break;
                }

                String operator = elements.get(i);
                int operand = Integer.parseInt(elements.get(i + 1));

                switch (operator) {
                    case "+":
                        result = result + operand;
                        break;
                    case "-":
                        result = result - operand;
                        break;
                    case "*":
                        result = result * operand;
                        break;
                    case "/":
                        if (operand != 0) {
                            result = result / operand;
                        }
                        break;
                }
            }

            return result;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void clear() {
        elements.clear();
    }

    public String getExpression() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.size(); i++) {
            sb.append(elements.get(i));
            if (i < elements.size() - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    public String getHistory() {
        StringBuilder sb = new StringBuilder();
        for (String entry : history) {
            sb.append(entry).append("\n");
        }
        return sb.toString();
    }

    public void addToHistory(String expression, int result) {
        history.add(expression + " = " + result);
    }

    public void clearHistory() {
        history.clear();
    }

    public boolean isAdvanceMode() {
        return advanceMode;
    }

    public void setAdvanceMode(boolean advanceMode) {
        this.advanceMode = advanceMode;
    }

    public boolean hasElements() {
        return !elements.isEmpty();
    }
}
