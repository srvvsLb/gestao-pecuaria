package br.com.gestaopecuaria.service;

import br.com.gestaopecuaria.model.*;
import br.com.gestaopecuaria.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * AnimalService - contém toda a lógica de negócio do sistema
 * Aplica o princípio de separação de responsabilidades (SRP)
 */
@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private MovimentacaoRepository movimentacaoRepository;

    @Autowired
    private VacinaRepository vacinaRepository;

    // ── ANIMAIS ─────────────────────────────────────────────────────────────

    public Animal salvarAnimal(Animal animal) {
        return animalRepository.save(animal);
    }

    public List<Animal> listarAnimais() {
        return animalRepository.findAll();
    }

    public Optional<Animal> buscarAnimalPorId(Long id) {
        return animalRepository.findById(id);
    }

    public void removerAnimal(Long id) {
        animalRepository.deleteById(id);
    }

    public List<Animal> filtrarAnimais(String categoria, String situacao, String nome) {
        return animalRepository.findAll().stream()
            .filter(a -> categoria == null || categoria.isEmpty() || a.getCategoria().equals(categoria))
            .filter(a -> situacao == null || situacao.isEmpty() || a.getSituacao().equals(situacao))
            .filter(a -> nome == null || nome.isEmpty() || a.getNomeOuId().toLowerCase().contains(nome.toLowerCase()))
            .collect(Collectors.toList());
    }

    // ── MOVIMENTAÇÕES ────────────────────────────────────────────────────────

    public Movimentacao registrarMovimentacao(Movimentacao mov) {
        return movimentacaoRepository.save(mov);
    }

    public List<Movimentacao> listarMovimentacoes() {
        return movimentacaoRepository.findAllOrderByDataDesc();
    }

    public void removerMovimentacao(Long id) {
        movimentacaoRepository.deleteById(id);
    }

    /**
     * Calcula o estoque atual por categoria usando POLIMORFISMO:
     * cada tipo de movimentação contribui de forma diferente
     */
    public Map<String, Integer> calcularEstoquePorCategoria() {
        Map<String, Integer> estoque = new LinkedHashMap<>();
        List<String> categorias = Arrays.asList(
            "Boi","Vaca","Bezerro","Bezerra","Novilha","Garrota","Touro","Reprodutor"
        );
        categorias.forEach(c -> estoque.put(c, 0));

        for (Movimentacao m : movimentacaoRepository.findAll()) {
            String cat = m.getCategoria();
            int qtd = m.getQuantidade();
            estoque.putIfAbsent(cat, 0);

            // POLIMORFISMO: getTipo() retorna valor diferente para cada subclasse
            if (m.getTipo().equals("ENTRADA") || m.getTipo().equals("NASCIMENTO")) {
                estoque.merge(cat, qtd, Integer::sum);
            } else {
                estoque.merge(cat, -qtd, Integer::sum);
            }
        }
        return estoque;
    }

    public int calcularTotalRebanho() {
        return calcularEstoquePorCategoria().values().stream()
            .mapToInt(v -> Math.max(0, v)).sum();
    }

    /**
     * Calcula resumo financeiro do mês atual
     */
    public Map<String, Double> calcularResumoFinanceiro() {
        LocalDate inicio = LocalDate.now().withDayOfMonth(1);
        LocalDate fim = LocalDate.now();
        List<Movimentacao> movMes = movimentacaoRepository.findByPeriodo(inicio, fim);

        double receita = movMes.stream()
            .filter(m -> m.getTipo().equals("SAIDA"))
            .mapToDouble(m -> ((Venda) m).getValorTotal() != null ? ((Venda) m).getValorTotal() : 0)
            .sum();

        double gasto = movMes.stream()
            .filter(m -> m.getTipo().equals("ENTRADA"))
            .mapToDouble(m -> ((Compra) m).getValorTotal() != null ? ((Compra) m).getValorTotal() : 0)
            .sum();

        Map<String, Double> resumo = new HashMap<>();
        resumo.put("receita", receita);
        resumo.put("gasto", gasto);
        resumo.put("saldo", receita - gasto);
        return resumo;
    }

    public long contarEntradasMes() {
        LocalDate inicio = LocalDate.now().withDayOfMonth(1);
        return movimentacaoRepository.findByPeriodo(inicio, LocalDate.now())
            .stream().filter(m -> m.getTipo().equals("ENTRADA") || m.getTipo().equals("NASCIMENTO"))
            .mapToLong(m -> m.getQuantidade()).sum();
    }

    public long contarSaidasMes() {
        LocalDate inicio = LocalDate.now().withDayOfMonth(1);
        return movimentacaoRepository.findByPeriodo(inicio, LocalDate.now())
            .stream().filter(m -> m.getTipo().equals("SAIDA") || m.getTipo().equals("MORTE"))
            .mapToLong(m -> m.getQuantidade()).sum();
    }

    public List<String> listarProprietarios() {
        Set<String> props = new LinkedHashSet<>();
        props.addAll(movimentacaoRepository.findAllProprietarios());
        props.addAll(animalRepository.findAllProprietarios());
        return new ArrayList<>(props);
    }

    // ── VACINAS ──────────────────────────────────────────────────────────────

    public Vacina salvarVacina(Vacina vacina) {
        return vacinaRepository.save(vacina);
    }

    public List<Vacina> listarVacinas() {
        return vacinaRepository.findAllByOrderByDataAplicacaoDesc();
    }

    public void removerVacina(Long id) {
        vacinaRepository.deleteById(id);
    }

    public List<Vacina> vacinasProximasDose() {
        return vacinaRepository.findByProximaDoseBefore(LocalDate.now().plusDays(30));
    }

    // ── RELATÓRIO POR PROPRIETÁRIO ───────────────────────────────────────────

    public Map<String, Map<String, Object>> relatorioPorProprietario() {
        Map<String, Map<String, Object>> relatorio = new LinkedHashMap<>();
        for (String prop : listarProprietarios()) {
            List<Movimentacao> movs = movimentacaoRepository.findByProprietario(prop);
            long entradas = movs.stream().filter(m -> m.getTipo().equals("ENTRADA") || m.getTipo().equals("NASCIMENTO")).mapToLong(m -> m.getQuantidade()).sum();
            long saidas = movs.stream().filter(m -> m.getTipo().equals("SAIDA") || m.getTipo().equals("MORTE")).mapToLong(m -> m.getQuantidade()).sum();
            double receita = movs.stream().filter(m -> m.getTipo().equals("SAIDA"))
                .mapToDouble(m -> ((Venda) m).getValorTotal() != null ? ((Venda) m).getValorTotal() : 0).sum();

            Map<String, Object> dados = new HashMap<>();
            dados.put("entradas", entradas);
            dados.put("saidas", saidas);
            dados.put("saldo", entradas - saidas);
            dados.put("receita", receita);
            relatorio.put(prop, dados);
        }
        return relatorio;
    }
}
