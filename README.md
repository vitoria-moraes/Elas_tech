# Elas_tech

Projetos e exercícios desenvolvidos durante o bootcamp intensivo do #ElasTech de Java + IA.

O repositório reúne desde os fundamentos da linguagem até APIs REST com Spring Boot, organizados por tema dentro de `src/`.

## Sobre

- **Autora:** Vitória Moraes ([@vitoria-moraes](https://github.com/vitoria-moraes))
- **Curso:** Análise e Desenvolvimento de Sistemas
- **Foco:** Java, orientação a objetos, boas práticas, testes e Spring Boot

## Tecnologias

- Java
- Maven
- Spring Boot
- JUnit 5
- H2 (banco em memória)
- Git e GitHub
- IntelliJ IDEA

## Estrutura do repositório

```
Elas_tech/
├── Lanchonete/            Projeto inicial KIÓRA
├── src/                   Exercícios e projetos por tema
└── pom.xml
```

### Conteúdo de `src/`

| Tema | Pastas |
|------|--------|
| Fundamentos | `VariaveisConcatenacao`, `OperadoresAritmeticos`, `OperadoresRelacionais`, `EstruturasDeDecisao`, `EstrturasDeRepeticao`, `Metodos`, `Scanner`, `Strings`, `Arrays` |
| Orientação a objetos | `Construtores`, `Encapsulamento`, `Heranca`, `Interfaces`, `Polimorfismo` |
| Coleções | `ArrayList`, `ArrayDeque`, `HashMap`, `HashSet`, `ForEach` |
| Programação funcional | `Lambda`, `Lambda2`, `Stream` |
| Padrões de projeto | `Builder`, `Decorator`, `FactoryAdpaterFacade`, `Observer`, `Singleton` |
| Exceções e testes | `TratamentoDeExcecoes`, `TestesUnitarios` |
| Revisões | `ListaDeRevisao`, `ListaDeRevisao3`, `ListadeRevisao4` |
| Spring Boot | `Spring/petshop`, `Spring2/emprestimo`, `QuestoesSpring` |

## Destaque: Sistema de Empréstimo de Equipamentos

Em `src/Spring2/emprestimo` está uma API REST para controlar o empréstimo de notebooks, monitores e headsets para colaboradores de uma empresa.

**O que a API faz**

- Cadastro de equipamentos, colaboradores e empréstimos
- Empréstimo com prazo de devolução de 14 dias
- Devolução de equipamentos
- Consulta de empréstimos atrasados
- Histórico de empréstimos por colaborador

**Regras de negócio**

- Não existem dois equipamentos com o mesmo patrimônio
- Não existem dois colaboradores com o mesmo e-mail
- Só se empresta equipamento disponível
- Um empréstimo já devolvido não pode ser devolvido de novo
- Equipamento que já teve empréstimo não pode ser removido
- Quem está com um empréstimo atrasado não pode pegar outro equipamento

**Rotas principais**

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /equipamentos | Lista equipamentos (filtros `tipo` e `disponivel`) |
| POST | /equipamentos | Cadastra equipamento |
| POST | /colaboradores | Cadastra colaborador |
| GET | /colaboradores/{id}/emprestimos | Histórico da pessoa |
| POST | /emprestimos?equipamentoId=1&colaboradorId=1 | Realiza um empréstimo |
| PUT | /emprestimos/{id}/devolucao | Registra a devolução |
| GET | /emprestimos?atrasados=true | Lista os atrasados |

## Como executar

1. Clone o repositório:
   ```
   git clone https://github.com/vitoria-moraes/Elas_tech.git
   ```
2. Abra a pasta no IntelliJ IDEA.
3. Para os exercícios, execute a classe com `main` do tema que quiser.
4. Para os projetos Spring Boot, execute a classe principal da aplicação (a que tem `@SpringBootApplication`).
5. Para rodar os testes: `mvn test`

## Aprendizados

- Modelagem com orientação a objetos e padrões de projeto
- Coleções, lambdas e streams
- Tratamento de exceções e testes unitários com JUnit 5
- Construção de APIs REST em camadas (controller, service e repository)
- Versionamento com Git e commits pequenos
- Deploy de aplicação na nuvem

---

Feito durante o #ElasTech.
