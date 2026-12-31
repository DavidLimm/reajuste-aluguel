package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Contrato {

    private final String inquilino;
    private BigDecimal valorAluguel;
    private LocalDate ultimoReajuste;

    public Contrato(String inquilino, BigDecimal valorAluguel, LocalDate dataInicio) {
        Objects.requireNonNull(inquilino, "inquilino");
        Objects.requireNonNull(valorAluguel, "valorAluguel");
        Objects.requireNonNull(dataInicio, "dataInicio");
        if (inquilino.isBlank()) {
            throw new IllegalArgumentException("O nome do inquilino e obrigatorio");
        }
        if (valorAluguel.signum() <= 0) {
            throw new IllegalArgumentException("O valor do aluguel deve ser maior que zero");
        }
        this.inquilino = inquilino;
        this.valorAluguel = valorAluguel;
        this.ultimoReajuste = dataInicio;
    }

    /** O reajuste so e permitido apos 12 meses do inicio ou do ultimo reajuste. */
    public boolean podeReajustar(LocalDate data) {
        Objects.requireNonNull(data, "data");
        return !data.isBefore(ultimoReajuste.plusMonths(12));
    }

    public void aplicarReajuste(BigDecimal novoValor, LocalDate data) {
        Objects.requireNonNull(novoValor, "novoValor");
        if (!podeReajustar(data)) {
            throw new IllegalStateException("Contrato ainda nao completou 12 meses");
        }
        if (novoValor.signum() <= 0) {
            throw new IllegalArgumentException("O novo valor do aluguel deve ser maior que zero");
        }
        this.valorAluguel = novoValor;
        this.ultimoReajuste = data;
    }

    public String getInquilino() {
        return inquilino;
    }

    public BigDecimal getValorAluguel() {
        return valorAluguel;
    }

    public LocalDate getUltimoReajuste() {
        return ultimoReajuste;
    }
}
