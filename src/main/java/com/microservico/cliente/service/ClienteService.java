package com.microservico.cliente.service;

import com.microservico.cliente.dto.ClienteDTO;
import com.microservico.cliente.dto.ClienteResponseDTO;
import com.microservico.cliente.exception.ClienteNotFoundException;
import com.microservico.cliente.exception.DuplicateClienteException;
import com.microservico.cliente.model.Cliente;
import com.microservico.cliente.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ModelMapper modelMapper;

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listarTodos() {
        log.info("Listando todos os clientes");
        return clienteRepository.findAll().stream()
                .map(cliente -> modelMapper.map(cliente, ClienteResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClienteResponseDTO buscarPorId(Long id) {
        log.info("Buscando cliente por ID: {}", id);
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com ID: " + id));
        return modelMapper.map(cliente, ClienteResponseDTO.class);
    }

    @Transactional(readOnly = true)
    public ClienteResponseDTO buscarPorCpf(String cpf) {
        log.info("Buscando cliente por CPF: {}", cpf);
        Cliente cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com CPF: " + cpf));
        return modelMapper.map(cliente, ClienteResponseDTO.class);
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> buscarPorNome(String nome) {
        log.info("Buscando clientes por nome: {}", nome);
        return clienteRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(cliente -> modelMapper.map(cliente, ClienteResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> buscarPorCidade(String cidade) {
        log.info("Buscando clientes por cidade: {}", cidade);
        return clienteRepository.findByCidadeIgnoreCase(cidade).stream()
                .map(cliente -> modelMapper.map(cliente, ClienteResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> buscarPorEstado(String estado) {
        log.info("Buscando clientes por estado: {}", estado);
        return clienteRepository.findByEstadoIgnoreCase(estado).stream()
                .map(cliente -> modelMapper.map(cliente, ClienteResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> buscarAtivos() {
        log.info("Buscando clientes ativos");
        return clienteRepository.findByAtivo(true).stream()
                .map(cliente -> modelMapper.map(cliente, ClienteResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Transactional
    public ClienteResponseDTO criar(ClienteDTO clienteDTO) {
        log.info("Criando novo cliente: {}", clienteDTO.getNome());
        
        if (clienteRepository.existsByCpf(clienteDTO.getCpf())) {
            throw new DuplicateClienteException("Já existe um cliente cadastrado com o CPF: " + clienteDTO.getCpf());
        }
        
        if (clienteRepository.existsByEmail(clienteDTO.getEmail())) {
            throw new DuplicateClienteException("Já existe um cliente cadastrado com o email: " + clienteDTO.getEmail());
        }

        Cliente cliente = modelMapper.map(clienteDTO, Cliente.class);
        cliente.setAtivo(true);
        Cliente clienteSalvo = clienteRepository.save(cliente);
        
        log.info("Cliente criado com sucesso: ID {}", clienteSalvo.getId());
        return modelMapper.map(clienteSalvo, ClienteResponseDTO.class);
    }

    @Transactional
    public ClienteResponseDTO atualizar(Long id, ClienteDTO clienteDTO) {
        log.info("Atualizando cliente ID: {}", id);
        
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com ID: " + id));

        if (!clienteExistente.getCpf().equals(clienteDTO.getCpf()) 
                && clienteRepository.existsByCpf(clienteDTO.getCpf())) {
            throw new DuplicateClienteException("Já existe um cliente cadastrado com o CPF: " + clienteDTO.getCpf());
        }

        if (!clienteExistente.getEmail().equals(clienteDTO.getEmail()) 
                && clienteRepository.existsByEmail(clienteDTO.getEmail())) {
            throw new DuplicateClienteException("Já existe um cliente cadastrado com o email: " + clienteDTO.getEmail());
        }

        modelMapper.map(clienteDTO, clienteExistente);
        clienteExistente.setId(id);
        Cliente clienteAtualizado = clienteRepository.save(clienteExistente);
        
        log.info("Cliente atualizado com sucesso: ID {}", id);
        return modelMapper.map(clienteAtualizado, ClienteResponseDTO.class);
    }

    @Transactional
    public void deletar(Long id) {
        log.info("Deletando cliente ID: {}", id);
        
        if (!clienteRepository.existsById(id)) {
            throw new ClienteNotFoundException("Cliente não encontrado com ID: " + id);
        }
        
        clienteRepository.deleteById(id);
        log.info("Cliente deletado com sucesso: ID {}", id);
    }

    @Transactional
    public ClienteResponseDTO inativar(Long id) {
        log.info("Inativando cliente ID: {}", id);
        
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com ID: " + id));
        
        cliente.setAtivo(false);
        Cliente clienteInativado = clienteRepository.save(cliente);
        
        log.info("Cliente inativado com sucesso: ID {}", id);
        return modelMapper.map(clienteInativado, ClienteResponseDTO.class);
    }

    @Transactional
    public ClienteResponseDTO ativar(Long id) {
        log.info("Ativando cliente ID: {}", id);
        
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente não encontrado com ID: " + id));
        
        cliente.setAtivo(true);
        Cliente clienteAtivado = clienteRepository.save(cliente);
        
        log.info("Cliente ativado com sucesso: ID {}", id);
        return modelMapper.map(clienteAtivado, ClienteResponseDTO.class);
    }
}
