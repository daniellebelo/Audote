# AuDote

Site de adoção de pets em Java: Maven, Spring Web, Thymeleaf, Spring Data JDBC e PostgreSQL. Sem JavaScript.

## Como rodar

1. Instale o Java 21 e o PostgreSQL.
2. Crie o banco: `CREATE DATABASE adocaopet;` (usuário `postgres`).
3. Na pasta do projeto, no PowerShell:

```powershell
$env:DB_SENHA='senha_do_seu_postgres'
$env:ADMIN_SENHA='senha_do_administrador'
.\mvnw.cmd clean spring-boot:run
```

4. Abra http://localhost:8080. As tabelas e os pets de exemplo são criados na inicialização.

## Administrador

Entre com `admin@audote.com` e a senha definida em `ADMIN_SENHA` (6 caracteres ou mais). Só o administrador vê o menu **Gerenciar** e pode editar ou excluir. Depois que a conta é criada, a variável só é necessária para trocar a senha.

As fotos enviadas ficam em `src/main/resources/static/img/pets`.

## Funções

- Contas: cadastro, entrada e saída. A senha é gravada protegida (PBKDF2).
- Contato: e-mail e WhatsApp de quem cadastrou o pet.
- Favoritos por usuário.
- Pets: cadastro com foto, lista, detalhes, edição, exclusão, filtros e favoritos.
- Adotantes: cadastro, lista, detalhes, edição e exclusão.
- Adoções: pedido pendente, aprovação, cancelamento e exclusão. O pet com pedido pendente ou aprovado fica indisponível.

## Organização

`Controllers` recebem as requisições, `Services` aplicam as regras e os `DAO` acessam o banco com `JdbcTemplate`.
As telas ficam em `src/main/resources/templates` e as tabelas em `schema.sql`.
