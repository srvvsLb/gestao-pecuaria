package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Compra (ENTRADA) - herda de Movimentacao
 * HERANÇA: reutiliza todos os campos de Movimentacao
 * POLIMORFISMO: implementa getTipo() e getValorFinanceiro() de forma específica
 */
@Entity
@DiscriminatorValue("ENTRADA")
public class Compra extends Movimentacao {

    private String vendedor;
    private Double valorTotal;

    public Compra() { super(); }

    public Compra(LocalDate data, String categoria, String sexo,
                  Integer quantidade, String proprietario,
                  String vendedor, Double valorTotal) {
        super(data, categoria, sexo, quantidade, proprietario);
        this.vendedor = vendedor;
        this.valorTotal = valorTotal;
    }

    @Override
    public String getTipo() { return "ENTRADA"; }

    @Override
    public Double getValorFinanceiro() {
        return valorTotal != null ? -valorTotal : 0.0; // saída de dinheiro
    }

    public String getVendedor() { return vendedor; }
    public void setVendedor(String vendedor) { this.vendedor = vendedor; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }
}
