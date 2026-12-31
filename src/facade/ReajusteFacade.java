package facade;

import model.Contrato;
import singleton.HistoricoReajustes;
import strategy.ReajusteStrategy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/** Facade: esconde validacao, calculo, atualizacao do contrato e historico em um unico metodo. */
public class ReajusteFacade {

    private final HistoricoReajustes historico = HistoricoReajustes.getInstancia();

    public BigDecimal reajustar(Contrato contrato, ReajusteStrategy strategy, LocalDate data) {
        Objects.requireNonNull(contrato, "contrato");
        Objects.requireNonNull(strategy, "strategy");
        if (!contrato.podeReajustar(data)) {
            throw new IllegalStateException("Contrato ainda nao completou 12 meses");
        }

        BigDecimal valorAnterior = contrato.getValorAluguel();
        BigDecimal novoValor = strategy.calcular(valorAnterior);

        contrato.aplicarReajuste(novoValor, data);

        historico.registrar("%s | %s | %s | R$ %s -> R$ %s".formatted(
                data, contrato.getInquilino(), strategy.nome(), valorAnterior, novoValor));
        return novoValor;
    }
}
