package lucas.heck.springboot3app2025.service;
import lucas.heck.springboot3app2025.entity.Usuario;
import java.util.List;

public interface IUsuarioService {
    Usuario buscarPorId(Long id);
    Usuario novoUsuario(Usuario usuario);
    List<Usuario> buscarTodos();
}
