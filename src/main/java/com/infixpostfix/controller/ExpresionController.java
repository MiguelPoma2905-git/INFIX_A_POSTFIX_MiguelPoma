package com.infixpostfix.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infixpostfix.model.ExpresionRequest;
import com.infixpostfix.model.ExpresionResponse;
import com.infixpostfix.model.ResolverRequest;
import com.infixpostfix.model.ResolverResponse;
import com.infixpostfix.service.InfixPostfixService;

@RestController
@RequestMapping("/expresion")
public class ExpresionController {

    private final InfixPostfixService service;

    public ExpresionController(InfixPostfixService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ExpresionResponse> convertir(@RequestBody ExpresionRequest request) {
        String original = request.getExpresion();
        String postfix = service.convertir(original);
        return ResponseEntity.ok(new ExpresionResponse(original, postfix));
    }

    @PostMapping("/resolver")
    public ResponseEntity<ResolverResponse> resolver(@RequestBody ResolverRequest request) {
        String postfix = request.getExpresion();
        double resultado = service.resolver(postfix);
        return ResponseEntity.ok(new ResolverResponse(postfix, resultado));
    }
}
