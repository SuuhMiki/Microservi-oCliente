package com.microservico.cliente.repository;

import com.microservico.cliente.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByCpf(String cpf);

    Optional<Cliente> findByEmail(String email);

    List<Cliente> findByAtivo(Boolean ativo);

    List<Cliente> findByNomeContainingIgnoreCase(String nome);

    List<Cliente> findByCidadeIgnoreCase(String cidade);

    List<Cliente> findByEstadoIgnoreCase(String estado);

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);
}
