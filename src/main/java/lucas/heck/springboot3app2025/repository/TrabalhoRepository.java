package lucas.heck.springboot3app2025.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import lucas.heck.springboot3app2025.entity.Trabalho;

public interface TrabalhoRepository extends JpaRepository<Trabalho, Long>{
    
    @Query("SELECT t FROM Trabalho t JOIN t.usuario u WHERE u.nome LIKE %?1% AND t.titulo LIKE %?2%")
    public List<Trabalho> buscarPorUsuarioeETitulo(String nomeUsuario, String titulo);

    public List<Trabalho> findByUsuarioNomeContainsAndTituloContains(String nomeUsuario, String titulo);

}
