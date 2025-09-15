package lucas.heck.springboot3app2025.repository;
import java.util.Optional;

import lucas.heck.springboot3app2025.entity.Autorizacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorizacaoRepository extends JpaRepository<Autorizacao, Long> {
    Optional<Autorizacao> findByNome(String nome);
        
}
