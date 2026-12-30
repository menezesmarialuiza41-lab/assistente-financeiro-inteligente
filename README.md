# Assistente Financeiro Inteligente

API desenvolvida em Java com Spring Boot e Spring AI, com o objetivo de auxiliar no gerenciamento financeiro por meio de inteligência artificial.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring AI
- Ollama
- Qwen 2.5
- H2 Database
- Spring Data JPA
- Whisper.cpp
- Piper
- Maven
- Postman

## Funcionalidades

- Cadastro de receitas e despesas.
- Consulta de movimentações financeiras.
- Cálculo automático do saldo.
- Resumo financeiro.
- Edição e exclusão de movimentações.
- Conversação com inteligência artificial.
- Consulta de informações financeiras por IA.
- Transcrição de comandos de voz para texto.
- Preparação para geração de respostas em áudio.

## Endpoints principais

| Método | Endpoint | Função |
|---|---|---|
| POST | `/movimentacoes` | Cadastrar movimentação |
| GET | `/movimentacoes` | Listar movimentações |
| GET | `/movimentacoes/saldo` | Consultar saldo |
| GET | `/movimentacoes/resumo` | Consultar resumo |
| PUT | `/movimentacoes/{id}` | Editar movimentação |
| DELETE | `/movimentacoes/{id}` | Excluir movimentação |
| POST | `/ia/conversar` | Conversar com a IA |
| POST | `/ia/comando-voz` | Enviar comando de voz |
| POST | `/ia/responder-audio` | Solicitar resposta em áudio |


## Execução do projeto

### Pré-requisitos

- Java JDK compatível com o projeto.
- Ollama instalado.
- Modelo `qwen2.5:3b-instruct` baixado no Ollama.
- Whisper.cpp instalado.
- Piper instalado.
- Maven (opcional, pois o projeto possui Maven Wrapper).

### Configuração

1. Clone este repositório.
2. Configure o Ollama e baixe o modelo:

```bash
ollama pull qwen2.5:3b-instruct
```

3. Configure as variáveis de ambiente no Windows:

```powershell
$env:WHISPER_EXECUTABLE="caminho/para/whisper-cli.exe"
$env:WHISPER_MODEL="caminho/para/ggml-base.bin"

$env:PIPER_EXECUTABLE="caminho/para/piper.exe"
$env:PIPER_MODEL="caminho/para/modelo.onnx"
$env:PIPER_CONFIG="caminho/para/modelo.onnx.json"
```

4. Execute a aplicação:

```powershell
.\mvnw.cmd spring-boot:run
```

### Banco de dados

O projeto utiliza H2 Database com persistência local.

### Observação sobre áudio

A transcrição de áudio utiliza Whisper.cpp. A geração de respostas em áudio está preparada com Piper, mas ainda depende da validação da compatibilidade do modelo de voz utilizado.


## Banco de dados

O projeto utiliza H2 Database com persistência local.

## Objetivo

Projeto desenvolvido para praticar Java, Programação Orientada a Objetos, desenvolvimento de APIs REST, integração com inteligência artificial e processamento de áudio.