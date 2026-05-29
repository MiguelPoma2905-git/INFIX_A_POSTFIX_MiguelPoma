package com.infixpostfix.service;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import org.springframework.stereotype.Service;

@Service
public class InfixPostfixService {

    public String convertir(String expresion) {
        Queue<Character> salida = new LinkedList<>();
        Stack<Character> operadores = new Stack<>();

        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                salida.add(c);
            } else if (c == '(') {
                operadores.push(c);
            } else if (c == ')') {
                while (!operadores.isEmpty() && operadores.peek() != '(') {
                    salida.add(operadores.pop());
                }
                if (!operadores.isEmpty() && operadores.peek() == '(') {
                    operadores.pop();
                }
            } else if (esOperador(c)) {
                while (!operadores.isEmpty() && precedencia(c) <= precedencia(operadores.peek())) {
                    salida.add(operadores.pop());
                }
                operadores.push(c);
            }
        }

        while (!operadores.isEmpty()) {
            salida.add(operadores.pop());
        }

        StringBuilder resultado = new StringBuilder();
        while (!salida.isEmpty()) {
            resultado.append(salida.poll());
        }
        return resultado.toString();
    }

    public double resolver(String postfix) {
        Stack<Double> pila = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (Character.isDigit(c)) {
                pila.push((double) (c - '0'));
            } else if (esOperador(c)) {
                double b = pila.pop();
                double a = pila.pop();
                pila.push(aplicar(a, b, c));
            }
        }

        return pila.pop();
    }

    private double aplicar(double a, double b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            case '^' -> Math.pow(a, b);
            default -> 0;
        };
    }

    private boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private int precedencia(char c) {
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }
}
