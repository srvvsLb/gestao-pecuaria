package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Nascimento - herda de Movimentacao
 */
@Entity
@DiscriminatorValue("NASCIMENTO")
public class Nascimento extends Movimentacao {

    private String mae;

    public Nascimento() { super(); }

    public Nascimento(LocalDate data, String categoria, String sexo,
                      Integer quantidade, String proprietario, String mae) {
        super(data, categoria, sexo, quantidade, proprietario);
        this.mae = mae;
    }

    @Override
    public String getTipo() { return "NASCIMENTO"; }

    @Override
    public Double getValorFinanceiro() { return 0.0; }

    public String getMae() { return mae; }
    public void setMae(String mae) { this.mae = mae; }
}
