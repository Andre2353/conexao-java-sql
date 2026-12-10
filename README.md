# Sistema de Cadastro de Adoção (Java + JDBC + MySQL)

Aplicação desktop desenvolvida em **Java (Swing)** integrada a um banco de dados **MySQL** via **JDBC**, estruturada em camadas (**Model**, **Config**, **DAO** e **UI**) seguindo boas práticas de organização, segurança e gerenciamento de recursos.

## Funcionalidades

- Cadastro de animais para adoção (nome, idade, tipo, raça, endereço e telefone).
- Validação de campos obrigatórios e validação numérica de idade na interface gráfica.
- Persistência segura no MySQL utilizando `PreparedStatement` (prevenção contra SQL Injection) e `try-with-resources` (fechamento automático de conexões).
- Externalização de credenciais de banco de dados via variáveis de ambiente ou arquivo local `db.properties`.
- Camada DAO preparada para inserção com retorno de ID gerado e listagem de registros.

## Tecnologias Utilizadas

- **Java 17+** (Swing, JDBC)
- **MySQL 8+**
- **MySQL Connector/J** (driver JDBC)

## Arquitetura e Estrutura do Projeto

```text
conexao-java-sql/
├── database/
│   └── schema.sql                         # Script DDL idempotente para criação do banco e tabela
├── src/main/java/com/adocao/
│   ├── Main.java                          # Ponto de entrada com inicialização thread-safe do Swing
│   ├── config/
│   │   ├── DatabaseConfig.java            # Leitura de credenciais (env vars / db.properties)
│   │   └── ConexaoFactory.java            # Fábrica de conexões JDBC
│   ├── dao/
│   │   └── AdocaoDAO.java                 # Operações SQL (inserir e listarTodos)
│   ├── model/
│   │   ├── Adocao.java                    # Entidade de domínio encapsulada
│   │   └── TipoAnimal.java                # Enum dos tipos de animais suportados
│   └── ui/
│       └── CadastroAdocaoFrame.java       # Tela de cadastro em Swing com GridBagLayout
├── db.properties.example                  # Modelo de configuração local do banco
├── .gitignore
└── README.md
```

## Como Executar

### 1. Pré-requisitos

- **JDK 17** ou superior instalado.
- **MySQL Server 8+** em execução.
- Driver **MySQL Connector/J** (`.jar`) adicionado ao classpath do projeto (ou via IDE como IntelliJ IDEA / Eclipse).

### 2. Criar o Banco de Dados

Execute o script [`database/schema.sql`](database/schema.sql) no seu MySQL Workbench ou CLI:

```sql
SOURCE database/schema.sql;
```

### 3. Configurar as Credenciais

Copie o arquivo de exemplo e preencha com suas credenciais locais:

```bash
cp db.properties.example db.properties
```

Edite `db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/adocao
db.user=root
db.password=sua_senha_aqui
```

> Também é possível configurar via variáveis de ambiente: `DB_URL`, `DB_USER` e `DB_PASSWORD`.

### 4. Executar a Aplicação

Pela sua IDE (IntelliJ IDEA, Eclipse ou VS Code), adicione o `.jar` do `mysql-connector-j` às bibliotecas do projeto e execute a classe `com.adocao.Main`.

## Boas Práticas Aplicadas

- **Separação de responsabilidades (MVC / DAO)**: interface gráfica desacoplada da lógica de persistência SQL.
- **Segurança**: nenhuma senha versionada no repositório; queries parametrizadas com `PreparedStatement`.
- **Gerenciamento de recursos**: uso de `try-with-resources` para evitar vazamento de `Connection`, `PreparedStatement` e `ResultSet`.
- **Conventional Commits**: histórico de commits granular e semântico.

## Próximos Passos (Roadmap)

- [ ] Adicionar tela de listagem (`JTable`) conectada ao método `AdocaoDAO.listarTodos()`.
- [ ] Implementar edição e exclusão de registros (CRUD completo).
- [ ] Migrar gerenciamento de dependências para Maven ou Gradle.
- [ ] Adicionar testes unitários e de integração com JUnit 5.
