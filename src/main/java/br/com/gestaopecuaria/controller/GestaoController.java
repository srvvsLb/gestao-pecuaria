package br.com.gestaopecuaria.controller;

import br.com.gestaopecuaria.model.*;
import br.com.gestaopecuaria.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class GestaoController {

    @Autowired
    private AnimalService animalService;

    // ── PAINEL ───────────────────────────────────────────────────────────────

    @GetMapping("/")
    public String painel(Model model) {
        Map<String, Integer> estoque = animalService.calcularEstoquePorCategoria();
        Map<String, Double> financeiro = animalService.calcularResumoFinanceiro();
        List<Movimentacao> ultimasMovs = animalService.listarMovimentacoes();

        model.addAttribute("estoque", estoque);
        model.addAttribute("totalRebanho", animalService.calcularTotalRebanho());
        model.addAttribute("entradasMes", animalService.contarEntradasMes());
        model.addAttribute("saidasMes", animalService.contarSaidasMes());
        model.addAttribute("financeiro", financeiro);
        model.addAttribute("ultimasMovs", ultimasMovs.stream().limit(5).toList());
        model.addAttribute("vacinasAlerta", animalService.vacinasProximasDose());
        model.addAttribute("paginaAtiva", "painel");
        return "painel";
    }

    // ── REBANHO ──────────────────────────────────────────────────────────────

    @GetMapping("/rebanho")
    public String rebanho(@RequestParam(required = false) String categoria,
                          @RequestParam(required = false) String situacao,
                          @RequestParam(required = false) String nome,
                          Model model) {
        model.addAttribute("animais", animalService.filtrarAnimais(categoria, situacao, nome));
        model.addAttribute("novoAnimal", new Animal());
        model.addAttribute("filtroCategoria", categoria);
        model.addAttribute("filtroSituacao", situacao);
        model.addAttribute("filtroNome", nome);
        model.addAttribute("paginaAtiva", "rebanho");
        return "rebanho";
    }

    @PostMapping("/rebanho/salvar")
    public String salvarAnimal(@ModelAttribute Animal animal, RedirectAttributes ra) {
        animalService.salvarAnimal(animal);
        ra.addFlashAttribute("sucesso", "Animal cadastrado com sucesso!");
        return "redirect:/rebanho";
    }

    @PostMapping("/rebanho/editar/{id}")
    public String editarAnimal(@PathVariable Long id, @ModelAttribute Animal animal, RedirectAttributes ra) {
        animal.setId(id);
        animalService.salvarAnimal(animal);
        ra.addFlashAttribute("sucesso", "Animal atualizado com sucesso!");
        return "redirect:/rebanho";
    }

    @PostMapping("/rebanho/remover/{id}")
    public String removerAnimal(@PathVariable Long id, RedirectAttributes ra) {
        animalService.removerAnimal(id);
        ra.addFlashAttribute("sucesso", "Animal removido.");
        return "redirect:/rebanho";
    }

    // ── MOVIMENTAÇÕES ────────────────────────────────────────────────────────

    @GetMapping("/movimentacoes")
    public String movimentacoes(Model model) {
        model.addAttribute("movimentacoes", animalService.listarMovimentacoes());
        model.addAttribute("proprietarios", animalService.listarProprietarios());
        model.addAttribute("paginaAtiva", "movimentacoes");
        return "movimentacoes";
    }

    @PostMapping("/movimentacoes/registrar")
    public String registrarMovimentacao(
            @RequestParam String tipo,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
            @RequestParam String categoria,
            @RequestParam String sexo,
            @RequestParam Integer quantidade,
            @RequestParam String proprietario,
            @RequestParam(required = false) String vendedor,
            @RequestParam(required = false) String comprador,
            @RequestParam(required = false) Double valorTotal,
            @RequestParam(required = false) String mae,
            @RequestParam(required = false) String causa,
            @RequestParam(required = false) String observacoes,
            RedirectAttributes ra) {

        Movimentacao mov;
        switch (tipo) {
            case "ENTRADA" -> {
                Compra c = new Compra(data, categoria, sexo, quantidade, proprietario, vendedor, valorTotal);
                c.setObservacoes(observacoes);
                mov = c;
            }
            case "SAIDA" -> {
                Venda v = new Venda(data, categoria, sexo, quantidade, proprietario, comprador, valorTotal);
                v.setObservacoes(observacoes);
                mov = v;
            }
            case "NASCIMENTO" -> {
                Nascimento n = new Nascimento(data, categoria, sexo, quantidade, proprietario, mae);
                n.setObservacoes(observacoes);
                mov = n;
            }
            default -> {
                Morte m = new Morte(data, categoria, sexo, quantidade, proprietario, causa);
                m.setObservacoes(observacoes);
                mov = m;
            }
        }
        animalService.registrarMovimentacao(mov);
        ra.addFlashAttribute("sucesso", "Movimentação registrada!");
        return "redirect:/movimentacoes";
    }

    @PostMapping("/movimentacoes/remover/{id}")
    public String removerMovimentacao(@PathVariable Long id, RedirectAttributes ra) {
        animalService.removerMovimentacao(id);
        ra.addFlashAttribute("sucesso", "Movimentação removida.");
        return "redirect:/movimentacoes";
    }

    // ── VACINAS ──────────────────────────────────────────────────────────────

    @GetMapping("/vacinas")
    public String vacinas(Model model) {
        model.addAttribute("vacinas", animalService.listarVacinas());
        model.addAttribute("novaVacina", new Vacina());
        model.addAttribute("proprietarios", animalService.listarProprietarios());
        model.addAttribute("paginaAtiva", "vacinas");
        return "vacinas";
    }

    @PostMapping("/vacinas/salvar")
    public String salvarVacina(@ModelAttribute Vacina vacina, RedirectAttributes ra) {
        animalService.salvarVacina(vacina);
        ra.addFlashAttribute("sucesso", "Vacina registrada!");
        return "redirect:/vacinas";
    }

    @PostMapping("/vacinas/remover/{id}")
    public String removerVacina(@PathVariable Long id, RedirectAttributes ra) {
        animalService.removerVacina(id);
        ra.addFlashAttribute("sucesso", "Registro de vacina removido.");
        return "redirect:/vacinas";
    }

    // ── RELATÓRIO ────────────────────────────────────────────────────────────

    @GetMapping("/relatorio")
    public String relatorio(Model model) {
        model.addAttribute("movimentacoes", animalService.listarMovimentacoes());
        model.addAttribute("relatorioProp", animalService.relatorioPorProprietario());
        model.addAttribute("estoque", animalService.calcularEstoquePorCategoria());
        model.addAttribute("totalRebanho", animalService.calcularTotalRebanho());
        model.addAttribute("financeiro", animalService.calcularResumoFinanceiro());
        model.addAttribute("paginaAtiva", "relatorio");
        return "relatorio";
    }
}
