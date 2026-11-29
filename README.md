# AuDote

Site de adoção de cães e gatos, desenvolvido como trabalho de Programação Orientada a Objetos.

## Tecnologias

- Java 21 e Maven
- Spring Boot (Spring Web e Spring Data JDBC)
- Thymeleaf
- PostgreSQL
- HTML e CSS responsivos, sem JavaScript

## Funcionalidades

- **Contas:** cadastro, entrada e saída. A senha é gravada protegida (PBKDF2).
- **Pets:** cadastro com foto, lista, detalhes, edição e exclusão.
- **Busca:** filtros por espécie, estado, cidade, porte e idade, e ordenação por data ou nome.
- **Favoritos:** cada usuário tem a própria lista.
- **Contato:** e-mail e WhatsApp de quem cadastrou o pet.
- **Adotantes:** cadastro, lista, detalhes, edição e exclusão.
- **Adoções:** o pedido começa como pendente e pode ser aprovado, cancelado ou excluído.
- **Validações:** CPF (dígitos verificadores), telefone com DDD, e-mail e campos obrigatórios.

## Como rodar

### 1. Pré-requisitos

- JDK 21
- PostgreSQL em execução na porta 5432, com o usuário `postgres`

### 2. Criar o banco

No `psql`:

```sql
CREATE DATABASE adocaopet;
```

### 3. Iniciar o site

No PowerShell, dentro da pasta do projeto:

```powershell
$env:DB_SENHA='senha_do_postgres'
$env:ADMIN_SENHA='senha_do_administrador'
.\mvnw.cmd clean spring-boot:run
```

No Linux ou macOS:

```bash
export DB_SENHA='senha_do_postgres'
export ADMIN_SENHA='senha_do_administrador'
./mvnw clean spring-boot:run
```

Abra <http://localhost:8080>. As tabelas e os pets de exemplo são criados na inicialização. Para desligar o site, use `Ctrl + C`.

## Administrador

| Campo | Valor |
|---|---|
| E-mail | `admin@audote.com` |
| Senha | a definida em `ADMIN_SENHA` (6 caracteres ou mais) |

Sem `ADMIN_SENHA` na primeira execução, o administrador não é criado. Depois de criado, a variável só é necessária para trocar a senha.

Ao entrar, o administrador vê os pedidos de adoção e o menu **Área do admin**.

- **Editar um pet:** botão **Editar pet** no cartão, ou **Área do admin → Pets**.
- **Aprovar ou cancelar um pedido:** **Área do admin → Adoções**, escolher o status e clicar em **Salvar**.
- **Disponibilidade do pet:** muda automaticamente. O pet com pedido pendente ou aprovado sai da página inicial.

## Quem pode acessar

| Ação | Visitante | Usuário | Administrador |
|---|:-:|:-:|:-:|
| Ver pets, detalhes e dúvidas | sim | sim | sim |
| Favoritar e ver contatos | não | sim | sim |
| Cadastrar pet e pedir adoção | não | sim | sim |
| Editar e excluir pets | não | não | sim |
| Gerenciar adotantes e adoções | não | não | sim |

## Organização do código

```
src/main/java/com/adocaopets/projeto
├── Controllers   recebem as requisições e escolhem a tela
├── Models        classes de dados, regras (Service) e acesso ao banco (DAO)
└── (raiz)        inicialização, controle de login e configurações

src/main/resources
├── templates     telas em Thymeleaf
├── static        estilos, fontes e imagens
├── schema.sql    tabelas do banco
└── data.sql      pets de exemplo
```

O fluxo é **Controller → Service → DAO**. Os DAOs usam `JdbcTemplate`.

## Fotos

As fotos enviadas (JPG ou PNG, até 5 MB) ficam em `src/main/resources/static/img/pets`, e o banco guarda o caminho de cada uma.

## Próximos passos

- Permitir que cada usuário edite os pets que cadastrou.

## Créditos

A lista de municípios (`src/main/resources/cidades.csv`) vem do pacote [brazilian-utils](https://github.com/brazilian-utils/javascript), versão 2.5.0, sob licença MIT. Só os dados são usados.
