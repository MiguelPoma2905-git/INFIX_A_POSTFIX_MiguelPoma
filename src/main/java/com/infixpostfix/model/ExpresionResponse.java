package com.infixpostfix.model;

public class ExpresionResponse {
    private String expresionOriginal;
    private String expresionPostfix;

    public ExpresionResponse() {}

    public ExpresionResponse(String expresionOriginal, String expresionPostfix) {
        this.expresionOriginal = expresionOriginal;
        this.expresionPostfix = expresionPostfix;
    }

    public String getExpresionOriginal() {
        return expresionOriginal;
    }

    public void setExpresionOriginal(String expresionOriginal) {
        this.expresionOriginal = expresionOriginal;
    }

    public String getExpresionPostfix() {
        return expresionPostfix;
    }

    public void setExpresionPostfix(String expresionPostfix) {
        this.expresionPostfix = expresionPostfix;
    }
}
