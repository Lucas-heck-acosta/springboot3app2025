package lucas.heck.springboot3app2025.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lucas.heck.springboot3app2025.entity.Autorizacao;
import lucas.heck.springboot3app2025.entity.Usuario;
import lucas.heck.springboot3app2025.repository.AutorizacaoRepository;
import lucas.heck.springboot3app2025.repository.UsuarioRepository;

@Service
public class UsuarioService implements IUsuarioService {
    
    private UsuarioRepository usuarioRepository;
    private AutorizacaoRepository autRepo;


    public UsuarioService(UsuarioRepository usuarioRepository, AutorizacaoRepository autRepo) {
        this.usuarioRepository = usuarioRepository;
        this.autRepo = autRepo;
    }

    public Usuario buscarPorId(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent()) {
            return usuario.get();
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id inválido");
    
    }
    @Transactional
    public Usuario novoUsuarioAutorizacao(String nome, String senha, String nomeAutorizacao) {
        Usuario usuario = new Usuario(nome, senha);
        Optional<Autorizacao> autOp = autRepo.findByNome(nomeAutorizacao);
        Autorizacao autorizacao;
        if (autOp.isEmpty()) {
            autorizacao = new Autorizacao();
            autorizacao.setNome(nomeAutorizacao);
            autRepo.save(autorizacao);
        } else {
            autorizacao = autOp.get();
        }

        usuario.setAutorizacoes(new ArrayList<Autorizacao>());
        usuario.getAutorizacoes().add(autorizacao);
        return usuarioRepository.save(usuario);
    }

    public Usuario novoUsuario(Usuario usuario) {
        if (usuario == null || usuario.getNome() == null || usuario.getSenha() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome e senha inválidos");
        }
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> buscarTodos() {
        return usuarioRepository.findAll();
    }
}
