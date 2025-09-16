package lucas.heck.springboot3app2025.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lucas.heck.springboot3app2025.entity.Trabalho;
import lucas.heck.springboot3app2025.service.ITrabalhoService;

@RestController
@CrossOrigin
@RequestMapping("/trabalho")
public class TrabalhoController {
    private ITrabalhoService trabalhoService;

    public TrabalhoController(ITrabalhoService trabalhoService) {
        this.trabalhoService = trabalhoService;
    }

    @GetMapping
    public List<Trabalho> buscarTodos() {
        return trabalhoService.buscarTodos();
    }
    
    @GetMapping("/buscar")
    public List<Trabalho> buscarPorUsuarioeETitulo(@RequestParam String nomeUsuario, @RequestParam String titulo) {
        return trabalhoService.buscarPorUsuarioeETitulo(nomeUsuario, titulo);
    }

    @PostMapping
    public Trabalho novoTrabalho(@RequestBody Trabalho trabalho) {
        return trabalhoService.novoTrabalho(trabalho);
    }
    
}
