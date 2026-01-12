# BIP Backend

Backend Spring Boot para gerenciamento de benefícios (BIP - Benefícios Integrados Pessoais).

## Funcionalidades
- Cadastro e login de clientes
- CRUD de benefícios
- Transferência de valores entre benefícios
- Integração com banco H2

## Tecnologias
- Spring Boot 3.2.0
- JPA/Hibernate
- H2 Database
- Maven

## Como executar
1. Certifique-se de ter Java 17+ e Maven instalados.
2. Navegue para a pasta `backend-module`.
3. Execute: `mvn clean install`
4. Execute: `mvn spring-boot:run`
5. O servidor iniciará na porta 4000.
6. Para acessar o swagger basta entrar em http://localhost:4000/swagger-ui/index.html
7. Acesse o H2 Console em: http://localhost:4000/h2-console

## Endpoints
- `POST /cliente/cadastrar` - Cadastrar cliente
- `POST /cliente/login?cpf=...` - Login cliente
- `GET /beneficio/consultar?cpf=...` - Consultar benefícios
- `POST /beneficio/adicionar?cpf=...` - Adicionar benefício
- `POST /beneficio/atualizar?cpf=...&fromId=...&toId=...&amount=...` - Transferir valor
- `POST /beneficio/deletar?cpf=...&id=...` - Deletar benefício

## Banco de Dados
- Schema e dados iniciais são carregados automaticamente via `schema.sql` e `data.sql`.