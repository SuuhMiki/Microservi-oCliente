# Script de Testes da API de Clientes
Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "TESTES DA API DE CLIENTES" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$baseUrl = "http://localhost:8080/api/clientes"

# Aguardar servidor estar pronto
Write-Host "Aguardando servidor inicializar..." -ForegroundColor Yellow
Start-Sleep -Seconds 5

# Teste 1: GET - Listar todos os clientes
Write-Host "`n[TESTE 1] GET /api/clientes - Listar todos os clientes" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri $baseUrl -Method Get
    Write-Host "✓ Sucesso! Total de clientes: $($response.Count)" -ForegroundColor Green
    $response | ForEach-Object { Write-Host "  - ID: $($_.id), Nome: $($_.nome), CPF: $($_.cpf)" }
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 2: GET - Buscar cliente por ID
Write-Host "`n[TESTE 2] GET /api/clientes/1 - Buscar cliente por ID" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/1" -Method Get
    Write-Host "✓ Sucesso! Cliente encontrado: $($response.nome)" -ForegroundColor Green
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 3: GET - Buscar por CPF
Write-Host "`n[TESTE 3] GET /api/clientes/cpf/12345678901" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/cpf/12345678901" -Method Get
    Write-Host "✓ Sucesso! Cliente: $($response.nome), Email: $($response.email)" -ForegroundColor Green
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 4: GET - Buscar por nome
Write-Host "`n[TESTE 4] GET /api/clientes/buscar?nome=Silva" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/buscar?nome=Silva" -Method Get
    Write-Host "✓ Sucesso! Encontrados $($response.Count) cliente(s)" -ForegroundColor Green
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 5: GET - Buscar por cidade
Write-Host "`n[TESTE 5] GET /api/clientes/cidade/São Paulo" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/cidade/São Paulo" -Method Get
    Write-Host "✓ Sucesso! Clientes em São Paulo: $($response.Count)" -ForegroundColor Green
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 6: GET - Buscar por estado
Write-Host "`n[TESTE 6] GET /api/clientes/estado/SP" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/estado/SP" -Method Get
    Write-Host "✓ Sucesso! Clientes em SP: $($response.Count)" -ForegroundColor Green
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 7: GET - Listar apenas ativos
Write-Host "`n[TESTE 7] GET /api/clientes/ativos" -ForegroundColor Green
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/ativos" -Method Get
    Write-Host "✓ Sucesso! Clientes ativos: $($response.Count)" -ForegroundColor Green
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
}

# Teste 8: POST - Criar novo cliente
Write-Host "`n[TESTE 8] POST /api/clientes - Criar novo cliente" -ForegroundColor Green
$novoCliente = @{
    nome = "Teste Silva"
    cpf = "11111111111"
    email = "teste@email.com"
    telefone = "11999999999"
    endereco = "Rua Teste, 100"
    cidade = "São Paulo"
    estado = "SP"
    cep = "01234567"
    ativo = $true
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri $baseUrl -Method Post -Body $novoCliente -ContentType "application/json"
    Write-Host "✓ Sucesso! Cliente criado com ID: $($response.id)" -ForegroundColor Green
    $clienteId = $response.id
} catch {
    Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
    $clienteId = $null
}

# Teste 9: PUT - Atualizar cliente
if ($clienteId) {
    Write-Host "`n[TESTE 9] PUT /api/clientes/$clienteId - Atualizar cliente" -ForegroundColor Green
    $clienteAtualizado = @{
        nome = "Teste Silva Atualizado"
        cpf = "11111111111"
        email = "teste.atualizado@email.com"
        telefone = "11988888888"
        endereco = "Rua Teste Atualizada, 200"
        cidade = "São Paulo"
        estado = "SP"
        cep = "01234567"
        ativo = $true
    } | ConvertTo-Json

    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/$clienteId" -Method Put -Body $clienteAtualizado -ContentType "application/json"
        Write-Host "✓ Sucesso! Cliente atualizado: $($response.nome)" -ForegroundColor Green
    } catch {
        Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# Teste 10: PATCH - Inativar cliente
if ($clienteId) {
    Write-Host "`n[TESTE 10] PATCH /api/clientes/$clienteId/inativar" -ForegroundColor Green
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/$clienteId/inativar" -Method Patch
        Write-Host "✓ Sucesso! Cliente inativado. Status ativo: $($response.ativo)" -ForegroundColor Green
    } catch {
        Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# Teste 11: PATCH - Ativar cliente
if ($clienteId) {
    Write-Host "`n[TESTE 11] PATCH /api/clientes/$clienteId/ativar" -ForegroundColor Green
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/$clienteId/ativar" -Method Patch
        Write-Host "✓ Sucesso! Cliente ativado. Status ativo: $($response.ativo)" -ForegroundColor Green
    } catch {
        Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# Teste 12: DELETE - Deletar cliente
if ($clienteId) {
    Write-Host "`n[TESTE 12] DELETE /api/clientes/$clienteId" -ForegroundColor Green
    try {
        Invoke-RestMethod -Uri "$baseUrl/$clienteId" -Method Delete
        Write-Host "✓ Sucesso! Cliente deletado" -ForegroundColor Green
    } catch {
        Write-Host "✗ Erro: $($_.Exception.Message)" -ForegroundColor Red
    }
}

# Teste 13: Validação - Tentar criar cliente com CPF inválido
Write-Host "`n[TESTE 13] POST com validação - CPF inválido (deve falhar)" -ForegroundColor Green
$clienteInvalido = @{
    nome = "Cliente Invalido"
    cpf = "123"
    email = "invalido@email.com"
    telefone = "11999999999"
    endereco = "Rua Teste, 100"
    cidade = "São Paulo"
    estado = "SP"
    cep = "01234567"
    ativo = $true
} | ConvertTo-Json

try {
    Invoke-RestMethod -Uri $baseUrl -Method Post -Body $clienteInvalido -ContentType "application/json"
    Write-Host "✗ FALHA: Deveria ter rejeitado CPF inválido!" -ForegroundColor Red
} catch {
    if ($_.Exception.Response.StatusCode -eq 400) {
        Write-Host "✓ Sucesso! Validação funcionou - rejeitou CPF inválido" -ForegroundColor Green
    } else {
        Write-Host "✗ Erro inesperado: $($_.Exception.Message)" -ForegroundColor Red
    }
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "TESTES CONCLUÍDOS!" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan
