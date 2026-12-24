package com.System.BarberShop.infrastructure.adapter.out.persistence;
import com.System.BarberShop.domain.model.Servico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServicoWebRepository extends JpaRepository<Servico, UUID> {
    Optional<Servico> findByServicoNomeIgnoreCase(String servicoNome);
    List<Servico> findByServicoNomeContainingIgnoreCase(String servicoNome);
    boolean existsByServicoNomeIgnoreCase(String servicoNome);

    boolean existsByServicoNomeIgnoreCaseAndServicoIdNot(String servicoNome, UUID servicoId);

    Optional<Servico> findByServicoIdAndActiveStatusTrue(UUID servicoId);
    List<Servico> findByActiveStatusTrueOrderByServicoNomeAsc();
    List<Servico> findByActiveStatus(boolean status);
    Page<Servico> findByActiveStatusTrue(Pageable pageable);
    List<Servico> findByServicoNomeContainingIgnoreCaseAndActiveStatusTrue(String servicoNome);

    List<Servico> findByActiveStatusTrueAndPrecoBetweenOrderByPrecoAsc(BigDecimal precoMin, BigDecimal precoMax);
    List<Servico> findByActiveStatusTrueAndPrecoBetweenOrderByPrecoDesc(BigDecimal precoMin, BigDecimal precoMax);
    List<Servico> findByActiveStatusTrueAndDuracaoLessThanEqualOrderByDuracaoAsc(int duracaoMaxima);

    //Busca única
    @Query("SELECT s FROM Servico s WHERE s.activeStatus = true AND (" +
            "LOWER(s.servicoNome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
            "LOWER(s.descricao) LIKE LOWER(CONCAT('%', :termo, '%')))")
    List<Servico> buscarAtivosPorTermo(@Param("termo") String termo);

    long countByActiveStatusTrue();
}
