# Sistema de Empréstimo de Equipamentos

API REST para controlar o empréstimo de equipamentos (notebooks, monitores e headsets) para colaboradores, com uma tela web servida pela própria aplicação. Feita com Java, Spring Boot, Spring Data JPA e H2.

## Como rodar

Requisitos: Java 21 e Maven.

```
git clone https://github.com/vitoria-moraes/Elas_tech/tree/master/emprestimos
cd emprestimos
mvn spring-boot:run
```

- Tela web: http://localhost:8080/
- API: http://localhost:8080/equipamentos
- Console do H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:emprestimos`, usuário `sa`, senha vazia)

Testes: `mvn test`

## Rotas

| Método | Rota | Descrição | Status |
|--------|------|-----------|--------|
| GET | /equipamentos | Lista (filtros `?tipo=` e `?disponivel=`) | 200 |
| GET | /equipamentos/{id} | Busca um equipamento | 200 |
| POST | /equipamentos | Cadastra | 201 |
| PUT | /equipamentos/{id} | Atualiza nome e tipo | 200 |
| DELETE | /equipamentos/{id} | Remove | 204 |
| POST | /colaboradores | Cadastra | 201 |
| GET | /colaboradores | Lista | 200 |
| GET | /colaboradores/{id} | Busca uma pessoa | 200 |
| GET | /colaboradores/{id}/emprestimos | Histórico da pessoa | 200 |
| POST | /emprestimos?equipamentoId=1&colaboradorId=1 | Empresta | 201 |
| GET | /emprestimos | Lista (`?atrasados=true` só os atrasados) | 200 |
| GET | /emprestimos/{id} | Busca um empréstimo | 200 |
| PUT | /emprestimos/{id}/devolucao | Registra a devolução | 200 |

## Regras de negócio

R1 a R10 implementadas conforme o enunciado. Quando uma regra é quebrada, a API responde 500 com a mensagem da regra.

## Deploy

API no Render: <link-do-render>

O plano gratuito dorme após 15 minutos parado e o H2 perde os dados a cada reinício.

## Bônus

Nenhum bônus foi feito. Extra fora do enunciado: tela web em `src/main/resources/static/index.html`.
