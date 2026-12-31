import facade.ReajusteFacade;
import model.Contrato;
import singleton.HistoricoReajustes;
import strategy.ReajusteIgpm;
import strategy.ReajusteIpca;
import strategy.ReajusteValorFixo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        // Dados e percentuais ficticios, apenas para demonstracao.
        LocalDate inicio = LocalDate.of(2025, 1, 10);
        LocalDate dataReajuste = LocalDate.of(2026, 1, 10);

        Contrato ana = new Contrato("Ana", new BigDecimal("1500.00"), inicio);
        Contrato bruno = new Contrato("Bruno", new BigDecimal("2000.00"), inicio);
        Contrato carla = new Contrato("Carla", new BigDecimal("1200.00"), inicio);

        ReajusteFacade facade = new ReajusteFacade();

        // IGP-M negativo: o valor e mantido.
        facade.reajustar(ana, new ReajusteIgpm(new BigDecimal("-1.50")), dataReajuste);

        // IPCA de 8% com teto de 6%: aplica 6%.
        facade.reajustar(bruno,
                new ReajusteIpca(new BigDecimal("8.00"), new BigDecimal("6.00")), dataReajuste);

        // Acrescimo fixo de R$ 100,00.
        facade.reajustar(carla, new ReajusteValorFixo(new BigDecimal("100.00")), dataReajuste);

        // Segundo reajuste antes de 12 meses: deve ser recusado.
        try {
            facade.reajustar(carla,
                    new ReajusteValorFixo(new BigDecimal("50.00")), dataReajuste.plusMonths(3));
        } catch (IllegalStateException e) {
            System.out.println("Reajuste recusado para Carla: " + e.getMessage());
        }

        System.out.println("\nHistorico de reajustes:");
        HistoricoReajustes.getInstancia().listar().forEach(System.out::println);
    }
}
