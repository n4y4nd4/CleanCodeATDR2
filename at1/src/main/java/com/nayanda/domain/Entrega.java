package com.nayanda.domain;

import java.util.Objects;

public final class Entrega {
    private final String endereco;
    private final double peso;
    private final String tipoFrete;
    private final String destinatario;

    public Entrega(String endereco, double peso, String tipoFrete, String destinatario) {
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso da entrega deve ser um valor positivo.");
        }
        if (Objects.isNull(tipoFrete) || tipoFrete.isBlank()) {
            throw new IllegalArgumentException("O tipo de frete não pode ser nulo ou vazio.");
        }
        
        this.endereco = endereco;
        this.peso = peso;
        this.tipoFrete = tipoFrete;
        this.destinatario = destinatario;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getPeso() {
        return peso;
    }

    public String getTipoFrete() {
        return tipoFrete;
    }

    public String getDestinatario() {
        return destinatario;
    }
}