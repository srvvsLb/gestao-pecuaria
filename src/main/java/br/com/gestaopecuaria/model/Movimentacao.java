package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Movimentacao - superclasse abstrata para Compra, Venda, Nascimento e Morte
 * Aplica HERANÇA e ABSTRAÇÃO: subclasses herdam atributos comuns
 */
@Entity
@Table(name = "movimentacoes")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_movimentacao", discriminatorType = DiscriminatorType.STRING)
public abstract class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private String categoria;

    @Column(nullable = false)
    private String sexo;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private String proprietario;

    private String local;

    @Column(length = 500)
    private String observacoes;

    // Método abstrato - POLIMORFISMO: cada subclasse implementa de forma diferente
    public abstract String getTipo();

    public abstract Double getValorFinanceiro();

    // Construtor padrão
    public Movimentacao() {}

    // Construtor com campos essenciais
    public Movimentacao(LocalDate data, String categoria, String sexo,
                        Integer quantidade, String proprietario) {
        this.data = data;
        this.categoria = categoria;
        this.sexo = sexo;
        this.quantidade = quantidade;
        this.proprietario = proprietario;
    }

    // ── Getters e Setters ───────────────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public String getProprietario() { return proprietario; }
    public void setProprietario(String proprietario) { this.proprietario = proprietario; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
