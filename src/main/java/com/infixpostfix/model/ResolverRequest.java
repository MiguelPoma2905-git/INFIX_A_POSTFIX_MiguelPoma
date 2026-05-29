package com.infixpostfix.model;

public class ResolverRequest {
    private String expresion;

    public ResolverRequest() {}

    public ResolverRequest(String expresion) {
        this.expresion = expresion;
    }

    public String getExpresion() {
        return expresion;
    }

    public void setExpresion(String expresion) {
        this.expresion = expresion;
    }
}
