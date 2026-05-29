package com.infixpostfix.model;

public class ResolverResponse {
    private String expresionPostfix;
    private double resultado;

    public ResolverResponse() {}

    public ResolverResponse(String expresionPostfix, double resultado) {
        this.expresionPostfix = expresionPostfix;
        this.resultado = resultado;
    }

    public String getExpresionPostfix() {
        return expresionPostfix;
    }

    public void setExpresionPostfix(String expresionPostfix) {
        this.expresionPostfix = expresionPostfix;
    }

    public double getResultado() {
        return resultado;
    }

    public void setResultado(double resultado) {
        this.resultado = resultado;
    }
}
