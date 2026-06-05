package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Venda (SAIDA) - herda de Movimentacao
 * POLIMORFISMO: implementa getTipo() retornando "SAIDA"
 */
@Entity
@DiscriminatorValue("SAIDA")
public class Venda extends Movimentacao {

    private String comprador;
    private Double valorTotal;

    public Venda() { super(); }

    public Venda(LocalDate data, String categoria, String sexo,
                 Integer quantidade, String proprietario,
                 String comprador, Double valorTotal) {
        super(data, categoria, sexo, quantidade, proprietario);
        this.comprador = comprador;
        this.valorTotal = valorTotal;
    }

    @Override
    public String getTipo() { return "SAIDA"; }

    @Override
    public Double getValorFinanceiro() {
        return valorTotal != null ? valorTotal : 0.0; // entrada de dinheiro
    }

    public String getComprador() { return comprador; }
    public void setComprador(String comprador) { this.comprador = comprador; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }
}
