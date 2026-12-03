package br.edu.ifrs.petbemestar.web;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifrs.petbemestar.dominio.Atendimento;
import br.edu.ifrs.petbemestar.dominio.Bicho;
import br.edu.ifrs.petbemestar.dominio.SituacaoAtendimentoEnum;
import br.edu.ifrs.petbemestar.dominio.TipoServicoEnum;
import br.edu.ifrs.petbemestar.servico.AtendimentoService;
import br.edu.ifrs.petbemestar.servico.BichoService;
import br.edu.ifrs.petbemestar.servico.RegraDeNegocioException;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/paginas/atendimentos")
public class AtendimentoPaginaController {

    private final AtendimentoService atendimentoService;
    private final BichoService bichoService;

    public AtendimentoPaginaController(AtendimentoService atendimentoService, BichoService bichoService) {
        this.atendimentoService = atendimentoService;
        this.bichoService = bichoService;
    }

    private void adicionarListasNoModel(Model model) {
        model.addAttribute("bichos", bichoService.listarTodos());
        model.addAttribute("tiposServico", TipoServicoEnum.values());
        model.addAttribute("situacoes", SituacaoAtendimentoEnum.values());
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("atendimentos", atendimentoService.listarTodos());
        return "atendimentos/lista";
    }

    @GetMapping("/novo")
    public String formulario(Model model) {
        model.addAttribute("atendimento", new Atendimento());
        adicionarListasNoModel(model);
        return "atendimentos/formulario";
    }

    @PostMapping("/novo")
    public String cadastrar(@Valid @ModelAttribute("atendimento") Atendimento atendimento, 
                            BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            adicionarListasNoModel(model);
            return "atendimentos/formulario";
        }
        try {
            atendimentoService.salvar(atendimento);
            return "redirect:/paginas/atendimentos";
        } catch (RegraDeNegocioException e) {
            model.addAttribute("erro", e.getMessage());
            adicionarListasNoModel(model);
            return "atendimentos/formulario";
        }
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        Atendimento atendimento = atendimentoService.buscarPorId(id);
        if (atendimento == null) {
            return "redirect:/paginas/atendimentos";
        }
        model.addAttribute("atendimento", atendimento);
        adicionarListasNoModel(model);
        return "atendimentos/formulario"; // Reutiliza o mesmo formulário
    }

    @PostMapping("/{id}/editar")
    public String atualizar(@PathVariable Long id, @Valid @ModelAttribute("atendimento") Atendimento atendimento, 
                            BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            adicionarListasNoModel(model);
            return "atendimentos/formulario";
        }
        try {
            atendimento.setId(id); 
            atendimentoService.salvar(atendimento);
            return "redirect:/paginas/atendimentos";
        } catch (RegraDeNegocioException e) {
            model.addAttribute("erro", e.getMessage());
            adicionarListasNoModel(model);
            return "atendimentos/formulario";
        }
    }

    @PostMapping("/{id}/remover")
    public String remover(@PathVariable Long id, RedirectAttributes atributos) {
        try {
            atendimentoService.remover(id);
            atributos.addFlashAttribute("mensagem", "Atendimento removido com sucesso.");
        } catch (Exception e) {
            atributos.addFlashAttribute("erro", "Erro ao remover o atendimento.");
        }
        return "redirect:/paginas/atendimentos";
    }
    
    
    @GetMapping("/historico/{idBicho}")
    public String historico(@PathVariable Long idBicho, Model model) {
        Bicho bicho = bichoService.buscarPorId(idBicho);
        
        if (bicho == null) {
            return "redirect:/paginas/bichos";
        }
        
        model.addAttribute("bicho", bicho);
        model.addAttribute("atendimentos", atendimentoService.buscarPorBicho(idBicho));
        
        return "atendimentos/historico"; 
    }
}