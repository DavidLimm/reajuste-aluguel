# Reajuste de Aluguel com Padrões de Projeto

Projeto em Java puro que simula o reajuste anual de contratos de aluguel. Foi criado para o desafio de Padrões de Projeto da [DIO](https://www.dio.me/), com base no [lab de padrões em Java puro](https://github.com/digitalinnovationone/lab-padroes-projeto-java).

## Padrões aplicados

| Padrão | Classe | Por que foi usado |
|---|---|---|
| Strategy | `ReajusteStrategy` e implementações | Cada contrato usa uma regra de reajuste diferente. Uma regra nova é uma classe nova, sem `if/else` no restante do código. |
| Facade | `ReajusteFacade` | Quem usa chama só `reajustar()`, sem conhecer a validação, o cálculo, a atualização do contrato e o histórico. |
| Singleton | `HistoricoReajustes` | Todos os reajustes ficam registrados em uma única instância, criada de forma *eager* (thread-safe sem `synchronized`). |

## Estrutura

```
src/
├── Main.java                        # demonstração
├── model/Contrato.java              # contrato e regra dos 12 meses
├── facade/ReajusteFacade.java       # Facade
├── singleton/HistoricoReajustes.java# Singleton
└── strategy/
    ├── ReajusteStrategy.java        # interface Strategy
    ├── ReajusteIgpm.java
    ├── ReajusteIpca.java
    └── ReajusteValorFixo.java
```

## Regras

- **IGP-M:** se o índice for negativo, o aluguel é mantido.
- **IPCA:** o percentual é limitado a um teto.
- **Valor fixo:** soma um valor em reais (não aceita valor negativo).
- O reajuste só é permitido após 12 meses do início do contrato ou do último reajuste.
- Valores monetários usam `BigDecimal` com 2 casas decimais, para evitar erros de arredondamento do `double`.

Os dados e percentuais são fictícios, e as regras são simplificadas para fins de estudo.

## Como executar

Requer Java 17 ou superior. Na raiz do projeto:

```bash
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

## Saída esperada

```
Reajuste recusado para Carla: Contrato ainda nao completou 12 meses

Historico de reajustes:
2026-01-10 | Ana | IGP-M | R$ 1500.00 -> R$ 1500.00
2026-01-10 | Bruno | IPCA com teto | R$ 2000.00 -> R$ 2120.00
2026-01-10 | Carla | Valor fixo | R$ 1200.00 -> R$ 1300.00
```

## Como adicionar uma nova regra

Graças ao Strategy, basta criar uma classe que implemente `ReajusteStrategy`. Nada mais no projeto muda:

```java
public class ReajusteIgpmComTeto implements ReajusteStrategy {
    // ...
    public String nome() { return "IGP-M com teto"; }
    public BigDecimal calcular(BigDecimal valorAtual) { /* sua regra */ }
}
```

E usar com a Facade: `facade.reajustar(contrato, new ReajusteIgpmComTeto(...), data);`
