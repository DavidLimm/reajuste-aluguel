package strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Regra: soma um valor em reais, sem depender de indice. */
public class ReajusteValorFixo implements ReajusteStrategy {

    private final BigDecimal acrescimo;

    public ReajusteValorFixo(BigDecimal acrescimo) {
        this.acrescimo = Objects.requireNonNull(acrescimo, "acrescimo");
        if (acrescimo.signum() < 0) {
            throw new IllegalArgumentException("O acrescimo nao pode ser negativo");
        }
    }

    @Override
    public String nome() {
        return "Valor fixo";
    }

    @Override
    public BigDecimal calcular(BigDecimal valorAtual) {
        return valorAtual.add(acrescimo).setScale(2, RoundingMode.HALF_EVEN);
    }
}
