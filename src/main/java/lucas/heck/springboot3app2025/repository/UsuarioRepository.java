package lucas.heck.springboot3app2025.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import lucas.heck.springboot3app2025.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    
    public Optional<Usuario> findByNome(String nome);

    @Query("SELECT u from Usuario u WHERE u.nome = ?1")
    public Optional<Usuario> buscarPeloNome(String nome);

    public List<Usuario> findByNomeContains(String nome);
    
    @Query("SELECT u FROM Usuario u WHERE u.nome like %?1%")
    public List<Usuario> buscarPorNomeContendo(String nome);

    public Optional<Usuario> findByNomeAndSenha(String nome, String senha);

    @Query("SELECT u FROM Usuario u WHERE u.nome = ?1 AND u.senha = ?2")
    public Optional<Usuario> buscarPorNomeESenha(String nome, String senha);

    public List<Usuario> findByAutorizacoesNome(String nomeAutorizacao);

    @Query("SELECT u FROM Usuario u JOIN u.autorizacoes a WHERE a.nome = :nome")
    public List<Usuario> buscarPeloNomeAutorizacao(@Param("nome") String nomeAutorizacao);
}
