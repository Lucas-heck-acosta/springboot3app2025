package lucas.heck.springboot3app2025.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lucas.heck.springboot3app2025.entity.Usuario;
import lucas.heck.springboot3app2025.repository.UsuarioRepository;

@Service
public class UsuarioService implements IUsuarioService {
    
    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario buscarPorId(Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent()) {
            return usuario.get();
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id inválido");
    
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
