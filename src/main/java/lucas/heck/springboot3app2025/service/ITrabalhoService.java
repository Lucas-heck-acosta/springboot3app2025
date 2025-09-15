package lucas.heck.springboot3app2025.service;

import java.util.List;

import lucas.heck.springboot3app2025.entity.Trabalho;

public interface ITrabalhoService {
    Trabalho novoTrabalho(Trabalho trabalho);
    List<Trabalho> buscarTodos();
    List<Trabalho> buscarPorUsuarioeETitulo(String nomeUsuario, String titulo);
}
