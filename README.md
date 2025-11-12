# 📚 Narrarium - Sistema de Catálogo Pessoal

<div align="center">

![Narrarium](Narrarium.png)

**Sistema Desktop para Gerenciamento de Catálogo de Entretenimento**

[![Java](https://img.shields.io/badge/Java-24-orange?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![JavaFX](https://img.shields.io/badge/JavaFX-22.0.2-blue?logo=java&logoColor=white)](https://openjfx.io/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-red?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![JUnit](https://img.shields.io/badge/JUnit-5.10.2-green?logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![License](https://img.shields.io/badge/License-Academic-yellow)]()

</div>

---

## 📋 Sobre o Projeto

**Narrarium** é um sistema desktop desenvolvido em **JavaFX** para gerenciamento de catálogo pessoal de entretenimento, permitindo aos usuários organizarem e acompanharem seus **Filmes**, **Séries** e **Livros**. Similar a plataformas como MyAnimeList ou Letterboxd, o sistema oferece funcionalidades completas de cadastro, acompanhamento de progresso, filtros avançados e geração de relatórios personalizados.

### 🎓 Contexto Acadêmico

Projeto desenvolvido para a disciplina de **Linguagem de Programação II** do **Instituto Federal de São Paulo (IFSP) - Campus Votuporanga**, com foco em aplicar conceitos avançados de Programação Orientada a Objetos, padrões de projeto, arquitetura de software e boas práticas de desenvolvimento.

### 👥 Equipe

- **Gabriel Nossa Theodoro** - [GitHub](https://github.com/gabrielnossa)
- **Pedro Colavite Conilho** - [GitHub](https://github.com/colavitepedro)

---

## ✨ Funcionalidades

### 🔐 Autenticação e Gerenciamento de Usuários
- ✅ Sistema completo de login e cadastro
- ✅ Validação de credenciais com regras de negócio
- ✅ Gerenciamento de sessão com padrão Singleton
- ✅ Tratamento de exceções customizadas

### 📽️ Gerenciamento de Catálogo
- ✅ **Adicionar itens** ao catálogo (Filmes, Séries, Livros)
- ✅ **Visualizar** todos os itens em TableView dinâmica
- ✅ **Editar informações** de itens existentes
- ✅ **Remover itens** do catálogo
- ✅ **Buscar** itens por título
- ✅ **Filtrar** por tipo (Filme/Série/Livro)
- ✅ **Filtrar** por status (Planejado/Assistindo/Completo/Abandonado)
- ✅ **Acompanhar progresso**:
  - Episódios assistidos para séries
  - Páginas lidas para livros
  - Duração e status para filmes

### 📊 Sistema de Relatórios (Factory Method)
- ✅ **Relatório por Tipo**: Quantidade de filmes, séries e livros
- ✅ **Relatório por Gênero**: Distribuição por categorias
- ✅ **Relatório por Status**: Itens planejados, em progresso, completos ou abandonados

### 🎨 Interface Gráfica Moderna
- ✅ Design intuitivo e responsivo
- ✅ Telas em FXML com controllers dedicados
- ✅ Feedback visual com Alerts personalizados
- ✅ Navegação fluida entre telas
- ✅ Componentes dinâmicos (TableView, ComboBox)

---

## 🏗️ Arquitetura do Projeto

O Narrarium implementa uma **arquitetura em camadas (Layered Architecture)** bem definida, seguindo os princípios **SOLID** e padrões de projeto consolidados. A separação de responsabilidades garante **manutenibilidade**, **testabilidade** e **escalabilidade** do código.

---

### 📐 Visão Geral da Arquitetura

```
┌─────────────────────────────────────────────────────────────────┐
│                    CAMADA DE APRESENTAÇÃO                       │
│  ┌────────────────────────────────────────────────────────┐   │
│  │  Controllers JavaFX (7 classes)                        │   │
│  │  - LoginController                                     │   │
│  │  - PrincipalController                                 │   │
│  │  - CadastroItemController                             │   │
│  │  - AdicionarFilme/Serie/LivroController              │   │
│  │  - EditarItemController                               │   │
│  └────────────────────────────────────────────────────────┘   │
│                           ↕️ (delega para)                      │
│  ┌────────────────────────────────────────────────────────┐   │
│  │  Views FXML (7 arquivos)                              │   │
│  │  - telaLogin.fxml, telaPrincipal.fxml, etc.          │   │
│  └────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────────┐
│                    CAMADA DE NEGÓCIO                            │
│  ┌────────────────────────────────────────────────────────┐   │
│  │  Services (2 classes)                                  │   │
│  │  - UsuarioService    → Autenticação, validações       │   │
│  │  - CatalogoService   → CRUD itens, filtros            │   │
│  └────────────────────────────────────────────────────────┘   │
│                           ↕️                                    │
│  ┌────────────────────────────────────────────────────────┐   │
│  │  Padrões de Projeto (Factory Package)                 │   │
│  │  - SessaoUsuario (Singleton)                          │   │
│  │  - RelatorioFactory (Factory Method)                  │   │
│  │  - Relatorio (Interface) + 3 implementações           │   │
│  └────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────────┐
│                    CAMADA DE DOMÍNIO                            │
│  ┌────────────────────────────────────────────────────────┐   │
│  │  Model Classes (5 classes)                            │   │
│  │  - Usuario                                             │   │
│  │  - ItemCatalogo (abstrata) ← Herança                 │   │
│  │      ├── Filme                                        │   │
│  │      ├── Serie                                        │   │
│  │      └── Livro                                        │   │
│  └────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                            ↕️
┌─────────────────────────────────────────────────────────────────┐
│                  CAMADA DE EXCEÇÕES                             │
│  - RegraNegocioException (base)                                │
│      ├── ValidacaoException                                     │
│      ├── AutenticacaoException                                 │
│      └── UsuarioNaoEncontradoException                         │
└─────────────────────────────────────────────────────────────────┘
```

---

### 📁 Estrutura Detalhada do Projeto

```
📦 GabrielNossa_PedroColavite_ProjetoFinal
│
├── 📂 src/main/java/com/projetofinal/gabrielnossa_pedrocolavite_projetofinal/
│   │
│   ├── 📂 model/                         # 🟦 CAMADA DE DOMÍNIO
│   │   │
│   │   ├── Usuario.java                  # Entidade de usuário
│   │   │   • Long id
│   │   │   • String nome, email, senha
│   │   │   • List<ItemCatalogo> catalogo
│   │   │   • Métodos: adicionarItem(), removerItem(), getCatalogo()
│   │   │
│   │   ├── ItemCatalogo.java             # Classe ABSTRATA base
│   │   │   • Long id
│   │   │   • String titulo, genero, status, observacoes, imagemUrl
│   │   │   • Integer anoLancamento
│   │   │   • Double avaliacao
│   │   │   • LocalDate dataAdicao
│   │   │   • abstract String getTipoItem()    ← Polimorfismo
│   │   │   • abstract String getProgresso()   ← Polimorfismo
│   │   │
│   │   ├── Filme.java extends ItemCatalogo
│   │   │   • Integer duracao
│   │   │   • getTipoItem() → "Filme"
│   │   │   • getProgresso() → status ("Assistido"/"Não Assistido")
│   │   │
│   │   ├── Serie.java extends ItemCatalogo
│   │   │   • Integer totalEpisodios, episodiosAssistidos
│   │   │   • getTipoItem() → "Série"
│   │   │   • getProgresso() → "X/Y episódios"
│   │   │
│   │   └── Livro.java extends ItemCatalogo
│   │       • Integer totalPaginas, paginasLidas
│   │       • String autor
│   │       • getTipoItem() → "Livro"
│   │       • getProgresso() → "X/Y páginas"
│   │
│   ├── 📂 service/                       # 🟩 CAMADA DE NEGÓCIO
│   │   │
│   │   ├── UsuarioService.java
│   │   │   • Map<String, Usuario> usuarios (armazena por email)
│   │   │   • cadastrarUsuario(Usuario) throws ValidacaoException
│   │   │   • autenticar(email, senha) throws AutenticacaoException
│   │   │   • validarDadosCadastro(Usuario)
│   │   │   • buscarPorEmail(String) throws UsuarioNaoEncontradoException
│   │   │   • existeEmail(String) → boolean
│   │   │   • listarTodos() → List<Usuario>
│   │   │
│   │   └── CatalogoService.java
│   │       • static Long proximoId (gerador de IDs)
│   │       • adicionarItem(ItemCatalogo) throws RegraNegocioException
│   │       • removerItem(Long id) throws ValidacaoException
│   │       • atualizarItem(ItemCatalogo)
│   │       • listarTodos() → List<ItemCatalogo>
│   │       • buscarPorTitulo(String) → List<ItemCatalogo>
│   │       • filtrarPorTipo(String) → List<ItemCatalogo>
│   │       • filtrarPorStatus(String) → List<ItemCatalogo>
│   │       • validarUsuarioLogado() throws RegraNegocioException
│   │       • validarItem(ItemCatalogo) throws ValidacaoException
│   │       • calcularEstatisticas() → Map<String, Integer>
│   │
│   ├── 📂 controller/                    # 🟨 CAMADA DE APRESENTAÇÃO
│   │   │
│   │   ├── LoginController.java
│   │   │   • @FXML TextField txtEmail, txtSenha
│   │   │   • @FXML Button btnLogin, btnCadastrar
│   │   │   • UsuarioService usuarioService
│   │   │   • handleLogin() → valida e autentica
│   │   │   • handleCadastrar() → abre tela de cadastro
│   │   │
│   │   ├── PrincipalController.java
│   │   │   • @FXML TableView<ItemCatalogo> tblItens
│   │   │   • @FXML TextField txtBuscar
│   │   │   • @FXML ComboBox<String> cmbTipo, cmbStatus
│   │   │   • CatalogoService catalogoService
│   │   │   • initialize() → configura TableView
│   │   │   • carregarItens() → popula tabela
│   │   │   • handleAdicionar() → abre modal
│   │   │   • handleEditar() → edita item selecionado
│   │   │   • handleRemover() → exclui item
│   │   │   • handleBuscar() → filtra por título
│   │   │   • handleFiltrar() → aplica filtros
│   │   │   • handleGerarRelatorio() → usa Factory
│   │   │
│   │   ├── CadastroItemController.java
│   │   │   • handleFilme() → abre telaAdicionarFilme.fxml
│   │   │   • handleSerie() → abre telaAdicionarSerie.fxml
│   │   │   • handleLivro() → abre telaAdicionarLivro.fxml
│   │   │
│   │   ├── AdicionarFilmeController.java
│   │   │   • @FXML TextField campos específicos de Filme
│   │   │   • handleSalvar() → cria Filme e chama service
│   │   │
│   │   ├── AdicionarSerieController.java
│   │   │   • @FXML TextField campos específicos de Série
│   │   │   • handleSalvar() → cria Serie e chama service
│   │   │
│   │   ├── AdicionarLivroController.java
│   │   │   • @FXML TextField campos específicos de Livro
│   │   │   • handleSalvar() → cria Livro e chama service
│   │   │
│   │   └── EditarItemController.java
│   │       • @FXML campos dinâmicos baseados no tipo
│   │       • initialize() → preenche campos com item da sessão
│   │       • handleSalvar() → atualiza item via service
│   │
│   ├── 📂 factory/                       # 🟪 PADRÕES DE PROJETO
│   │   │
│   │   ├── SessaoUsuario.java            # 🔹 SINGLETON
│   │   │   • static SessaoUsuario instancia
│   │   │   • Usuario usuarioLogado
│   │   │   • ItemCatalogo itemEmEdicao
│   │   │   • private SessaoUsuario() ← construtor privado
│   │   │   • static getInstancia() → retorna instância única
│   │   │   • isUsuarioLogado() → boolean
│   │   │   • limparSessao()
│   │   │
│   │   ├── RelatorioFactory.java         # 🔹 FACTORY METHOD
│   │   │   • enum TipoRelatorio { POR_TIPO, POR_GENERO, POR_STATUS }
│   │   │   • static Relatorio criarRelatorio(TipoRelatorio)
│   │   │   • Factory decide qual implementação instanciar
│   │   │
│   │   ├── Relatorio.java                # Interface
│   │   │   • String gerar(List<ItemCatalogo> itens)
│   │   │
│   │   ├── RelatorioPorTipo.java implements Relatorio
│   │   │   • gerar() → conta Filmes, Séries, Livros
│   │   │
│   │   ├── RelatorioPorGenero.java implements Relatorio
│   │   │   • gerar() → agrupa por gênero
│   │   │
│   │   └── RelatorioPorStatus.java implements Relatorio
│   │       • gerar() → agrupa por status (Planejado, Assistindo, etc.)
│   │
│   ├── 📂 exception/                     # 🟥 TRATAMENTO DE EXCEÇÕES
│   │   ├── RegraNegocioException.java    # Exception base (checked)
│   │   ├── ValidacaoException.java       # extends RegraNegocioException
│   │   ├── AutenticacaoException.java    # extends RegraNegocioException
│   │   └── UsuarioNaoEncontradoException.java # extends RegraNegocioException
│   │
│   ├── module-info.java                  # Configuração de módulos Java 9+
│   └── App.java                          # 🚀 Classe Main
│       • main(String[] args) → lança JavaFX
│       • start(Stage) → carrega telaLogin.fxml
│
├── 📂 src/main/resources/com/projetofinal/.../
│   ├── telaLogin.fxml                    # Tela de autenticação
│   ├── telaPrincipal.fxml                # Dashboard com TableView
│   ├── telaCadastroItem.fxml             # Modal de seleção de tipo
│   ├── telaAdicionarFilme.fxml           # Formulário de Filme
│   ├── telaAdicionarSerie.fxml           # Formulário de Série
│   ├── telaAdicionarLivro.fxml           # Formulário de Livro
│   ├── telaEditarItem.fxml               # Formulário de edição
│   ├── styles.css                        # CSS customizado
│   └── Narrarium.png                     # Logo
│
├── 📂 src/test/java/com/projetofinal/.../service/
│   ├── UsuarioServiceTest.java           # 12 testes JUnit 5
│   └── CatalogoServiceTest.java          # 14 testes JUnit 5
│
├── 📂 target/                            # Arquivos compilados (gerados)
├── pom.xml                               # Configuração Maven
├── nbactions.xml                         # Configuração NetBeans
└── README.md                             # Este arquivo
```

---

### 🔄 Fluxo de Dados na Arquitetura

#### **Exemplo: Adicionar um Filme**

```
1. USUÁRIO clica em "Adicionar" na telaPrincipal.fxml
                    ↓
2. PrincipalController.handleAdicionar()
   └─> Abre telaCadastroItem.fxml (modal)
                    ↓
3. USUÁRIO seleciona "Filme"
                    ↓
4. CadastroItemController.handleFilme()
   └─> Abre telaAdicionarFilme.fxml
                    ↓
5. USUÁRIO preenche formulário e clica "Salvar"
                    ↓
6. AdicionarFilmeController.handleSalvar()
   ├─> Cria objeto Filme com dados do formulário
   └─> try {
           catalogoService.adicionarItem(filme)  ← Chama Service
       } catch (ValidacaoException e) {
           mostrarErro(e.getMessage())
       }
                    ↓
7. CatalogoService.adicionarItem(filme)
   ├─> validarUsuarioLogado()               ← Verifica sessão
   ├─> validarItem(filme)                   ← Aplica regras de negócio
   ├─> filme.setId(proximoId++)             ← Gera ID único
   └─> SessaoUsuario.getInstancia()
           .getUsuarioLogado()
           .adicionarItem(filme)             ← Adiciona ao catálogo do usuário
                    ↓
8. RETORNA para PrincipalController
   └─> carregarItens()                      ← Atualiza TableView
                    ↓
9. USUÁRIO vê o filme na lista
```

---

### 🎯 Princípios SOLID Aplicados

| Princípio | Implementação no Narrarium |
|-----------|----------------------------|
| **S** - Single Responsibility | Cada classe tem uma única responsabilidade:<br>• `UsuarioService` → apenas lógica de usuários<br>• `CatalogoService` → apenas lógica de catálogo<br>• Controllers → apenas interação com UI |
| **O** - Open/Closed | Classes abertas para extensão, fechadas para modificação:<br>• `ItemCatalogo` (abstrata) pode ser estendida para novos tipos<br>• `Relatorio` (interface) permite novas implementações |
| **L** - Liskov Substitution | Subclasses substituem a classe base:<br>• `Filme`, `Serie`, `Livro` podem ser usados como `ItemCatalogo`<br>• Polimorfismo em `getTipoItem()` e `getProgresso()` |
| **I** - Interface Segregation | Interfaces específicas:<br>• `Relatorio` tem apenas um método: `gerar()`<br>• Implementações não dependem de métodos não utilizados |
| **D** - Dependency Inversion | Depende de abstrações:<br>• Controllers dependem de Services (não de implementações específicas)<br>• `RelatorioFactory` retorna `Relatorio` (interface) |

---

### 🧩 Padrões de Projeto Detalhados

#### 1️⃣ **Singleton - SessaoUsuario**

**Problema:** Precisamos garantir que apenas uma instância de sessão de usuário exista durante toda a execução da aplicação.

**Solução:**
```java
public class SessaoUsuario {
    private static SessaoUsuario instancia; // Instância única
    private Usuario usuarioLogado;
    
    private SessaoUsuario() {} // Construtor privado
    
    public static SessaoUsuario getInstancia() {
        if (instancia == null) {
            instancia = new SessaoUsuario();
        }
        return instancia;
    }
}
```

**Uso:**
```java
// Em qualquer lugar do código:
Usuario user = SessaoUsuario.getInstancia().getUsuarioLogado();
```

**Benefícios:**
- ✅ Estado global acessível de qualquer camada
- ✅ Garante consistência dos dados de sessão
- ✅ Evita múltiplas instâncias conflitantes

---

#### 2️⃣ **Factory Method - RelatorioFactory**

**Problema:** Criar diferentes tipos de relatórios sem acoplar o código cliente às classes concretas.

**Solução:**
```java
public class RelatorioFactory {
    public enum TipoRelatorio {
        POR_TIPO, POR_GENERO, POR_STATUS
    }
    
    public static Relatorio criarRelatorio(TipoRelatorio tipo) {
        return switch (tipo) {
            case POR_TIPO -> new RelatorioPorTipo();
            case POR_GENERO -> new RelatorioPorGenero();
            case POR_STATUS -> new RelatorioPorStatus();
        };
    }
}
```

**Uso:**
```java
// No controller:
Relatorio relatorio = RelatorioFactory.criarRelatorio(TipoRelatorio.POR_GENERO);
String resultado = relatorio.gerar(listaItens);
```

**Benefícios:**
- ✅ Centraliza a criação de objetos
- ✅ Facilita adicionar novos tipos de relatório
- ✅ Código cliente desacoplado das implementações

---

### 🎨 Separação de Responsabilidades por Camada

#### **1. Camada Model (Domínio)**
**Responsabilidade:** Representar as entidades do negócio com seus atributos e comportamentos básicos.

**Características:**
- ✅ Apenas POJOs (Plain Old Java Objects)
- ✅ Getters e Setters para encapsulamento
- ✅ Sem dependências de outras camadas
- ✅ Métodos abstratos para polimorfismo

**Regras:**
- ❌ NÃO contém lógica de negócio complexa
- ❌ NÃO acessa banco de dados ou serviços externos
- ❌ NÃO depende de JavaFX ou outras bibliotecas de UI

---

#### **2. Camada Service (Negócio)**
**Responsabilidade:** Implementar as regras de negócio e orquestrar operações sobre as entidades.

**Características:**
- ✅ Validações de dados
- ✅ Lógica de CRUD
- ✅ Uso de Collections (List, Map)
- ✅ Lança exceções customizadas

**Regras:**
- ❌ NÃO conhece JavaFX (Alert, Stage, etc.)
- ❌ NÃO manipula elementos de UI
- ✅ Pode ser testada unitariamente

---

#### **3. Camada Controller (Apresentação)**
**Responsabilidade:** Intermediar a interação entre a interface gráfica e a camada de negócio.

**Características:**
- ✅ Anotações @FXML
- ✅ Manipula eventos de UI
- ✅ Exibe Alerts e mensagens
- ✅ Navega entre telas
- ✅ Delega lógica para Services

**Regras:**
- ❌ NÃO contém validações de negócio
- ❌ NÃO manipula Collections diretamente
- ✅ Apenas traduz entre UI e Service

---

#### **4. Camada Factory (Padrões)**
**Responsabilidade:** Implementar padrões de projeto para resolver problemas arquiteturais.

**Características:**
- ✅ Singleton para gerenciamento de estado global
- ✅ Factory Method para criação dinâmica de objetos
- ✅ Abstrações (interfaces) para desacoplar código

---

### 🔗 Dependências entre Camadas

```
Controller → Service → Model
    ↓           ↓
  Factory  ←  Exception
```

**Regra de Ouro:** A dependência sempre flui de cima para baixo (Controller → Service → Model). A camada inferior **NUNCA** depende da superior.

---

### 📊 Comparação: Service vs Controller

| Aspecto | Service | Controller |
|---------|---------|------------|
| **Propósito** | Lógica de negócio | Interação com UI |
| **Dependências** | Model, Exception, Factory | Service, JavaFX |
| **Retorno** | Entidades ou Collections | void (atualiza UI) |
| **Exceções** | Lança exceções customizadas | Trata com try-catch |
| **Testabilidade** | Facilmente testável | Difícil testar (UI) |
| **Exemplo** | `adicionarItem(item)` | `handleSalvar()` |

---

## 🎯 Conceitos de POO Aplicados

### 1️⃣ **Encapsulamento**

**Definição:** Ocultar os detalhes internos de uma classe e expor apenas o necessário através de métodos públicos.

**Implementação:**
```java
public class Usuario {
    private Long id;              // Atributos privados
    private String nome;
    private String email;
    private String senha;
    private List<ItemCatalogo> catalogo;
    
    // Getters e Setters públicos (controle de acesso)
    public String getNome() { return nome; }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    
    public List<ItemCatalogo> getCatalogo() {
        return new ArrayList<>(catalogo); // Retorna cópia defensiva
    }
}
```

**Benefícios:**
- ✅ Dados protegidos contra acesso direto
- ✅ Validações podem ser adicionadas nos setters
- ✅ Flexibilidade para mudar implementação interna

---

### 2️⃣ **Herança**

**Definição:** Mecanismo que permite criar classes especializadas a partir de classes mais genéricas.

**Implementação:**
```java
// Classe abstrata base (superclasse)
public abstract class ItemCatalogo {
    protected String titulo;
    protected String genero;
    protected Integer anoLancamento;
    protected Double avaliacao;
    protected String status;
    protected LocalDate dataAdicao;
    
    // Métodos abstratos (contrato para subclasses)
    public abstract String getTipoItem();
    public abstract String getProgresso();
    
    // Método concreto compartilhado
    public String getInfo() {
        return titulo + " (" + anoLancamento + ")";
    }
}

// Subclasse especializada
public class Filme extends ItemCatalogo {
    private Integer duracao; // Atributo específico de Filme
    
    @Override
    public String getTipoItem() {
        return "Filme";
    }
    
    @Override
    public String getProgresso() {
        return status; // "Assistido" ou "Não Assistido"
    }
}

// Outra subclasse com comportamento diferente
public class Serie extends ItemCatalogo {
    private Integer totalEpisodios;
    private Integer episodiosAssistidos;
    
    @Override
    public String getTipoItem() {
        return "Série";
    }
    
    @Override
    public String getProgresso() {
        return episodiosAssistidos + "/" + totalEpisodios + " episódios";
    }
}

// E mais uma subclasse
public class Livro extends ItemCatalogo {
    private Integer totalPaginas;
    private Integer paginasLidas;
    private String autor;
    
    @Override
    public String getTipoItem() {
        return "Livro";
    }
    
    @Override
    public String getProgresso() {
        return paginasLidas + "/" + totalPaginas + " páginas";
    }
}
```

**Hierarquia de Classes:**
```
       ItemCatalogo (abstrata)
              │
      ┌───────┼───────┐
      │       │       │
   Filme   Serie   Livro
```

**Benefícios:**
- ✅ Reuso de código (atributos e métodos comuns em `ItemCatalogo`)
- ✅ Especialização (cada subclasse adiciona comportamentos específicos)
- ✅ Organização lógica do código

---

### 3️⃣ **Polimorfismo**

**Definição:** Capacidade de objetos de classes diferentes responderem de forma diferente à mesma mensagem (método).

**Implementação:**

```java
// No service, trabalhamos com a classe base:
public class CatalogoService {
    public void adicionarItem(ItemCatalogo item) {
        // item pode ser Filme, Serie ou Livro
        validarItem(item);
        
        // Polimorfismo em ação:
        String tipo = item.getTipoItem();     // Chama método sobrescrito
        String progresso = item.getProgresso(); // Comportamento diferente por tipo
        
        // Adiciona ao catálogo do usuário
        Usuario usuario = SessaoUsuario.getInstancia().getUsuarioLogado();
        usuario.adicionarItem(item);
    }
    
    public List<ItemCatalogo> listarTodos() {
        // Lista pode conter mix de Filmes, Séries e Livros
        Usuario usuario = SessaoUsuario.getInstancia().getUsuarioLogado();
        return usuario.getCatalogo(); // Retorna List<ItemCatalogo>
    }
}
```

**Uso no Controller:**
```java
// Popula TableView com diferentes tipos polimórficos
public void carregarItens() {
    List<ItemCatalogo> itens = catalogoService.listarTodos();
    
    for (ItemCatalogo item : itens) {
        System.out.println(item.getTitulo());      // Comum a todos
        System.out.println(item.getTipoItem());    // Polimórfico
        System.out.println(item.getProgresso());   // Polimórfico
        
        // Cada tipo retorna valor diferente:
        // Filme   → "Filme" e "Completo"
        // Serie   → "Série" e "5/10 episódios"
        // Livro   → "Livro" e "150/300 páginas"
    }
    
    tblItens.setItems(FXCollections.observableArrayList(itens));
}
```

**Polimorfismo de Sobrecarga (Overloading):**
```java
// Na classe Usuario:
public void adicionarItem(ItemCatalogo item) {
    catalogo.add(item);
}

// Poderia ter outra versão:
public void adicionarItem(String titulo, String genero, int ano) {
    // Cria e adiciona item
}
```

**Benefícios:**
- ✅ Código genérico que funciona com múltiplos tipos
- ✅ Fácil extensão (adicionar novo tipo sem mudar código existente)
- ✅ Flexibilidade e manutenibilidade

---

### 4️⃣ **Abstração**

**Definição:** Ocultar detalhes de implementação e expor apenas funcionalidades essenciais através de interfaces ou classes abstratas.

**Implementação com Interface:**
```java
// Interface define o contrato (ABSTRAÇÃO)
public interface Relatorio {
    String gerar(List<ItemCatalogo> itens);
}

// Implementação concreta 1
public class RelatorioPorTipo implements Relatorio {
    @Override
    public String gerar(List<ItemCatalogo> itens) {
        Map<String, Long> contagem = itens.stream()
            .collect(Collectors.groupingBy(
                ItemCatalogo::getTipoItem, 
                Collectors.counting()
            ));
        
        StringBuilder sb = new StringBuilder("RELATÓRIO POR TIPO\n");
        sb.append("Filmes: ").append(contagem.getOrDefault("Filme", 0L)).append("\n");
        sb.append("Séries: ").append(contagem.getOrDefault("Série", 0L)).append("\n");
        sb.append("Livros: ").append(contagem.getOrDefault("Livro", 0L)).append("\n");
        return sb.toString();
    }
}

// Implementação concreta 2
public class RelatorioPorGenero implements Relatorio {
    @Override
    public String gerar(List<ItemCatalogo> itens) {
        Map<String, Long> contagem = itens.stream()
            .collect(Collectors.groupingBy(
                ItemCatalogo::getGenero, 
                Collectors.counting()
            ));
        
        StringBuilder sb = new StringBuilder("RELATÓRIO POR GÊNERO\n");
        contagem.forEach((genero, qtd) -> 
            sb.append(genero).append(": ").append(qtd).append("\n")
        );
        return sb.toString();
    }
}

// Implementação concreta 3
public class RelatorioPorStatus implements Relatorio {
    @Override
    public String gerar(List<ItemCatalogo> itens) {
        Map<String, Long> contagem = itens.stream()
            .collect(Collectors.groupingBy(
                ItemCatalogo::getStatus, 
                Collectors.counting()
            ));
        
        StringBuilder sb = new StringBuilder("RELATÓRIO POR STATUS\n");
        sb.append("Planejado: ").append(contagem.getOrDefault("Planejado", 0L)).append("\n");
        sb.append("Assistindo: ").append(contagem.getOrDefault("Assistindo", 0L)).append("\n");
        sb.append("Completo: ").append(contagem.getOrDefault("Completo", 0L)).append("\n");
        sb.append("Abandonado: ").append(contagem.getOrDefault("Abandonado", 0L)).append("\n");
        return sb.toString();
    }
}
```

**Uso com Factory Method:**
```java
// Controller não precisa conhecer implementações concretas:
public void handleGerarRelatorio() {
    String tipoSelecionado = cmbTipoRelatorio.getValue();
    
    // Factory abstrai a criação
    Relatorio relatorio = RelatorioFactory.criarRelatorio(tipoSelecionado);
    
    // Trabalha apenas com a abstração (interface)
    List<ItemCatalogo> itens = catalogoService.listarTodos();
    String resultado = relatorio.gerar(itens);
    
    mostrarRelatorio(resultado);
}
```

**Implementação com Classe Abstrata:**
```java
public abstract class ItemCatalogo {
    // Atributos concretos (implementação compartilhada)
    protected String titulo;
    protected String genero;
    
    // Métodos abstratos (contrato para subclasses)
    public abstract String getTipoItem();
    public abstract String getProgresso();
    
    // Método concreto (implementação compartilhada)
    public String getInfo() {
        return titulo + " - " + genero;
    }
}
```

**Diferença Interface vs Classe Abstrata:**

| Aspecto | Interface | Classe Abstrata |
|---------|-----------|-----------------|
| Herança Múltipla | ✅ Sim | ❌ Não (apenas uma) |
| Atributos | ❌ Só constantes | ✅ Pode ter atributos |
| Métodos Concretos | ✅ Desde Java 8 (default) | ✅ Sim |
| Construtor | ❌ Não | ✅ Sim |
| Uso no Narrarium | `Relatorio` | `ItemCatalogo` |

**Benefícios:**
- ✅ Desacoplamento (código depende de abstrações, não de implementações)
- ✅ Facilita testes (pode criar mocks)
- ✅ Extensível (adicionar novas implementações sem quebrar código existente)

---

### 📊 Resumo Comparativo dos 4 Pilares

| Pilar | O que é? | Onde aplicamos? | Benefício Principal |
|-------|----------|-----------------|---------------------|
| **Encapsulamento** | Ocultar dados internos | Todos os atributos são `private` com getters/setters | Segurança e controle |
| **Herança** | Reaproveitar código | `Filme`, `Serie`, `Livro` estendem `ItemCatalogo` | Reuso de código |
| **Polimorfismo** | Comportamentos diferentes para mesma mensagem | `getTipoItem()`, `getProgresso()` | Flexibilidade |
| **Abstração** | Ocultar complexidade | Interface `Relatorio`, classe abstrata `ItemCatalogo` | Desacoplamento |

---

### 🔄 Interação entre os 4 Pilares

```java
// EXEMPLO COMPLETO: Como os 4 pilares trabalham juntos

// 1. ABSTRAÇÃO: Define o contrato
public abstract class ItemCatalogo {
    // 2. ENCAPSULAMENTO: Atributos privados
    private String titulo;
    private String genero;
    
    // 2. ENCAPSULAMENTO: Getters e setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String t) { this.titulo = t; }
    
    // 3. POLIMORFISMO: Método abstrato (cada filho implementa diferente)
    public abstract String getProgresso();
}

// 3. HERANÇA: Filme herda de ItemCatalogo
public class Filme extends ItemCatalogo {
    private Integer duracao;
    
    // 3. POLIMORFISMO: Implementação específica
    @Override
    public String getProgresso() {
        return getStatus(); // Filme usa apenas o status
    }
}

// 3. HERANÇA: Serie herda de ItemCatalogo
public class Serie extends ItemCatalogo {
    private Integer episodiosAssistidos;
    private Integer totalEpisodios;
    
    // 3. POLIMORFISMO: Implementação específica
    @Override
    public String getProgresso() {
        return episodiosAssistidos + "/" + totalEpisodios; // Série usa fração
    }
}

// USO: Todos os pilares em ação
public void exemplo() {
    // 1. ABSTRAÇÃO: Lista de tipo abstrato
    List<ItemCatalogo> itens = new ArrayList<>();
    
    // 3. HERANÇA: Subclasses
    itens.add(new Filme());
    itens.add(new Serie());
    
    // 3. POLIMORFISMO: Mesmo método, comportamentos diferentes
    for (ItemCatalogo item : itens) {
        System.out.println(item.getProgresso());
        // Filme imprime: "Completo"
        // Serie imprime: "5/10"
    }
}
```

---

## 🎨 Padrões de Projeto Implementados

### 🏭 **Factory Method Pattern**

#### 📖 Definição
O **Factory Method** é um padrão de criação que fornece uma interface para criar objetos em uma superclasse, mas permite que as subclasses alterem o tipo de objetos que serão criados. Ele delega a responsabilidade de instanciação para métodos especializados.

#### 🎯 Problema Resolvido
No Narrarium, precisávamos gerar diferentes tipos de relatórios (por tipo, por gênero, por status) sem que o código cliente (Controller) precisasse conhecer as classes concretas de cada relatório.

#### ✨ Implementação Completa

**1. Interface (Abstração):**
```java
public interface Relatorio {
    /**
     * Gera o relatório com base nos itens fornecidos.
     * @param itens Lista de itens do catálogo
     * @return String formatada com o relatório
     */
    String gerar(List<ItemCatalogo> itens);
}
```

**2. Implementações Concretas:**

```java
// Relatório que agrupa por tipo de mídia
public class RelatorioPorTipo implements Relatorio {
    @Override
    public String gerar(List<ItemCatalogo> itens) {
        Map<String, Long> contagem = itens.stream()
            .collect(Collectors.groupingBy(
                ItemCatalogo::getTipoItem, 
                Collectors.counting()
            ));
        
        StringBuilder sb = new StringBuilder("═══════════════════════════\n");
        sb.append("   RELATÓRIO POR TIPO\n");
        sb.append("═══════════════════════════\n\n");
        sb.append("📽️  Filmes: ").append(contagem.getOrDefault("Filme", 0L)).append("\n");
        sb.append("📺  Séries: ").append(contagem.getOrDefault("Série", 0L)).append("\n");
        sb.append("📚  Livros: ").append(contagem.getOrDefault("Livro", 0L)).append("\n");
        sb.append("\nTotal de itens: ").append(itens.size());
        
        return sb.toString();
    }
}

// Relatório que agrupa por gênero
public class RelatorioPorGenero implements Relatorio {
    @Override
    public String gerar(List<ItemCatalogo> itens) {
        Map<String, Long> contagem = itens.stream()
            .collect(Collectors.groupingBy(
                ItemCatalogo::getGenero, 
                Collectors.counting()
            ));
        
        StringBuilder sb = new StringBuilder("═══════════════════════════\n");
        sb.append("   RELATÓRIO POR GÊNERO\n");
        sb.append("═══════════════════════════\n\n");
        
        contagem.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .forEach(entry -> 
                sb.append("🎭 ").append(entry.getKey())
                  .append(": ").append(entry.getValue()).append("\n")
            );
        
        return sb.toString();
    }
}

// Relatório que agrupa por status de acompanhamento
public class RelatorioPorStatus implements Relatorio {
    @Override
    public String gerar(List<ItemCatalogo> itens) {
        Map<String, Long> contagem = itens.stream()
            .collect(Collectors.groupingBy(
                ItemCatalogo::getStatus, 
                Collectors.counting()
            ));
        
        StringBuilder sb = new StringBuilder("═══════════════════════════\n");
        sb.append("   RELATÓRIO POR STATUS\n");
        sb.append("═══════════════════════════\n\n");
        sb.append("📅 Planejado: ").append(contagem.getOrDefault("Planejado", 0L)).append("\n");
        sb.append("▶️  Assistindo: ").append(contagem.getOrDefault("Assistindo", 0L)).append("\n");
        sb.append("✅ Completo: ").append(contagem.getOrDefault("Completo", 0L)).append("\n");
        sb.append("❌ Abandonado: ").append(contagem.getOrDefault("Abandonado", 0L)).append("\n");
        
        return sb.toString();
    }
}
```

**3. Factory (Criadora):**

```java
public class RelatorioFactory {
    
    // Enum para tipos disponíveis
    public enum TipoRelatorio {
        POR_TIPO("Por Tipo de Mídia"),
        POR_GENERO("Por Gênero"),
        POR_STATUS("Por Status");
        
        private final String descricao;
        
        TipoRelatorio(String descricao) {
            this.descricao = descricao;
        }
        
        public String getDescricao() {
            return descricao;
        }
    }
    
    /**
     * FACTORY METHOD: Decide qual implementação criar.
     * @param tipo Tipo de relatório desejado
     * @return Instância do relatório apropriado
     */
    public static Relatorio criarRelatorio(TipoRelatorio tipo) {
        return switch (tipo) {
            case POR_TIPO -> new RelatorioPorTipo();
            case POR_GENERO -> new RelatorioPorGenero();
            case POR_STATUS -> new RelatorioPorStatus();
        };
    }
    
    /**
     * Sobrecarga para aceitar String.
     */
    public static Relatorio criarRelatorio(String tipoString) {
        try {
            TipoRelatorio tipo = TipoRelatorio.valueOf(tipoString.toUpperCase());
            return criarRelatorio(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de relatório inválido: " + tipoString);
        }
    }
}
```

**4. Uso no Controller (Cliente):**

```java
public class PrincipalController {
    @FXML
    private ComboBox<String> cmbTipoRelatorio;
    
    @FXML
    private TextArea txtRelatorio;
    
    private CatalogoService catalogoService;
    
    @FXML
    public void initialize() {
        // Popula ComboBox com tipos de relatório
        cmbTipoRelatorio.setItems(FXCollections.observableArrayList(
            "POR_TIPO", "POR_GENERO", "POR_STATUS"
        ));
    }
    
    @FXML
    public void handleGerarRelatorio() {
        String tipoSelecionado = cmbTipoRelatorio.getValue();
        
        if (tipoSelecionado == null) {
            mostrarAviso("Selecione um tipo de relatório");
            return;
        }
        
        try {
            // Factory Method em ação: criação delegada
            Relatorio relatorio = RelatorioFactory.criarRelatorio(tipoSelecionado);
            
            // Obtém dados
            List<ItemCatalogo> itens = catalogoService.listarTodos();
            
            // Gera relatório (polimorfismo)
            String resultado = relatorio.gerar(itens);
            
            // Exibe na interface
            txtRelatorio.setText(resultado);
            
        } catch (Exception e) {
            mostrarErro("Erro ao gerar relatório: " + e.getMessage());
        }
    }
}
```

#### ✅ Vantagens do Factory Method

| Vantagem | Descrição | Exemplo no Narrarium |
|----------|-----------|----------------------|
| **Desacoplamento** | Cliente não conhece classes concretas | `PrincipalController` não importa `RelatorioPorTipo` |
| **Extensibilidade** | Adicionar novos tipos sem modificar código existente | Criar `RelatorioPorAvaliacao` sem alterar Controller |
| **Single Responsibility** | Criação isolada em um único lugar | Toda lógica de criação está em `RelatorioFactory` |
| **Testabilidade** | Facilita criar mocks e testes | Pode injetar implementações fake nos testes |

#### 🔄 Diagrama de Sequência

```
Controller                Factory               Interface          Implementação
    |                        |                      |                    |
    |  criarRelatorio()      |                      |                    |
    |----------------------->|                      |                    |
    |                        |                      |                    |
    |                        |  new RelatorioPorTipo()                   |
    |                        |----------------------------------------------->|
    |                        |                      |                    |
    |                        |   retorna Relatorio  |                    |
    |                        |<-----------------------------------------------|
    |                        |                      |                    |
    |  retorna Relatorio     |                      |                    |
    |<-----------------------|                      |                    |
    |                        |                      |                    |
    |  gerar(itens)          |                      |                    |
    |------------------------------------------------>|                    |
    |                        |                      |   gerar()          |
    |                        |                      |------------------->|
    |                        |                      |   String           |
    |                        |                      |<-------------------|
    |  String                |                      |                    |
    |<------------------------------------------------|                    |
```

#### 🆚 Comparação: Com vs Sem Factory Method

**Sem Factory Method (código acoplado):**
```java
// Controller precisa conhecer todas as implementações
public void handleGerarRelatorio() {
    String tipo = cmbTipo.getValue();
    
    Relatorio relatorio;
    
    if (tipo.equals("POR_TIPO")) {
        relatorio = new RelatorioPorTipo(); // Acoplamento forte
    } else if (tipo.equals("POR_GENERO")) {
        relatorio = new RelatorioPorGenero(); // Acoplamento forte
    } else if (tipo.equals("POR_STATUS")) {
        relatorio = new RelatorioPorStatus(); // Acoplamento forte
    } else {
        mostrarErro("Tipo inválido");
        return;
    }
    
    String resultado = relatorio.gerar(itens);
    // ...
}
```

**Com Factory Method (desacoplado):**
```java
// Controller delega a criação para a Factory
public void handleGerarRelatorio() {
    String tipo = cmbTipo.getValue();
    
    // Factory decide qual implementação criar
    Relatorio relatorio = RelatorioFactory.criarRelatorio(tipo);
    
    String resultado = relatorio.gerar(itens);
    // ...
}
```

---

### 👤 **Singleton Pattern**

#### 📖 Definição
O **Singleton** é um padrão de criação que garante que uma classe tenha apenas uma única instância durante toda a execução do programa, fornecendo um ponto global de acesso a ela.

#### 🎯 Problema Resolvido
No Narrarium, precisávamos de um mecanismo para gerenciar a sessão do usuário logado que fosse acessível de qualquer parte do código (Controllers, Services) sem duplicação de estado.

#### ✨ Implementação Completa

```java
/**
 * Padrão Singleton para gerenciar a sessão do usuário.
 * Garante que apenas UMA instância exista durante toda a execução.
 */
public class SessaoUsuario {
    
    // ─────────────────────────────────────────────────────────
    // ATRIBUTOS
    // ─────────────────────────────────────────────────────────
    
    /**
     * Instância única da classe (inicialmente null).
     * É static para pertencer à classe, não a objetos individuais.
     */
    private static SessaoUsuario instancia;
    
    /**
     * Usuário atualmente autenticado no sistema.
     */
    private Usuario usuarioLogado;
    
    /**
     * Item sendo editado (usado para passar dados entre telas).
     */
    private ItemCatalogo itemEmEdicao;
    
    // ─────────────────────────────────────────────────────────
    // CONSTRUTOR PRIVADO (chave do Singleton)
    // ─────────────────────────────────────────────────────────
    
    /**
     * Construtor PRIVADO impede a criação de instâncias fora da classe.
     * Ninguém pode fazer: new SessaoUsuario()
     */
    private SessaoUsuario() {
        // Inicialização vazia
    }
    
    // ─────────────────────────────────────────────────────────
    // FACTORY METHOD (ponto de acesso global)
    // ─────────────────────────────────────────────────────────
    
    /**
     * Obtém a instância única da classe.
     * Se não existir, cria. Se existir, retorna a mesma.
     * 
     * @return A única instância de SessaoUsuario
     */
    public static SessaoUsuario getInstancia() {
        if (instancia == null) {
            instancia = new SessaoUsuario();
        }
        return instancia;
    }
    
    // ─────────────────────────────────────────────────────────
    // MÉTODOS DE NEGÓCIO
    // ─────────────────────────────────────────────────────────
    
    /**
     * Define o usuário logado.
     */
    public void setUsuarioLogado(Usuario usuario) {
        this.usuarioLogado = usuario;
    }
    
    /**
     * Retorna o usuário logado.
     */
    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }
    
    /**
     * Verifica se há um usuário autenticado.
     */
    public boolean isUsuarioLogado() {
        return usuarioLogado != null;
    }
    
    /**
     * Define o item que está sendo editado.
     */
    public void setItemEmEdicao(ItemCatalogo item) {
        this.itemEmEdicao = item;
    }
    
    /**
     * Retorna o item em edição.
     */
    public ItemCatalogo getItemEmEdicao() {
        return itemEmEdicao;
    }
    
    /**
     * Limpa todos os dados da sessão (usado no logout).
     */
    public void limparSessao() {
        this.usuarioLogado = null;
        this.itemEmEdicao = null;
    }
    
    @Override
    public String toString() {
        return "SessaoUsuario{" +
                "usuarioLogado=" + (usuarioLogado != null ? usuarioLogado.getNome() : "Nenhum") +
                ", itemEmEdicao=" + (itemEmEdicao != null ? itemEmEdicao.getTitulo() : "Nenhum") +
                '}';
    }
}
```

#### 🔧 Uso em Diferentes Camadas

**1. No LoginController (autenticação):**
```java
@FXML
public void handleLogin() {
    String email = txtEmail.getText();
    String senha = txtSenha.getText();
    
    try {
        // Service faz autenticação
        Usuario usuario = usuarioService.autenticar(email, senha);
        
        // Armazena na sessão Singleton
        SessaoUsuario.getInstancia().setUsuarioLogado(usuario);
        
        // Redireciona para tela principal
        abrirTelaPrincipal();
        
    } catch (AutenticacaoException e) {
        mostrarErro(e.getMessage());
    }
}
```

**2. No CatalogoService (validação de permissões):**
```java
public ItemCatalogo adicionarItem(ItemCatalogo item) throws RegraNegocioException {
    // Verifica se há usuário logado
    validarUsuarioLogado();
    
    // Obtém o usuário da sessão Singleton
    Usuario usuario = SessaoUsuario.getInstancia().getUsuarioLogado();
    
    // Adiciona item ao catálogo do usuário
    item.setId(proximoId++);
    usuario.adicionarItem(item);
    
    return item;
}

private void validarUsuarioLogado() throws RegraNegocioException {
    if (!SessaoUsuario.getInstancia().isUsuarioLogado()) {
        throw new RegraNegocioException("Usuário não autenticado.");
    }
}
```

**3. No PrincipalController (exibição de dados):**
```java
@FXML
public void initialize() {
    // Obtém usuário da sessão
    Usuario usuario = SessaoUsuario.getInstancia().getUsuarioLogado();
    
    // Exibe nome no label
    lblBoasVindas.setText("Bem-vindo(a), " + usuario.getNome() + "!");
    
    // Carrega itens do usuário
    carregarItens();
}
```

**4. No EditarItemController (transferência de dados):**
```java
// PrincipalController passa o item via sessão
@FXML
public void handleEditar() {
    ItemCatalogo item = tblItens.getSelectionModel().getSelectedItem();
    
    // Armazena temporariamente na sessão
    SessaoUsuario.getInstancia().setItemEmEdicao(item);
    
    // Abre tela de edição
    abrirTelaEdicao();
}

// EditarItemController recupera o item da sessão
@FXML
public void initialize() {
    // Recupera item da sessão Singleton
    ItemCatalogo item = SessaoUsuario.getInstancia().getItemEmEdicao();
    
    // Preenche campos do formulário
    txtTitulo.setText(item.getTitulo());
    txtGenero.setText(item.getGenero());
    // ...
}
```

#### ✅ Vantagens do Singleton

| Vantagem | Descrição | Exemplo no Narrarium |
|----------|-----------|----------------------|
| **Instância Única** | Garante estado consistente | Apenas um usuário logado por vez |
| **Acesso Global** | Disponível de qualquer lugar | Qualquer classe pode acessar a sessão |
| **Lazy Initialization** | Cria apenas quando necessário | Instância criada no primeiro `getInstancia()` |
| **Economia de Memória** | Evita múltiplas instâncias | Uma única instância durante toda execução |

#### ⚠️ Cuidados com Singleton

```java
// ❌ ERRADO: Criar múltiplas instâncias diretamente (não é possível)
// SessaoUsuario sessao = new SessaoUsuario(); // ERRO: construtor privado

// ✅ CORRETO: Sempre usar getInstancia()
SessaoUsuario sessao = SessaoUsuario.getInstancia();
Usuario user = sessao.getUsuarioLogado();

// ✅ Todas as chamadas retornam a MESMA instância
SessaoUsuario s1 = SessaoUsuario.getInstancia();
SessaoUsuario s2 = SessaoUsuario.getInstancia();
System.out.println(s1 == s2); // true (mesma referência)
```

#### 🔄 Diagrama de Classe UML

```
┌─────────────────────────────────┐
│      SessaoUsuario              │
├─────────────────────────────────┤
│ - instancia: SessaoUsuario      │ (static)
│ - usuarioLogado: Usuario        │
│ - itemEmEdicao: ItemCatalogo    │
├─────────────────────────────────┤
│ - SessaoUsuario()               │ (private)
│ + getInstancia(): SessaoUsuario │ (static)
│ + setUsuarioLogado(Usuario)     │
│ + getUsuarioLogado(): Usuario   │
│ + isUsuarioLogado(): boolean    │
│ + limparSessao()                │
└─────────────────────────────────┘
```

#### 🆚 Comparação: Com vs Sem Singleton

**Sem Singleton:**
```java
// ❌ Cada classe teria sua própria referência ao usuário
public class CatalogoService {
    private Usuario usuarioAtual; // Duplicação de estado
    
    public void setUsuario(Usuario u) { this.usuarioAtual = u; }
}

public class PrincipalController {
    private Usuario usuarioAtual; // Duplicação de estado
    
    public void setUsuario(Usuario u) { this.usuarioAtual = u; }
}

// Problema: Manter sincronizados é difícil
```

**Com Singleton:**
```java
// ✅ Estado centralizado e consistente
public class CatalogoService {
    public void adicionarItem(ItemCatalogo item) {
        Usuario user = SessaoUsuario.getInstancia().getUsuarioLogado();
        // ...
    }
}

public class PrincipalController {
    public void initialize() {
        Usuario user = SessaoUsuario.getInstancia().getUsuarioLogado();
        // ...
    }
}

// Vantagem: Sempre acessam o mesmo estado
```

---

## ⚠️ Tratamento de Exceções

### 🔧 Hierarquia de Exceções Customizadas

```java
RegraNegocioException (base)
    ├── ValidacaoException
    ├── AutenticacaoException
    └── UsuarioNaoEncontradoException
```

### 📝 Exemplos de Uso

```java
// Service lança exceções específicas
public void cadastrarUsuario(Usuario usuario) throws ValidacaoException {
    validarDadosCadastro(usuario);
    // lógica de cadastro...
}

// Controller trata com try-catch
try {
    usuarioService.cadastrarUsuario(usuario);
    mostrarSucesso("Usuário cadastrado!");
} catch (ValidacaoException e) {
    mostrarErro(e.getMessage());
}
```

---

## 🧪 Testes Automatizados

### 📊 Cobertura de Testes

Total: **26 testes unitários** com JUnit 5

#### **UsuarioServiceTest** (12 testes)
```
✅ testCadastrarUsuarioComSucesso()
✅ testCadastrarUsuarioNomeVazio()
✅ testCadastrarUsuarioNomeCurto()
✅ testCadastrarUsuarioEmailInvalido()
✅ testCadastrarUsuarioSenhaCurta()
✅ testAutenticarComSucesso()
✅ testAutenticarSenhaIncorreta()
✅ testAutenticarUsuarioNaoCadastrado()
✅ testCadastrarEmailDuplicado()
✅ testBuscarPorEmail()
✅ testExisteEmail()
✅ testListarTodosUsuarios()
```

#### **CatalogoServiceTest** (14 testes)
```
✅ testAdicionarFilme()
✅ testAdicionarSerie()
✅ testAdicionarLivro()
✅ testAdicionarItemTituloVazio()
✅ testAdicionarItemAnoInvalido()
✅ testAdicionarItemAvaliacaoInvalida()
✅ testListarTodosItens()
✅ testBuscarPorTitulo()
✅ testFiltrarPorTipo()
✅ testFiltrarPorStatus()
✅ testRemoverItem()
✅ testUsuarioNaoLogado()
✅ testCalcularEstatisticas()
✅ testValidarCamposObrigatorios()
```

### 🚀 Executar Testes

```bash
mvn test
```

---

## 🚀 Como Executar

### 📋 Pré-requisitos

- **Java 21+** (testado com JDK 24)
- **Maven 3.6+**
- **JavaFX 22.0.2** (gerenciado pelo Maven)

### 💻 Instalação e Execução

1. **Clone o repositório**
```bash
git clone https://github.com/colavitepedro/VTP-LPR2.git
cd GabrielNossa_PedroColavite_ProjetoFinal
```

2. **Compile o projeto**
```bash
mvn clean compile
```

3. **Execute a aplicação**
```bash
mvn javafx:run
```

4. **Execute os testes**
```bash
mvn test
```

### 🔑 Credenciais de Teste

Para facilitar os testes, utilize:
- **Email:** `admin@narrarium.com`
- **Senha:** `admin123`

> Ou crie uma nova conta através da tela de cadastro

---

## 📦 Tecnologias Utilizadas

| Tecnologia | Versão | Descrição | Papel no Projeto |
|------------|--------|-----------|------------------|
| **Java** | 24 | Linguagem de programação | Base de todo o sistema, POO |
| **JavaFX** | 22.0.2 | Framework para interface gráfica | Controllers, Views (FXML), Componentes UI |
| **Maven** | 3.6+ | Gerenciamento de dependências | Build, compilação, testes |
| **JUnit** | 5.10.2 | Framework para testes unitários | Testes da camada Service |
| **FXML** | - | Markup para interfaces JavaFX | Definição declarativa de telas |
| **CSS** | - | Estilização da interface | Design visual customizado |

---

### 📚 Dependências Maven Detalhadas

```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.source>24</maven.compiler.source>
    <maven.compiler.target>24</maven.compiler.target>
    <javafx.version>22.0.2</javafx.version>
    <junit.version>5.10.2</junit.version>
</properties>

<dependencies>
    <!-- ═══════════════════════════════════════════════════════ -->
    <!-- JAVAFX: Framework de Interface Gráfica                  -->
    <!-- ═══════════════════════════════════════════════════════ -->
    
    <!-- JavaFX Controls: Componentes de UI (Button, TextField, TableView, etc.) -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>${javafx.version}</version>
    </dependency>
    
    <!-- JavaFX FXML: Carregamento de arquivos FXML -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>${javafx.version}</version>
    </dependency>
    
    <!-- JavaFX Graphics: Renderização gráfica -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-graphics</artifactId>
        <version>${javafx.version}</version>
    </dependency>
    
    <!-- ═══════════════════════════════════════════════════════ -->
    <!-- JUNIT 5: Testes Automatizados                           -->
    <!-- ═══════════════════════════════════════════════════════ -->
    
    <!-- JUnit Jupiter API: Anotações e asserções para testes -->
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-api</artifactId>
        <version>${junit.version}</version>
        <scope>test</scope>
    </dependency>
    
    <!-- JUnit Jupiter Engine: Motor de execução dos testes -->
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter-engine</artifactId>
        <version>${junit.version}</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

### 🔧 Plugins Maven

```xml
<build>
    <plugins>
        <!-- ══════════════════════════════════════════════════ -->
        <!-- Maven Compiler Plugin: Compilação do código Java  -->
        <!-- ══════════════════════════════════════════════════ -->
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <version>3.12.1</version>
            <configuration>
                <source>24</source>
                <target>24</target>
            </configuration>
        </plugin>
        
        <!-- ══════════════════════════════════════════════════ -->
        <!-- Maven Surefire Plugin: Execução de testes         -->
        <!-- ══════════════════════════════════════════════════ -->
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-surefire-plugin</artifactId>
            <version>3.2.5</version>
        </plugin>
        
        <!-- ══════════════════════════════════════════════════ -->
        <!-- JavaFX Maven Plugin: Execução da aplicação JavaFX -->
        <!-- ══════════════════════════════════════════════════ -->
        <plugin>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-maven-plugin</artifactId>
            <version>0.0.8</version>
            <configuration>
                <mainClass>com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App</mainClass>
            </configuration>
        </plugin>
    </plugins>
</build>
```

---

### 🎯 Recursos Java Modernos Utilizados

| Recurso | Versão Java | Uso no Projeto |
|---------|-------------|----------------|
| **Switch Expressions** | 14+ | `RelatorioFactory.criarRelatorio()` |
| **Text Blocks** | 15+ | Strings multilinha em exceções e relatórios |
| **Records** | 16+ | Não utilizado (optamos por classes tradicionais) |
| **Pattern Matching** | 16+ | Validações em Services |
| **Modules (JPMS)** | 9+ | `module-info.java` para encapsulamento |
| **Streams API** | 8+ | Filtros e agregações em Collections |
| **Lambdas** | 8+ | Manipulação de eventos JavaFX |

**Exemplo de Switch Expression:**
```java
public static Relatorio criarRelatorio(TipoRelatorio tipo) {
    return switch (tipo) {  // Switch moderno retorna valor
        case POR_TIPO -> new RelatorioPorTipo();
        case POR_GENERO -> new RelatorioPorGenero();
        case POR_STATUS -> new RelatorioPorStatus();
    };
}
```

**Exemplo de Streams API:**
```java
public List<ItemCatalogo> filtrarPorTipo(String tipo) {
    return listarTodos().stream()
        .filter(item -> item.getTipoItem().equalsIgnoreCase(tipo))
        .collect(Collectors.toList());
}
```

---

## 🎓 Requisitos Acadêmicos Atendidos

### ✅ Categoria 1: Fundamentos de Java e POO

| Requisito | Implementação | Localização |
|-----------|---------------|-------------|
| **Classes com Encapsulamento** | Todos os atributos privados com getters/setters | `model/Usuario.java`, `model/ItemCatalogo.java` |
| **Collections (List)** | Lista de itens do catálogo | `Usuario.catalogo` (List<ItemCatalogo>) |
| **Collections (Map)** | Armazenamento de usuários por email | `UsuarioService.usuarios` (Map<String, Usuario>) |
| **Herança** | Classe abstrata base com 3 subclasses | `ItemCatalogo` → `Filme`, `Serie`, `Livro` |
| **Polimorfismo** | Métodos abstratos sobrescritos | `getTipoItem()`, `getProgresso()` |
| **Interface** | Contrato para relatórios | `Relatorio` interface |
| **Enums** | Tipos de relatório | `RelatorioFactory.TipoRelatorio` |
| **Streams API** | Filtros e agregações | `CatalogoService.filtrar*()` |

---

### ✅ Categoria 2: Interface Gráfica JavaFX

| Requisito | Implementação | Localização |
|-----------|---------------|-------------|
| **Múltiplas Telas FXML** | 7 telas diferentes | `resources/*.fxml` |
| **Controllers com @FXML** | 7 controllers dedicados | `controller/*.java` |
| **Navegação entre Telas** | Troca de cenas com FXMLLoader | Todos os controllers |
| **TableView** | Lista de itens do catálogo | `telaPrincipal.fxml` + `PrincipalController` |
| **ComboBox** | Filtros por tipo e status | `telaPrincipal.fxml` |
| **TextField e TextArea** | Formulários de cadastro/edição | Todas as telas de adicionar/editar |
| **Button com Eventos** | Ações de CRUD | `@FXML handleAdicionar()`, `handleEditar()`, etc. |
| **Alert** | Feedback visual (sucesso/erro) | `mostrarSucesso()`, `mostrarErro()` |
| **CSS Personalizado** | Estilização customizada | `styles.css` |
| **Imagens** | Logo da aplicação | `Narrarium.png` |

---

### ✅ Categoria 3: Arquitetura e Padrões de Projeto

| Requisito | Implementação | Localização |
|-----------|---------------|-------------|
| **Separação em Camadas** | Model, Service, Controller | Estrutura de pacotes |
| **Singleton** | Gerenciamento de sessão de usuário | `factory/SessaoUsuario.java` |
| **Factory Method** | Criação dinâmica de relatórios | `factory/RelatorioFactory.java` |
| **Controllers Delegam para Services** | Lógica de negócio isolada | Todos os controllers chamam services |
| **Princípios SOLID** | SRP, OCP, LSP, ISP, DIP aplicados | Arquitetura geral |

---

### ✅ Categoria 4: Tratamento de Erros e Testes

| Requisito | Implementação | Localização |
|-----------|---------------|-------------|
| **Try-Catch nos Controllers** | Captura e exibe exceções customizadas | Todos os métodos `handle*()` |
| **Exceções Customizadas** | 4 exceções específicas do domínio | `exception/*.java` |
| **Hierarquia de Exceções** | Classe base com 3 especializações | `RegraNegocioException` (base) |
| **Testes Unitários JUnit 5** | 26 testes automatizados | `test/service/*Test.java` |
| **assertEquals** | Verificação de valores esperados | Todos os testes |
| **assertThrows** | Verificação de exceções lançadas | `UsuarioServiceTest`, `CatalogoServiceTest` |
| **Cobertura Completa** | Service Layer 100% testado | 12 testes (UsuarioService) + 14 testes (CatalogoService) |

---

## 📊 Estatísticas do Projeto

### 📈 Métricas de Código

| Métrica | Quantidade |
|---------|------------|
| **Total de Classes** | 25+ |
| **Classes Model** | 5 (Usuario, ItemCatalogo, Filme, Serie, Livro) |
| **Classes Service** | 2 (UsuarioService, CatalogoService) |
| **Classes Controller** | 7 (Login, Principal, CadastroItem, etc.) |
| **Classes Factory** | 6 (SessaoUsuario, RelatorioFactory, 3 relatórios, interface) |
| **Exceções Customizadas** | 4 |
| **Arquivos FXML** | 7 |
| **Testes Unitários** | 26 |
| **Linhas de Código (aprox.)** | ~2500 |

### 🧪 Cobertura de Testes

```
┌──────────────────────────────────────────┐
│       COBERTURA DE TESTES JUNIT 5        │
├──────────────────────────────────────────┤
│                                          │
│  📊 UsuarioService                       │
│  ├─ Cadastro: 4 testes                   │
│  ├─ Autenticação: 3 testes               │
│  ├─ Validação: 2 testes                  │
│  └─ Busca: 3 testes                      │
│  ✅ Total: 12 testes                      │
│                                          │
│  📊 CatalogoService                      │
│  ├─ Adicionar: 4 testes                  │
│  ├─ Buscar: 2 testes                     │
│  ├─ Filtrar: 2 testes                    │
│  ├─ Validar: 3 testes                    │
│  ├─ Remover: 1 teste                     │
│  └─ Estatísticas: 2 testes               │
│  ✅ Total: 14 testes                      │
│                                          │
│  🎯 TOTAL GERAL: 26 testes               │
│  ✅ Taxa de Sucesso: 100%                 │
│  📦 Camada Service: 100% coberta          │
│                                          │
└──────────────────────────────────────────┘
```

---

## 🔮 Melhorias Futuras

### 🗄️ Persistência de Dados
- [ ] **Banco de Dados SQL**: PostgreSQL ou MySQL para armazenamento permanente
- [ ] **JPA/Hibernate**: Mapeamento objeto-relacional
- [ ] **SQLite**: Alternativa leve para banco local
- [ ] **JSON/XML**: Serialização de dados para arquivos

### 🎨 Interface e Experiência do Usuário
- [ ] **Modo Escuro**: Tema dark com toggle dinâmico
- [ ] **Temas Personalizáveis**: Múltiplos estilos CSS
- [ ] **Avaliação com Estrelas**: Componente visual de rating
- [ ] **Dashboard com Gráficos**: Charts.js ou JavaFX Charts
- [ ] **Drag and Drop**: Arrastar itens entre status
- [ ] **Animações e Transições**: Efeitos visuais suaves

### 📡 Integração com APIs Externas
- [ ] **TMDB API**: Dados de filmes e séries
- [ ] **Google Books API**: Informações de livros
- [ ] **OMDb API**: Metadados de filmes
- [ ] **Auto-complete**: Busca inteligente de títulos
- [ ] **Download de Capas**: Imagens automáticas

### 📊 Relatórios e Estatísticas Avançadas
- [ ] **Export para PDF**: Geração de relatórios em PDF
- [ ] **Export para Excel**: Dados em planilhas
- [ ] **Gráficos de Pizza**: Distribuição por gênero
- [ ] **Gráficos de Linha**: Progresso ao longo do tempo
- [ ] **Estatísticas Detalhadas**: Tempo total assistido, páginas lidas, etc.

### 🔐 Segurança e Autenticação
- [ ] **Criptografia de Senha**: BCrypt ou Argon2
- [ ] **JWT Tokens**: Autenticação segura
- [ ] **Recuperação de Senha**: Envio de email
- [ ] **Autenticação de 2 Fatores**: Segurança adicional

### 🌐 Funcionalidades Sociais
- [ ] **Sistema de Recomendações**: Baseado em Machine Learning
- [ ] **Compartilhamento de Listas**: Listas públicas/privadas
- [ ] **Comentários e Reviews**: Sistema de avaliações textuais
- [ ] **Seguir Outros Usuários**: Rede social básica

### 🏷️ Organização e Filtros
- [ ] **Tags Personalizadas**: Sistema de etiquetas customizáveis
- [ ] **Coleções**: Agrupar itens em coleções temáticas
- [ ] **Busca Avançada**: Múltiplos critérios simultâneos
- [ ] **Ordenação Dinâmica**: Por título, data, avaliação, etc.
- [ ] **Favoritos**: Marcar itens como favoritos

### 🔔 Notificações e Lembretes
- [ ] **Lançamentos**: Notificar sobre novos episódios/livros
- [ ] **Metas de Leitura/Visualização**: Definir e acompanhar objetivos
- [ ] **Lembretes Automáticos**: Sistema de notificações

### 📱 Multi-plataforma
- [ ] **Versão Web**: Aplicação web com Spring Boot
- [ ] **API REST**: Backend para aplicativos móveis
- [ ] **Aplicativo Mobile**: Android/iOS com React Native ou Flutter

---

## 📖 Aprendizados e Conceitos Aplicados

Este projeto proporcionou a aplicação prática e aprofundada de diversos conceitos fundamentais:

### 🎯 Programação Orientada a Objetos
- ✅ **Encapsulamento**: Proteção de dados com modificadores de acesso
- ✅ **Herança**: Reuso de código através de hierarquia de classes
- ✅ **Polimorfismo**: Comportamentos dinâmicos em tempo de execução
- ✅ **Abstração**: Simplificação através de interfaces e classes abstratas

### 🏗️ Arquitetura de Software
- ✅ **Separação de Camadas**: Model, Service, Controller bem definidos
- ✅ **Responsabilidade Única**: Cada classe com propósito específico
- ✅ **Baixo Acoplamento**: Dependências minimizadas entre componentes
- ✅ **Alta Coesão**: Funcionalidades relacionadas agrupadas

### 🎨 Padrões de Projeto (Design Patterns)
- ✅ **Singleton**: Gerenciamento de estado global
- ✅ **Factory Method**: Criação flexível de objetos
- ✅ **MVC (Model-View-Controller)**: Separação de apresentação e lógica

### 🖥️ Desenvolvimento de Interface Gráfica
- ✅ **JavaFX com FXML**: Declaração de interfaces
- ✅ **Event-Driven Programming**: Programação orientada a eventos
- ✅ **Data Binding**: Ligação de dados entre UI e model
- ✅ **CSS Styling**: Estilização customizada

### ⚠️ Tratamento de Exceções
- ✅ **Hierarquia de Exceções**: Organização lógica de erros
- ✅ **Exceções Customizadas**: Erros específicos do domínio
- ✅ **Try-Catch-Finally**: Tratamento robusto de erros
- ✅ **Propagação de Exceções**: Camadas delegando erros

### 🧪 Testes Automatizados
- ✅ **JUnit 5**: Framework moderno de testes
- ✅ **Test-Driven Development**: Pensamento orientado a testes
- ✅ **Assertions**: Verificação de comportamentos esperados
- ✅ **Cobertura de Código**: Garantia de qualidade

### 📦 Gerenciamento de Dependências
- ✅ **Maven**: Build automation e dependency management
- ✅ **POM.xml**: Configuração centralizada de projeto
- ✅ **Plugins**: Compilação, testes e execução

### 🔄 Versionamento e Colaboração
- ✅ **Git**: Controle de versão distribuído
- ✅ **GitHub**: Hospedagem e colaboração
- ✅ **Commits Semânticos**: Histórico organizado
- ✅ **Branching**: Desenvolvimento paralelo

### 📝 Documentação
- ✅ **README Completo**: Documentação abrangente
- ✅ **Javadoc**: Documentação de código
- ✅ **Comentários Explicativos**: Clareza no código
- ✅ **Diagramas UML**: Visualização de arquitetura

---

## 🎓 Conclusão Acadêmica

O **Narrarium** representa a culminação dos conceitos estudados na disciplina de **Linguagem de Programação II**, demonstrando proficiência em:

### ✅ Aspectos Técnicos Dominados

1. **POO Avançada**: Aplicação completa dos 4 pilares (Encapsulamento, Herança, Polimorfismo, Abstração)
2. **Arquitetura em Camadas**: Separação clara de responsabilidades (Model, Service, Controller)
3. **Padrões de Projeto**: Singleton e Factory Method implementados corretamente
4. **JavaFX**: Interface gráfica funcional e responsiva com múltiplas telas
5. **Collections Framework**: Uso eficiente de List e Map
6. **Exceções Customizadas**: Hierarquia bem projetada para erros de domínio
7. **Testes Automatizados**: Cobertura completa da camada Service com JUnit 5
8. **Maven**: Gerenciamento profissional de dependências e build

### 🎯 Competências Desenvolvidas

- **Análise e Projeto**: Capacidade de modelar sistemas complexos
- **Implementação**: Tradução de requisitos em código funcional
- **Testes**: Garantia de qualidade através de testes automatizados
- **Documentação**: Comunicação clara através de documentação técnica
- **Trabalho em Equipe**: Colaboração efetiva em dupla
- **Resolução de Problemas**: Aplicação criativa de padrões de projeto

### 📚 Diferencial do Projeto

O Narrarium não é apenas um CRUD simples, mas sim um sistema completo que demonstra:

- ✅ **Arquitetura Profissional**: Seguindo boas práticas da indústria
- ✅ **Código Limpo**: Legível, organizado e bem documentado
- ✅ **Extensibilidade**: Fácil adicionar novos tipos de mídia ou relatórios
- ✅ **Manutenibilidade**: Estrutura que facilita mudanças futuras
- ✅ **Testabilidade**: Camadas independentes permitem testes isolados

---

## 📄 Licença

Este projeto foi desenvolvido exclusivamente para fins **acadêmicos** como parte da disciplina de **Linguagem de Programação II** do **Instituto Federal de São Paulo (IFSP) - Campus Votuporanga**.

### ⚖️ Uso Permitido

- ✅ Estudo e aprendizado
- ✅ Referência para outros projetos acadêmicos
- ✅ Análise de código e arquitetura
- ✅ Fork para desenvolvimento pessoal

### 🚫 Uso Não Permitido

- ❌ Cópia integral para trabalhos acadêmicos sem atribuição
- ❌ Uso comercial sem autorização
- ❌ Plágio de código ou documentação

---

## 🙏 Agradecimentos

Agradecemos ao **IFSP - Campus Votuporanga** e ao corpo docente da disciplina de **Linguagem de Programação II** pelo conhecimento transmitido e pelo desafio de desenvolver este projeto.

Este trabalho representa não apenas o cumprimento de requisitos acadêmicos, mas também nosso comprometimento com a excelência técnica e o aprendizado contínuo.

---

## 👥 Sobre os Desenvolvedores

### Gabriel Nossa Theodoro
- 🎓 Estudante de Análise e Desenvolvimento de Sistemas - IFSP Votuporanga
- 💼 Foco em desenvolvimento back-end e arquitetura de software
- 📧 Contato: [GitHub](https://github.com/gabrielnossa)

### Pedro Colavite Conilho
- 🎓 Estudante de Análise e Desenvolvimento de Sistemas - IFSP Votuporanga
- 💼 Foco em desenvolvimento full-stack e design de interfaces
- 📧 Contato: [GitHub](https://github.com/colavitepedro)

---

## 📞 Contato

Para dúvidas, sugestões ou colaborações:

- 📧 Email: [Repositório no GitHub](https://github.com/colavitepedro/VTP-LPR2)
- 🐙 GitHub Issues: Use a aba "Issues" do repositório
- 💬 Discussões: Use a aba "Discussions" para tópicos gerais

---

<div align="center">

### ⭐ Se este projeto foi útil, considere dar uma estrela no repositório! ⭐

Desenvolvido com 💙 por **Gabriel Nossa** e **Pedro Colavite**  
**IFSP - Campus Votuporanga** | Novembro 2025

---

**📚 Narrarium** - *Organize sua jornada narrativa*

</div>
