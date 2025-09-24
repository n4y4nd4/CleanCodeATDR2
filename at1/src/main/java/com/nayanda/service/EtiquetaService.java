package com.nayanda.service;

import com.nayanda.domain.Entrega;
import com.nayanda.strategies.CalculadoraFrete;

public class EtiquetaService {
    private final CalculadoraFrete calculadora;

    public EtiquetaService(CalculadoraFrete calculadora) {
        this.calculadora = calculadora;
    }

    public String gerarEtiqueta(Entrega entrega) {
        double valorFrete = calculadora.calcular(entrega.getPeso());
        return "Destinatário: " + entrega.getDestinatario() +
               "\nEndereço: " + entrega.getEndereco() +
               "\nValor do Frete: R$" + valorFrete;
    }

    public String gerarResumoPedido(Entrega entrega) {
        double valorFrete = calculadora.calcular(entrega.getPeso());
        return "Pedido para " + entrega.getDestinatario() +
               " com frete tipo " + entrega.getTipoFrete() +
               " no valor de R$" + valorFrete;
    }
}
