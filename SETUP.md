# 🚀 Guia de Setup — Gestão Pecuária

**Para colaboradores que estão clonando o projeto pela primeira vez**

---

## 📋 Pré-requisitos

Antes de começar, você precisa ter instalado:

### 1️⃣ **Java 17+**
- **Download**: https://adoptium.net/temurin/releases/?version=17
- **Instalação Windows**: Execute o `.msi` e siga o instalador
- **Verificar**: Abra o PowerShell/CMD e digite:
  ```bash
  java -version
  ```
  Deve mostrar algo como: `openjdk version "17.x.x"`

### 2️⃣ **Maven 3.x**
- **Download**: https://maven.apache.org/download.cgi (procure por "apache-maven-3.x.x-bin.zip")
- **Instalação**: 
  1. Extraia o arquivo em um local permanente (ex: `C:\Program Files\apache-maven-3.9.x`)
  2. Adicione o Maven ao **PATH** do Windows:
     - Pressione `Windows + X` → Configurações
     - Busque "Variáveis de ambiente" → Clique em "Editar as variáveis de ambiente do sistema"
     - Clique em "Variáveis de Ambiente..."
     - Em "Variáveis do sistema", clique em "Novo"
     - Nome: `MAVEN_HOME`
     - Valor: `C:\Program Files\apache-maven-3.9.x`
     - Clique OK
     - Agora edite a variável `Path`, adicione: `;%MAVEN_HOME%\bin`
- **Verificar**: Abra um novo PowerShell/CMD e digite:
  ```bash
  mvn -version
  ```
  Deve mostrar a versão do Maven

### 3️⃣ **Git** (para clonar o repositório)
- **Download**: https://git-scm.com
- **Instalação**: Execute o instalador e siga com as opções padrão

---

## 📥 Clonar o Projeto

Abra o PowerShell/CMD e execute:

```bash
git clone https://github.com/srvvsLb/gestao-pecuaria.git
cd gestao-pecuaria
```

Isso baixa todo o código do projeto para sua máquina.

---

## ▶️ Como Executar

### **Windows (Mais fácil)**
Clique duas vezes no arquivo **`RUN.bat`**

A aplicação abrirá automaticamente em: **http://localhost:8080**

---

### **Linux / macOS**
```bash
chmod +x run.sh
./run.sh
```

---

### **Manual (Qualquer sistema)**
```bash
mvn spring-boot:run
```

Depois abra o navegador em: **http://localhost:8080**

---

## 🔄 Atualizar seu código

Se você já clonou o projeto e quer puxar as últimas atualizações dos colegas:

```bash
git pull
```

Se você fez alterações e quer enviar para o repositório:

```bash
git add .
git commit -m "Descrição do que você fez"
git push
```

---

## 💾 Dados do Sistema

Os dados são salvos em um arquivo H2 dentro da pasta `dados/`:
- Arquivo: `dados/pecuaria.mv.db`
- **NÃO é apagado** ao fechar o sistema
- Para fazer backup: copie a pasta `dados/` para um local seguro
- Para limpar os dados e começar do zero: delete o arquivo `dados/pecuaria.mv.db`

---

## 🆘 Troubleshooting

### ❌ "Java não foi encontrado"
- Verifique se Java 17+ está instalado
- Reinicie o computador após instalar Java
- Verifique a variável de ambiente: `java -version`

### ❌ "Maven não foi encontrado"
- Verifique se Maven está instalado
- Verifique se o PATH foi configurado corretamente
- Abra um **novo** PowerShell/CMD (não use um aberto antes de configurar o PATH)

### ❌ "Porta 8080 já está em uso"
- Outra aplicação está usando a porta 8080
- Feche o RUN.bat anterior ou a outra aplicação
- Aguarde alguns segundos e tente novamente

### ❌ "Erro ao compilar"
- Execute: `mvn clean` (limpa arquivos temporários)
- Depois tente novamente: `mvn spring-boot:run`

### ❌ "Arquivo não encontrado após git pull"
- Execute: `mvn clean compile` para reconstruir o projeto

---

## 📚 Estrutura do Projeto

```
gestao-pecuaria/
├── pom.xml                    # Configuração Maven e dependências
├── RUN.bat                    # Executar no Windows (clique 2x)
├── run.sh                     # Executar no Linux/macOS
├── README.md                  # Documentação do projeto
├── SETUP.md                   # Este arquivo!
├── dados/                     # Banco de dados (H2)
└── src/main/
    ├── java/br/com/gestaopecuaria/
    │   ├── PecuariaApplication.java      # Inicialização
    │   ├── controller/                   # Rotas e Controllers
    │   ├── model/                        # Entidades
    │   ├── repository/                   # Acesso ao banco de dados
    │   └── service/                      # Lógica de negócio
    └── resources/
        ├── application.properties        # Configurações
        ├── templates/                    # Páginas HTML
        └── static/css/                   # Estilos CSS
```

---

## 🆘 Ainda com dúvidas?

- Abra uma **issue** no repositório: https://github.com/srvvsLb/gestao-pecuaria/issues
- Ou entre em contato com o responsável do projeto

---

**Bom trabalho! 🐄**
