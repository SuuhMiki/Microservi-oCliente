package com.microservico.cliente.controller;

import com.microservico.cliente.dto.ClienteDTO;
import com.microservico.cliente.dto.ClienteResponseDTO;
import com.microservico.cliente.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "API de gerenciamento de clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    @Operation(summary = "Listar todos os clientes", description = "Retorna uma lista com todos os clientes cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista de clientes retornada com sucesso")
    public ResponseEntity<List<ClienteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cliente por ID", description = "Retorna um cliente específico pelo seu ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<ClienteResponseDTO> buscarPorId(
            @Parameter(description = "ID do cliente") @PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @GetMapping("/cpf/{cpf}")
    @Operation(summary = "Buscar cliente por CPF", description = "Retorna um cliente específico pelo seu CPF")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<ClienteResponseDTO> buscarPorCpf(
            @Parameter(description = "CPF do cliente") @PathVariable String cpf) {
        return ResponseEntity.ok(clienteService.buscarPorCpf(cpf));
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar clientes por nome", description = "Retorna uma lista de clientes que contém o nome informado")
    @ApiResponse(responseCode = "200", description = "Lista de clientes retornada")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorNome(
            @Parameter(description = "Nome ou parte do nome do cliente") @RequestParam String nome) {
        return ResponseEntity.ok(clienteService.buscarPorNome(nome));
    }

    @GetMapping("/cidade/{cidade}")
    @Operation(summary = "Buscar clientes por cidade", description = "Retorna uma lista de clientes de uma cidade específica")
    @ApiResponse(responseCode = "200", description = "Lista de clientes retornada")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorCidade(
            @Parameter(description = "Nome da cidade") @PathVariable String cidade) {
        return ResponseEntity.ok(clienteService.buscarPorCidade(cidade));
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar clientes por estado", description = "Retorna uma lista de clientes de um estado específico")
    @ApiResponse(responseCode = "200", description = "Lista de clientes retornada")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorEstado(
            @Parameter(description = "Sigla do estado (UF)") @PathVariable String estado) {
        return ResponseEntity.ok(clienteService.buscarPorEstado(estado));
    }

    @GetMapping("/ativos")
    @Operation(summary = "Listar clientes ativos", description = "Retorna uma lista com todos os clientes ativos")
    @ApiResponse(responseCode = "200", description = "Lista de clientes ativos retornada")
    public ResponseEntity<List<ClienteResponseDTO>> listarAtivos() {
        return ResponseEntity.ok(clienteService.buscarAtivos());
    }

    @PostMapping
    @Operation(summary = "Criar novo cliente", description = "Cria um novo cliente no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "409", description = "Cliente já existe (CPF ou email duplicado)")
    })
    public ResponseEntity<ClienteResponseDTO> criar(
            @Parameter(description = "Dados do cliente") @Valid @RequestBody ClienteDTO clienteDTO) {
        ClienteResponseDTO clienteCriado = clienteService.criar(clienteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteCriado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cliente", description = "Atualiza os dados de um cliente existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
        @ApiResponse(responseCode = "409", description = "CPF ou email já cadastrado para outro cliente")
    })
    public ResponseEntity<ClienteResponseDTO> atualizar(
            @Parameter(description = "ID do cliente") @PathVariable Long id,
            @Parameter(description = "Novos dados do cliente") @Valid @RequestBody ClienteDTO clienteDTO) {
        return ResponseEntity.ok(clienteService.atualizar(id, clienteDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar cliente", description = "Remove um cliente do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Cliente deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do cliente") @PathVariable Long id) {
        clienteService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/inativar")
    @Operation(summary = "Inativar cliente", description = "Marca um cliente como inativo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente inativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<ClienteResponseDTO> inativar(
            @Parameter(description = "ID do cliente") @PathVariable Long id) {
        return ResponseEntity.ok(clienteService.inativar(id));
    }

    @PatchMapping("/{id}/ativar")
    @Operation(summary = "Ativar cliente", description = "Marca um cliente como ativo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente ativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<ClienteResponseDTO> ativar(
            @Parameter(description = "ID do cliente") @PathVariable Long id) {
        return ResponseEntity.ok(clienteService.ativar(id));
    }
}
