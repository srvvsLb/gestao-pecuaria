package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Morte - herda de Movimentacao
 */
@Entity
@DiscriminatorValue("MORTE")
public class Morte extends Movimentacao {

    private String causa;

    public Morte() { super(); }

    public Morte(LocalDate data, String categoria, String sexo,
                 Integer quantidade, String proprietario, String causa) {
        super(data, categoria, sexo, quantidade, proprietario);
        this.causa = causa;
    }

    @Override
    public String getTipo() { return "MORTE"; }

    @Override
    public Double getValorFinanceiro() { return 0.0; }

    public String getCausa() { return causa; }
    public void setCausa(String causa) { this.causa = causa; }
}
