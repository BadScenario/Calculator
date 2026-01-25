package com.example.calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Stack;

public class Operation {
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

          List<String> list = new ArrayList<>();

        String inter = "";

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);
            if (Character.isDigit(symbol)) {
                inter += symbol;
            }

            if (!Character.isDigit(symbol) && !inter.isEmpty()) {
                list.add(inter);
                inter = "";
            }

            if (symbol == ')') {
                if (stack.peek() != '(') {
                    list.add(String.valueOf(stack.pop()));
                    if (stack.peek() == '(') {
                        stack.pop();
                    }
                }
            }
            if (!stack.isEmpty()) {
                if ((symbol == '+' || symbol == '-') && (stack.peek() == '*' || stack.peek() == '/')) {
                    list.add(String.valueOf(stack.pop()));
                }
            }
            if (!stack.isEmpty()) {
                if ((symbol == '*' || symbol == '/') && (stack.peek() == '*' || stack.peek() == '/')) {
                    list.add(String.valueOf(stack.pop()));
                }
            }
            if (symbol == '(' || symbol == '+' || symbol == '-' || symbol == '*' || symbol == '/') {
                stack.push(symbol);
            }
            if (i == input.length() - 1 && !inter.isEmpty()) {
                list.add(inter);
                inter = "";
            }
        }

        while (!stack.isEmpty()) {
            list.add(String.valueOf(stack.pop()));
        }

        System.out.println(list);

        Stack<Double> operands = new Stack<>();

        for (int i = 0; i < list.size(); i++) {

            if (isNumber(list.get(i))) {
                operands.push(Double.parseDouble(list.get(i)));
            }
            double firstOperand = 0;
            double secondOperand = 0;
            double value = 0;

            if (!operands.isEmpty()) {
                if (list.get(i).equals("*")) {
                    secondOperand = operands.pop();
                    firstOperand = operands.pop();
                    value = firstOperand * secondOperand;
                    operands.push(value);
                }
                if (list.get(i).equals("/")) {
                    secondOperand = operands.pop();
                    firstOperand = operands.pop();
                    value = firstOperand / secondOperand;
                    operands.push(value);
                }
                if (list.get(i).equals("+")) {
                    secondOperand = operands.pop();
                    firstOperand = operands.pop();
                    value = firstOperand + secondOperand;
                    operands.push(value);
                }
                if (list.get(i).equals("-")) {
                    secondOperand = operands.pop();
                    firstOperand = operands.pop();
                    value = firstOperand - secondOperand;
                    operands.push(value);
                }
            }
        }
        double result = operands.pop();
        return String.valueOf(result);
    }

    private static boolean isNumber(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
