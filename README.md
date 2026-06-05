# 🐄 Sistema de Gestão de Pecuária

**Projeto Integrador — Centro Universitário META 2026**  
Disciplina: Programação Orientada a Objetos  
Curso: Engenharia de Computação

---

## 📋 Funcionalidades

- **Painel** — resumo geral: estoque por categoria, entradas/saídas do mês, resumo financeiro
- **Rebanho** — cadastro individual de animais com filtros por nome, categoria e situação
- **Movimentações** — registro de entradas (compras), saídas (vendas), nascimentos e mortes
- **Vacinas** — controle sanitário com alerta de próxima dose
- **Relatório** — histórico completo e resumo por proprietário

---

## ⚙️ Tecnologias

| Tecnologia | Versão | Uso |
|---|---|---|
| Java | 17 | Linguagem principal |
| Spring Boot | 3.2.2 | Framework Web |
| Spring Data JPA | - | Acesso ao banco de dados |
| Hibernate | - | ORM |
| H2 Database | - | Banco de dados local (arquivo) |
| Thymeleaf | - | Templates HTML |
| Maven | 3.x | Build e dependências |

---

## 🚀 Como Rodar

### Pré-requisitos
- **Java 17+** → https://adoptium.net/temurin/releases/?version=17
- **Maven 3.x** → https://maven.apache.org/download.cgi

### Windows (mais fácil)
Clique duas vezes no arquivo **`RUN.bat`**

### Linux / macOS
```bash
chmod +x run.sh
./run.sh
```

### Manual
```bash
mvn spring-boot:run


### Acessar o sistema
Abra o navegador em: **http://localhost:8080**

---

## 💾 Dados Persistentes

Os dados ficam salvos na pasta `dados/` dentro do projeto, em um arquivo H2 (`pecuaria.mv.db`).  
Não são apagados ao fechar o sistema.

Para fazer backup: copie a pasta `dados/` para um local seguro.

---

## 🏗️ Estrutura do Projeto

```
gestao-pecuaria/
├── pom.xml                          # Configuração Maven
├── RUN.bat                          # Iniciar no Windows
├── run.sh                           # Iniciar no Linux/macOS
└── src/main/
    ├── java/br/com/gestaopecuaria/
    │   ├── PecuariaApplication.java         # Ponto de entrada
    │   ├── model/
    │   │   ├── Animal.java                  # Entidade Animal (ENCAPSULAMENTO)
    │   │   ├── Movimentacao.java            # Superclasse abstrata (HERANÇA/ABSTRAÇÃO)
    │   │   ├── Compra.java                  # Subclasse (POLIMORFISMO)
    │   │   ├── Venda.java                   # Subclasse (POLIMORFISMO)
    │   │   ├── Nascimento.java              # Subclasse (POLIMORFISMO)
    │   │   ├── Morte.java                   # Subclasse (POLIMORFISMO)
    │   │   └── Vacina.java                  # Entidade Vacina
    │   ├── repository/
    │   │   ├── AnimalRepository.java        # Acesso a dados - Animal
    │   │   ├── MovimentacaoRepository.java  # Acesso a dados - Movimentações
    │   │   └── VacinaRepository.java        # Acesso a dados - Vacinas
    │   ├── service/
    │   │   └── AnimalService.java           # Lógica de negócio
    │   └── controller/
    │       └── GestaoController.java        # Rotas e controllers Web
    └── resources/
        ├── application.properties           # Configurações
        ├── templates/                       # Páginas HTML (Thymeleaf)
        │   ├── fragmentos.html              # Sidebar compartilhada
        │   ├── painel.html
        │   ├── rebanho.html
        │   ├── movimentacoes.html
        │   ├── vacinas.html
        │   └── relatorio.html
        └── static/css/
            └── style.css                    # Estilos
```

---

## 🎓 Conceitos de POO Aplicados

| Conceito | Onde é aplicado |
|---|---|
| **Encapsulamento** | Todos os atributos privados com getters/setters em `Animal`, `Vacina`, `Movimentacao` |
| **Herança** | `Compra`, `Venda`, `Nascimento`, `Morte` herdam de `Movimentacao` |
| **Polimorfismo** | Método `getTipo()` e `getValorFinanceiro()` com comportamento diferente em cada subclasse |
| **Abstração** | `Movimentacao` é classe abstrata — define o contrato sem implementar os detalhes |

