package com.nayanda.factory;

import com.nayanda.strategies.CalculadoraFrete;
import com.nayanda.strategies.FreteEconomico;
import com.nayanda.strategies.FreteExpresso;
import com.nayanda.strategies.FretePadrao;

public class FabricaFrete {
    public static CalculadoraFrete getFrete(String tipoFrete) {
 
        switch (tipoFrete.toUpperCase()) {
            case "EXP":
                return new FreteExpresso();
            case "PAD":
                return new FretePadrao();
            case "ECO":
                return new FreteEconomico();
            default:
            
                throw new IllegalArgumentException("Tipo de frete desconhecido: " + tipoFrete);
        }
    }
}
