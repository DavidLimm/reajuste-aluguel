package strategy;

import java.math.BigDecimal;
import java.util.Objects;

/** Regra: se o IGP-M acumulado for negativo, o aluguel e mantido. */
public class ReajusteIgpm implements ReajusteStrategy {

    private final BigDecimal acumulado;

    public ReajusteIgpm(BigDecimal acumulado) {
        this.acumulado = Objects.requireNonNull(acumulado, "acumulado");
    }

    @Override
    public String nome() {
        return "IGP-M";
    }

    @Override
    public BigDecimal calcular(BigDecimal valorAtual) {
        BigDecimal percentual = acumulado.max(BigDecimal.ZERO);
        return ReajusteStrategy.aplicarPercentual(valorAtual, percentual);
    }
}
