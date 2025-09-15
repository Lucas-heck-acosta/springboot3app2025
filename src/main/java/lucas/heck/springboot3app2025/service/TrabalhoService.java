package lucas.heck.springboot3app2025.service;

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
        return trabalhoRepository.save(trabalho);
    }

    @Override
    public List<Trabalho> buscarTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarTodos'");
    }

    @Override
    public List<Trabalho> buscarPorUsuarioeETitulo(String nomeUsuario, String titulo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorUsuarioeETitulo'");
    }
    
}
