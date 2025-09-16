package lucas.heck.springboot3app2025.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lucas.heck.springboot3app2025.entity.Trabalho;
import lucas.heck.springboot3app2025.repository.TrabalhoRepository;

@Service
public class TrabalhoService implements ITrabalhoService {

    private TrabalhoRepository trabalhoRepository;

    public TrabalhoService(TrabalhoRepository trabalhoRepository) {
        this.trabalhoRepository = trabalhoRepository;
    }

    public Trabalho novoTrabalho(Trabalho trabalho) {
        if (trabalho == null || trabalho.getTitulo() == null || trabalho.getUsuario() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Título e usuário são obrigatórios");
        }
        if (trabalho.getDataHoraEntrega() == null) {
            trabalho.setDataHoraEntrega(LocalDateTime.now());
        }
        return trabalhoRepository.save(trabalho);
    }

    @Override
    public List<Trabalho> buscarTodos() {
        return trabalhoRepository.findAll();
    }

    @Override
    public List<Trabalho> buscarPorUsuarioeETitulo(String nomeUsuario, String titulo) {
        if (nomeUsuario == null || nomeUsuario.isBlank() || titulo == null || titulo.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome do usuário e título são obrigatórios");
        }
        return trabalhoRepository.buscarPorUsuarioeETitulo(nomeUsuario, titulo);
    }
    
}
