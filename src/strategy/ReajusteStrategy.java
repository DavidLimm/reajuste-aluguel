package strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Strategy: cada implementacao define a sua propria regra de reajuste. */
public interface ReajusteStrategy {

    String nome();

    BigDecimal calcular(BigDecimal valorAtual);

    static BigDecimal aplicarPercentual(BigDecimal valor, BigDecimal percentual) {
        BigDecimal aumento = valor.multiply(percentual).movePointLeft(2);
        return valor.add(aumento).setScale(2, RoundingMode.HALF_EVEN);
    }
}
