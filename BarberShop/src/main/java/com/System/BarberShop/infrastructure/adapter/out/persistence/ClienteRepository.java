package com.System.BarberShop.infrastructure.adapter.out.persistence;
import com.System.BarberShop.domain.model.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
    List<Cliente> findByNomeIgnoreCase(String nome);
    List<Cliente> findByNomeContainingIgnoreCase(String nome);

    Optional<Cliente> findByTelefone(String telefone);
    List<Cliente> findByTelefoneContaining(String telefone);
    boolean existsByTelefone(String telefone);

    Optional<Cliente> findByEmailIgnoreCase(String email);
    List<Cliente> findByEmailContainingIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);

    List<Cliente> findByActiveStatus(boolean status);

    boolean existsByEmailIgnoreCaseAndClienteIdNot(String email, UUID clienteId);
    boolean existsByTelefoneAndClienteIdNot(String telefone, UUID clienteId);

    Optional<Cliente> findByClienteIdAndActiveStatusTrue(UUID clienteId);
    List<Cliente> findByNomeContainingIgnoreCaseAndActiveStatusTrue(String nome);
    Page<Cliente> findByActiveStatusTrue(Pageable pageable);

    // Pesquisa por nome, telefone OU email em uma única query
    @Query("SELECT c FROM Cliente c WHERE c.activeStatus = true AND (" +
            "LOWER(c.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
            "c.telefone LIKE CONCAT('%', :termo, '%') OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :termo, '%')))")
    List<Cliente> buscarAtivosPorTermo(@Param("termo") String termo);

    long countByActiveStatusTrue();
    List<Cliente> findByCreatedAtBetween(LocalDateTime inicio, LocalDateTime fim);
}