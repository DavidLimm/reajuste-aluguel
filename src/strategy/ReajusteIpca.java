package strategy;

import java.math.BigDecimal;
import java.util.Objects;

/** Regra: o percentual aplicado e limitado ao teto combinado em contrato. */
public class ReajusteIpca implements ReajusteStrategy {

    private final BigDecimal acumulado;
    private final BigDecimal teto;

    public ReajusteIpca(BigDecimal acumulado, BigDecimal teto) {
        this.acumulado = Objects.requireNonNull(acumulado, "acumulado");
        this.teto = Objects.requireNonNull(teto, "teto");
        if (teto.signum() < 0) {
            throw new IllegalArgumentException("O teto nao pode ser negativo");
        }
    }

    @Override
    public String nome() {
        return "IPCA com teto";
    }

    @Override
    public BigDecimal calcular(BigDecimal valorAtual) {
        return ReajusteStrategy.aplicarPercentual(valorAtual, acumulado.min(teto));
    }
}
