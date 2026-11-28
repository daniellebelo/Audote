# AuDote — front-end (Spring Boot + Thymeleaf)

Java 21, Spring Boot 4.1.2, Maven, Spring Web, Thymeleaf, Spring Data JDBC e PostgreSQL Driver.
JavaScript só em `static/js/app.js` (filtros automáticos e lista de cidades). Sem ele, os botões
"Aplicar", "OK" e "Carregar cidades" aparecem e tudo continua funcionando.

## Como rodar
Precisa do JDK 21 e de internet na primeira execução.

- IDE: abra a pasta como projeto Maven e execute `AudoteApplication`.
- Windows: `mvnw.cmd spring-boot:run`
- Linux/Mac: `./mvnw spring-boot:run`

Acesse http://localhost:8080

## Estrutura
    src/main/java/br/com/audote/
      AudoteApplication.java   inicia o sistema
      MenuController.java      rotas
      model/Pet.java           dados do pet
      model/FiltroPet.java     filtros da página inicial (vêm da URL)
      model/PetService.java    regras, filtro e ordenação
      model/PetDAO.java        PROVISÓRIO, guarda em memória
      model/FotoService.java   grava a foto na pasta uploads/
      model/Localidades.java   estados e cidades das listas (lê cidades.txt)
      WebConfig.java           libera o acesso às fotos
      UploadAdvice.java        aviso de foto grande demais
    src/main/resources/
      application.yaml         configuração
      schema-postgres.sql      tabela pet
      templates/               index, cadastro, sucesso, em-breve e fragments
      static/                  css, js, img, fonts

## Rotas
| Método | Rota      | Tela                       |
|--------|-----------|----------------------------|
| GET    | /         | lista de pets              |
| GET    | /pet      | formulário de cadastro     |
| POST   | /pet      | grava e mostra o sucesso   |
| GET    | /pet/cidades?estado=SP | cidades do estado, uma por linha (JavaScript) |
| POST   | /pet/cidades | atualiza a lista de cidades (sem JavaScript) |
| -      | /em-breve | funções que faltam         |

## Cadastro
- Cidade depende do estado: a lista troca sozinha ao escolher o estado (JavaScript). Sem JavaScript,
  clique em "Carregar cidades" antes de escolher a foto, porque a página recarrega e esvazia o campo de arquivo.
- A lista tem todos os municípios do IBGE (mais de 5.500), no arquivo `src/main/resources/cidades.txt` (formato `UF;Cidade`).
- As fotos ficam em `uploads/`, na pasta onde o sistema é executado. Em hospedagem com Docker,
  elas se perdem a cada nova publicação, a menos que se use um armazenamento persistente.

## Para o back-end
1. `PetDAO`: trocar a lista em memória por `JdbcTemplate`.
2. Ligar o banco em `application.yaml` e revisar `schema-postgres.sql`.
3. Validar os dados no servidor (hoje só o navegador exige os campos).
4. Os filtros da home funcionam em memória, no `PetService`. Com o banco ligado, dá para filtrar no SQL.
5. Criar o que aponta para `/em-breve`: entrar, quero adotar, conversa,
   contato e carregar mais. O favorito também não é salvo.

