package br.edu.ifrs.petbemestar.web;

import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import br.edu.ifrs.petbemestar.servico.AtendimentoService;

@Controller
public class FaturamentoPaginaController {

    private final AtendimentoService atendimentoService;

    public FaturamentoPaginaController(AtendimentoService atendimentoService) {
        this.atendimentoService = atendimentoService;
    }

    @GetMapping("/faturamento")
    public String faturamento(
            @RequestParam(required = false) Integer mes,
            @RequestParam(required = false) Integer ano,
            Model model) {
        
        LocalDate hoje = LocalDate.now();
        
        
        if (mes == null) mes = hoje.getMonthValue();
        if (ano == null) ano = hoje.getYear();

        Double total = atendimentoService.getFaturamentoMes(mes, ano);

        model.addAttribute("totalFaturamento", total);
        model.addAttribute("mes", mes);
        model.addAttribute("ano", ano);
        
        return "faturamento"; 
    }
}