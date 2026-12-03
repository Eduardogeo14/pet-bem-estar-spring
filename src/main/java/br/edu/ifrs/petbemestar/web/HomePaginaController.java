package br.edu.ifrs.petbemestar.web;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import br.edu.ifrs.petbemestar.dominio.Atendimento;
import br.edu.ifrs.petbemestar.dominio.SituacaoAtendimentoEnum;
import br.edu.ifrs.petbemestar.servico.AtendimentoService;

@Controller
public class HomePaginaController {

    private final AtendimentoService atendimentoService;

    public HomePaginaController(AtendimentoService atendimentoService) {
        this.atendimentoService = atendimentoService;
    }

    @GetMapping("/")
    public String home(Model model) {
        LocalDate hoje = LocalDate.now();
        List<Atendimento> atendimentosHoje = atendimentoService.listarPorData(hoje);
        
        Double faturamentoDia = atendimentoService.getFaturamentoDia(hoje);

      
        long totalAgendados = atendimentosHoje.size(); 
        long totalRealizados = atendimentosHoje.stream()
                .filter(a -> a.getSituacao() == SituacaoAtendimentoEnum.REALIZADO).count();
        long totalFaltou = atendimentosHoje.stream()
                .filter(a -> a.getSituacao() == SituacaoAtendimentoEnum.FALTOU).count();
        long totalDesmarcados = atendimentosHoje.stream()
                .filter(a -> a.getSituacao() == SituacaoAtendimentoEnum.DESMARCADO).count();

        model.addAttribute("atendimentosHoje", atendimentosHoje);
        model.addAttribute("faturamentoDia", faturamentoDia);
        model.addAttribute("totalAgendados", totalAgendados);
        model.addAttribute("totalRealizados", totalRealizados);
        model.addAttribute("totalFaltou", totalFaltou);
        model.addAttribute("totalDesmarcados", totalDesmarcados);
        model.addAttribute("hoje", hoje);
        
        return "home"; 
    }
    @PostMapping("/atendimentos/{id}/mudar-situacao")
    public String mudarSituacao(@PathVariable Long id, @RequestParam("situacao") SituacaoAtendimentoEnum novaSituacao) {
        Atendimento atendimento = atendimentoService.buscarPorId(id);
        if (atendimento != null) {
            atendimento.setSituacao(novaSituacao);
            atendimentoService.salvar(atendimento); 
        }
        return "redirect:/";
    }
}