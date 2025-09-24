package com.nayanda;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.nayanda.domain.Entrega;
import com.nayanda.service.EtiquetaService;
import com.nayanda.factory.FabricaFrete;
import com.nayanda.strategies.CalculadoraFrete;
import com.nayanda.strategies.FreteEconomico;
import com.nayanda.strategies.FreteExpresso;
import com.nayanda.strategies.FretePadrao;

public class FreteServiceTest {

    @Test
    void deveCalcularFreteExpressoCorretamente() {
        double peso = 10.0;
        CalculadoraFrete calculadora = new FreteExpresso();
        double valorCalculado = calculadora.calcular(peso);
        assertEquals(25.0, valorCalculado);
    }

    @Test
    void deveCalcularFretePadraoCorretamente() {
        double peso = 10.0;
        CalculadoraFrete calculadora = new FretePadrao();
        double valorCalculado = calculadora.calcular(peso);
        assertEquals(12.0, valorCalculado);
    }

    @Test
    void deveCalcularFreteEconomicoCorretamente() {
        double peso = 10.0;
        CalculadoraFrete calculadora = new FreteEconomico();
        double valorCalculado = calculadora.calcular(peso);
        assertEquals(6.0, valorCalculado);
    }

    @Test
    void deveGerarEtiquetaComFreteExpresso() {
        Entrega entrega = new Entrega("Rua A, 123", 5.0, "EXP", "João");
        CalculadoraFrete calculadora = FabricaFrete.getFrete(entrega.getTipoFrete());
        EtiquetaService service = new EtiquetaService(calculadora);

        String etiqueta = service.gerarEtiqueta(entrega);
        assertTrue(etiqueta.contains("Valor do Frete: R$17.5"));
    }

    @Test
    void deveLancarExcecaoComPesoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Entrega("Rua A, 123", 0, "PAD", "João");
        });
    }

    @Test
    void deveLancarExcecaoComTipoDeFreteInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            FabricaFrete.getFrete("INVALIDO");
        });
    }
}