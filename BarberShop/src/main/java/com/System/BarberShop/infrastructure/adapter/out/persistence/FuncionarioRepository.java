package com.System.BarberShop.infrastructure.adapter.out.persistence;
import com.System.BarberShop.domain.model.Funcionario;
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
public interface FuncionarioRepository extends JpaRepository<Funcionario, UUID> {
    List<Funcionario> findByNomeIgnoreCase(String nome);
    List<Funcionario> findByNomeContainingIgnoreCase(String nome);

    Optional<Funcionario> findByTelefone(String telefone);
    List<Funcionario> findByTelefoneContaining(String telefone);
    boolean existsByTelefone(String telefone);

    Optional<Funcionario> findByEmailIgnoreCase(String email);
    List<Funcionario> findByEmailContainingIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);

    List<Funcionario> findByActiveStatus(boolean status);

    boolean existsByEmailIgnoreCaseAndFuncionarioIdNot(String email, UUID funcionarioId);
    boolean existsByTelefoneAndFuncionarioIdNot(String telefone, UUID funcionarioId);

    Optional<Funcionario> findByFuncionarioIdAndActiveStatusTrue(UUID funcionarioId);
    List<Funcionario> findByNomeContainingIgnoreCaseAndActiveStatusTrue(String nome);
    Page<Funcionario> findByActiveStatusTrue(Pageable pageable);

    // Pesquisa por nome, telefone OU email em uma única query
    @Query("SELECT c FROM Funcionario c WHERE c.activeStatus = true AND (" +
            "LOWER(c.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
            "c.telefone LIKE CONCAT('%', :termo, '%') OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :termo, '%')))")
    List<Funcionario> buscarAtivosPorTermo(@Param("termo") String termo);

    long countByActiveStatusTrue();
    List<Funcionario> findByCreatedAtBetween(LocalDateTime inicio, LocalDateTime fim);
}
