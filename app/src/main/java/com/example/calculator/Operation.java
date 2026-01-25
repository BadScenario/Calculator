package com.example.calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Operation implements Calculate {
    public static boolean inputCheck(String input) {
        int first = input.charAt(0);
        int last = input.length() - 1;
        int count = 0;

        if (first == '+' || first == '/' || first == '*') return false;
        if (last == '+' || last == '-' || last == '/' || last == '*') return false;

        for (int i = 0; i < input.length() - 1; i++) {
            int current = input.charAt(i);
            if (current == '+' || current == '/' || current == '-' || current == '*')
                return true;
        }
        return false;
    }

    public static String getCalculate(String input) {

        char[] symbols = input.replaceAll("\\d", "").toCharArray();
        String[] valuesArray = input.split("[+-/*]");
        List<Integer> operands = new ArrayList<>();

        for (String e : valuesArray) {
            if (!Objects.equals(e, "")) {
                operands.add(Integer.parseInt(e));
            }
        }

        char symbol = ' ';

        int firstOperand = operands.get(0);
        int secondOperand = operands.get(operands.size() - 1);

        if (symbols.length == 1) {
            symbol = symbols[0];
        }

        if (symbols.length == 2 && symbols[1] == '-' && symbols[0] == '-') {
            symbol = '+';
            firstOperand = -firstOperand;
            secondOperand = -secondOperand;
        }

        if (symbols.length == 2 && symbols[1] == '-' && symbols[0] != '-') {
            symbol = symbols[0];
            secondOperand = -secondOperand;
        }

        if (symbols.length == 2 && symbols[0] == '-' && symbols[1] != '-') {
            symbol = symbols[1];
            firstOperand = -firstOperand;
        }

        if (symbols.length == 3 && symbols[0] == '-' && symbols[symbols.length - 1] == '-') {
            firstOperand = -firstOperand;
            secondOperand = -secondOperand;
            symbol = symbols[1];
        }
        if (symbol == '+') {
            Calculate sum = (a, b) -> a + b;
            return String.valueOf(sum.calculate(firstOperand, secondOperand));
        }

        if (symbol == '-') {
            Calculate minus = (a, b) -> a - b;
            return String.valueOf(minus.calculate(firstOperand, secondOperand));
        }

        if (symbol == '*') {
            Calculate mult = (a, b) -> a * b;
            return String.valueOf(mult.calculate(firstOperand, secondOperand));
        }

        if (symbol == '/') {
            Calculate divide = (a, b) -> (double) a / b;
            return String.valueOf(divide.calculate(firstOperand, secondOperand));
        }
        return "0";
    }

    @Override
    public double calculate(int firstOperand, int secondOperand) {
        return 0;
    }
}
