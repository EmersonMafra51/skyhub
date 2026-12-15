# ADR-002 - Modelagem do Domínio de Usuários e RBAC

## Status

Aceito

## Data

15/12/2026

## Contexto

O SkyHub necessita de um sistema de gerenciamento de
usuários que permita identificar os integrantes da
equipe SkyLanderz e controlar o acesso às funcionalidades
da plataforma.

A aplicação será utilizada por administradores,
professores e alunos, sendo necessário estabelecer
responsabilidades e permissões distintas.

O domínio de usuários deverá garantir a integridade,
a consistência e a segurança das informações armazenadas.

## Decisão

Adotar o modelo RBAC (Role-Based Access Control),
também conhecido como Controle de Acesso Baseado
em Papéis.

Cada conta de usuário possuirá exclusivamente um perfil
de acesso.

Os perfis serão representados por um Enum Java e
armazenados no banco de dados em formato textual.

O domínio será implementado como um módulo independente
denominado user, respeitando os princípios da arquitetura
de Monólito Modular.

## Perfis de acesso

### ADMIN

Responsável pelo gerenciamento administrativo
da plataforma.

Responsabilidades previstas:

- Gerenciar professores.
- Gerenciar alunos.
- Consultar informações administrativas.
- Acompanhar indicadores e relatórios da equipe.

### TEACHER

Responsável pelo acompanhamento pedagógico e técnico
dos integrantes da equipe.

Responsabilidades previstas:

- Realizar o controle de frequência.
- Gerenciar o calendário da equipe.
- Acompanhar o desenvolvimento dos alunos.
- Consultar os registros do Diário de Engenharia.

### STUDENT

Representa os alunos integrantes da equipe SkyLanderz.

Responsabilidades previstas:

- Registrar atividades no Diário de Engenharia.
- Consultar informações disponibilizadas pela equipe.

As permissões específicas serão implementadas e
validadas durante o desenvolvimento das funcionalidades
e do módulo de segurança.

## Modelagem da entidade User

A entidade User será composta pelos seguintes atributos:

| Atributo | Tipo Java | Responsabilidade |
|---|---|---|
| id | UUID | Identificador único |
| name | String | Nome do usuário |
| email | String | Identificação da conta |
| passwordHash | String | Hash da senha |
| role | Role | Perfil de acesso |
| active | boolean | Situação da conta |
| createdAt | Instant | Data de criação |
| updatedAt | Instant | Data de atualização |

## Regras de negócio

- Cada conta deverá possuir um identificador único.
- Cada conta deverá possuir exclusivamente um perfil.
- O endereço de e-mail deverá ser único.
- O endereço de e-mail deverá ser normalizado.
- Espaços externos do endereço de e-mail serão removidos.
- O endereço de e-mail será convertido para minúsculas.
- O nome, o e-mail e o hash da senha são obrigatórios.
- Os perfis permitidos são ADMIN, TEACHER e STUDENT.
- A situação da conta será representada pelo campo active.
- As datas de criação e atualização serão gerenciadas
  automaticamente pela entidade.

Caso uma pessoa necessite desempenhar mais de um perfil,
deverá possuir contas distintas, utilizando endereços
de e-mail diferentes.

## Diretrizes de segurança

- Senhas nunca deverão ser armazenadas em texto puro.
- O algoritmo BCrypt será adotado durante a implementação
  do módulo de autenticação.
- O hash da senha não deverá ser exposto nas respostas
  da API REST.
- A autorização será implementada utilizando Spring Security.
- A autenticação será implementada utilizando JWT.
- Contas inativas deverão ter sua autenticação impedida.

Essas diretrizes serão implementadas na etapa de
autenticação e segurança.

## Organização do módulo

O módulo user será organizado inicialmente da seguinte
forma:

user/
Role.java
internal/
User.java
UserRepository.java

As entidades e os repositórios permanecerão no pacote
internal, evitando o acesso direto por outros módulos.

A comunicação entre módulos deverá ocorrer por meio
das interfaces públicas disponibilizadas pelo domínio.

## Alternativas consideradas

- Controle de acesso baseado em papéis (RBAC).
- Controle de acesso baseado em atributos (ABAC).
- Associação de múltiplos perfis a uma única conta.
- Permissões individuais por usuário.

## Justificativa

O modelo RBAC com perfil único foi escolhido por oferecer:

- Menor complexidade de implementação.
- Facilidade de gerenciamento dos usuários.
- Separação clara das responsabilidades.
- Facilidade de manutenção.
- Maior previsibilidade das permissões.
- Adequação às necessidades atuais do SkyHub.

## Estratégia de testes

O domínio deverá possuir testes automatizados para
verificar:

- Persistência de usuários.
- Geração automática de UUID.
- Recuperação de usuários por e-mail.
- Normalização do endereço de e-mail.
- Unicidade do endereço de e-mail.
- Preenchimento dos campos de auditoria.
- Integridade dos perfis no banco de dados.
- Respeito aos limites arquiteturais do módulo.

## Consequências

### Positivas

- Simplificação do gerenciamento de acessos.
- Maior consistência das informações.
- Redução de duplicidades.
- Melhor organização do domínio.
- Facilidade de integração com Spring Security.
- Separação entre identidade e autenticação.

### Negativas

- Uma conta não poderá possuir múltiplos perfis.
- Alterações futuras no modelo de permissões poderão
  exigir mudanças na arquitetura e no banco de dados.
- Pessoas com múltiplas responsabilidades precisarão
  gerenciar contas distintas.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- JUnit
- AssertJ
- Spring Modulith

## Tecnologias previstas para autenticação

- Spring Security
- BCrypt
- JWT

## Referências

https://csrc.nist.gov/projects/role-based-access-control

https://spring.io/projects/spring-data-jpa

https://spring.io/projects/spring-security

https://spring.io/projects/spring-modulith
