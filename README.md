# 📚 Narrarium

<div align="center">

![Narrarium](Narrarium.png)

**Sistema desktop para gerenciar catálogo pessoal de filmes, séries e livros**

[![Java](https://img.shields.io/badge/Java-24-orange?logo=openjdk)](https://www.oracle.com/java/)
[![JavaFX](https://img.shields.io/badge/JavaFX-22.0.2-blue?logo=java)](https://openjfx.io/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-red?logo=apachemaven)](https://maven.apache.org/)

</div>

<br>

## 💡 Sobre

Sistema desktop desenvolvido em **JavaFX** para organizar e acompanhar filmes, séries e livros. Similar ao MyAnimeList ou Letterboxd.

**Projeto acadêmico** - Linguagem de Programação II | IFSP Votuporanga

**Autores:** [Gabriel Nossa](https://github.com/gabrielnossa) • [Pedro Colavite](https://github.com/colavitepedro)

<br>

## ✨ Funcionalidades

- ✅ Login e cadastro de usuários
- ✅ Adicionar filmes, séries e livros ao catálogo
- ✅ Acompanhar progresso (episódios assistidos, páginas lidas)
- ✅ Buscar e filtrar itens
- ✅ Gerar relatórios (por tipo, gênero, status)
- ✅ Editar e remover itens

<br>

## 🏗️ Tecnologias

| Tecnologia | Uso |
|------------|-----|
| **Java 24** | Linguagem base |
| **JavaFX 22** | Interface gráfica |
| **Maven** | Gerenciamento de dependências |
| **JUnit 5** | Testes automatizados (26 testes) |

<br>

## 🎯 Arquitetura

Arquitetura em camadas (MVC):

```
┌─────────────┐
│ Controllers │  → Interface JavaFX (7 telas)
├─────────────┤
│  Services   │  → Lógica de negócio (validações, CRUD)
├─────────────┤
│   Models    │  → Entidades (Usuario, Filme, Serie, Livro)
└─────────────┘
```

### Padrões de Projeto

- **Singleton** → Gerenciamento de sessão do usuário
- **Factory Method** → Criação dinâmica de relatórios
- **MVC** → Separação entre dados, lógica e interface

<br>

## 🚀 Como Executar

### Pré-requisitos
- Java 21+
- Maven 3.6+

### Executar
```bash
# 1. Clone o repositório
git clone https://github.com/colavitepedro/VTP-LPR2.git
cd GabrielNossa_PedroColavite_ProjetoFinal

# 2. Compile
mvn clean compile

# 3. Execute
mvn javafx:run

# 4. Testes (opcional)
mvn test
```

<br>

## 📁 Estrutura do Projeto

```
src/main/java/
├── controller/      # 7 controllers JavaFX
├── service/         # UsuarioService, CatalogoService
├── model/           # Usuario, Filme, Serie, Livro
├── factory/         # SessaoUsuario (Singleton), RelatorioFactory
└── exception/       # Exceções customizadas

src/main/resources/
├── *.fxml           # 7 telas da interface
├── styles.css       # Estilos
└── Narrarium.png    # Logo

src/test/java/
└── service/         # 26 testes JUnit
```

<br>

## 🎓 Conceitos Aplicados

### POO (Programação Orientada a Objetos)
- **Encapsulamento** → Atributos privados com getters/setters
- **Herança** → `ItemCatalogo` (abstrata) estendida por `Filme`, `Serie`, `Livro`
- **Polimorfismo** → Métodos `getTipoItem()` e `getProgresso()` sobrescritos
- **Abstração** → Interface `Relatorio` com 3 implementações

### Princípios SOLID
- **S** - Single Responsibility → Cada classe tem uma responsabilidade
- **O** - Open/Closed → Aberto para extensão, fechado para modificação
- **L** - Liskov Substitution → Subclasses substituem a classe base
- **I** - Interface Segregation → Interfaces específicas
- **D** - Dependency Inversion → Depende de abstrações

### Testes
- **26 testes JUnit 5** (12 para UsuarioService + 14 para CatalogoService)
- **100% de cobertura** na camada Service

<br>

## 📊 Estatísticas

- **25+ classes** Java
- **7 telas** FXML
- **2 padrões** de projeto (Singleton, Factory Method)
- **4 exceções** customizadas
- **~2500 linhas** de código

<br>

## 📄 Licença

Projeto acadêmico - IFSP Votuporanga © 2024

