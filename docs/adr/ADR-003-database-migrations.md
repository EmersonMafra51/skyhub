# ADR-003 - Gerenciamento e Versionamento do Banco de Dados

## Status

Aceito

## Data

15/12/2026

## Contexto

O SkyHub utiliza um banco de dados relacional para
armazenar informações relacionadas aos usuários,
atividades e processos de gerenciamento da equipe
SkyLanderz.

Durante o desenvolvimento, a estrutura do banco de
dados sofrerá alterações conforme novas funcionalidades
forem implementadas.

Essas alterações deverão ocorrer de maneira controlada,
rastreável, reproduzível e segura.

Considerando a participação de diferentes desenvolvedores
no projeto, é necessário garantir que todos utilizem
uma estrutura consistente de banco de dados.

## Decisão

Adotar o PostgreSQL como sistema gerenciador de banco
de dados relacional e o Flyway como ferramenta oficial
de gerenciamento e versionamento das migrations.

O Hibernate será responsável pelo mapeamento
objeto-relacional e pela validação da estrutura
do banco de dados.

O Hibernate não deverá criar, atualizar ou remover
automaticamente tabelas.

Todas as alterações estruturais deverão ser realizadas
exclusivamente por meio de migrations versionadas.

## Responsabilidades das tecnologias

### PostgreSQL

Responsável por:

- Armazenamento persistente das informações.
- Gerenciamento de transações.
- Integridade referencial.
- Aplicação de restrições de banco de dados.
- Consistência dos dados.

### Flyway

Responsável por:

- Versionamento da estrutura do banco de dados.
- Execução controlada de migrations.
- Registro do histórico de alterações.
- Validação das migrations aplicadas.
- Padronização dos ambientes de desenvolvimento.

### Hibernate

Responsável por:

- Mapeamento objeto-relacional.
- Conversão entre entidades Java e tabelas.
- Gerenciamento da persistência.
- Validação da estrutura esperada pelas entidades.

### Spring Data JPA

Responsável por:

- Abstração da camada de persistência.
- Gerenciamento dos repositórios.
- Operações de consulta e armazenamento.
- Integração com o provedor JPA.

## Configuração do Hibernate

A aplicação deverá utilizar a seguinte configuração:

    spring.jpa.hibernate.ddl-auto=validate

Essa configuração determina que o Hibernate deverá
validar a compatibilidade entre as entidades Java
e a estrutura existente no banco de dados.

A responsabilidade pelas alterações estruturais
permanecerá exclusivamente com o Flyway.

## Organização das migrations

As migrations deverão ser armazenadas no diretório:

    backend/src/main/resources/db/migration/

O padrão de nomenclatura será:

    V<VERSAO>__<descricao>.sql

Exemplos:

    V1__create_users_table.sql
    V2__create_attendance_table.sql
    V3__create_calendar_events_table.sql

Os exemplos V2 e V3 são ilustrativos e não representam
migrations já implementadas.

A numeração definitiva seguirá a ordem real de
desenvolvimento do sistema.

## Diretrizes para migrations

- Toda alteração estrutural deverá possuir uma migration.
- As migrations deverão ser versionadas no Git.
- Os arquivos deverão possuir nomes descritivos.
- Uma migration já aplicada não deverá ser modificada.
- Correções deverão ser realizadas por novas migrations.
- Alterações deverão ser revisadas antes do merge.
- Operações destrutivas deverão ser avaliadas
  cuidadosamente.
- Alterações deverão preservar os dados existentes,
  sempre que possível.
- Migrations deverão ser testadas antes da implantação
  em ambientes de produção.

## Histórico de migrations

O Flyway utilizará a tabela:

    flyway_schema_history

Essa tabela registrará informações como:

- Versão da migration.
- Descrição.
- Nome do arquivo executado.
- Checksum.
- Data de execução.
- Tempo de execução.
- Resultado da execução.

O histórico não deverá ser alterado manualmente
como parte do fluxo normal de desenvolvimento.

## Integridade dos dados

As regras essenciais de integridade deverão ser
garantidas também pelo banco de dados.

Para isso, serão utilizadas restrições como:

- PRIMARY KEY
- FOREIGN KEY
- UNIQUE
- NOT NULL
- CHECK

As validações realizadas na aplicação Java não
substituem as restrições do banco de dados.

## Primeira migration implementada

Arquivo:

    V1__create_users_table.sql

Responsável pela criação da tabela users e pela
definição de suas restrições de integridade.

A tabela possui:

- Identificador UUID como chave primária.
- Nome obrigatório.
- E-mail obrigatório e único.
- Hash de senha obrigatório.
- Perfil de acesso obrigatório.
- Indicador de conta ativa.
- Data de criação.
- Data de atualização.

Também foram estabelecidas restrições para impedir:

- Duplicidade de endereços de e-mail.
- Perfis de acesso inválidos.
- Endereços de e-mail não normalizados.
- Nomes vazios.

## Gerenciamento dos ambientes

O ambiente local de desenvolvimento utilizará
Docker e Docker Compose para executar o PostgreSQL.

Os dados serão armazenados em volumes persistentes,
permitindo sua preservação após a interrupção ou
recriação dos containers.

As configurações de conexão deverão ser fornecidas
por variáveis de ambiente.

Credenciais reais não deverão ser versionadas
no repositório Git.

O arquivo .env.example deverá documentar as variáveis
necessárias para a configuração da aplicação.

## Estratégia de testes

As operações de persistência deverão ser verificadas
por testes automatizados.

Inicialmente, os testes de integração utilizarão
o PostgreSQL local de desenvolvimento.

Os testes transacionais deverão utilizar rollback
para evitar a permanência de registros fictícios.

Deverão ser verificadas:

- Execução das migrations.
- Compatibilidade entre entidades e tabelas.
- Persistência e recuperação de informações.
- Restrições de unicidade.
- Restrições de integridade.
- Comportamento diante de operações inválidas.

Futuramente, poderá ser adotado o Testcontainers
para proporcionar ambientes de testes isolados
e reproduzíveis.

## Alternativas consideradas

- Gerenciamento manual da estrutura do banco.
- Geração automática de tabelas pelo Hibernate.
- Versionamento de migrations com Liquibase.
- Versionamento de migrations com Flyway.

## Justificativa

O Flyway foi escolhido por proporcionar:

- Simplicidade de implementação.
- Versionamento utilizando arquivos SQL.
- Rastreabilidade das alterações estruturais.
- Integração com Spring Boot.
- Facilidade de revisão por meio de Pull Requests.
- Padronização dos ambientes.
- Aprendizado de SQL e modelagem de dados pelos alunos.

## Consequências

### Positivas

- Histórico versionado das alterações.
- Maior previsibilidade das implantações.
- Redução de inconsistências entre ambientes.
- Controle sobre a evolução do banco de dados.
- Facilidade de auditoria.
- Independência entre migrations e entidades Java.
- Maior segurança na manutenção dos dados.

### Negativas

- Necessidade de criar migrations para alterações
  estruturais.
- Necessidade de conhecimento de SQL.
- Maior responsabilidade na revisão de alterações.
- Necessidade de planejamento para alterações
  que envolvam dados existentes.
- Estratégias de recuperação e backup deverão ser
  estabelecidas antes da implantação em produção.

## Tecnologias utilizadas

- PostgreSQL 18
- Flyway
- Hibernate
- Spring Data JPA
- Docker
- Docker Compose
- DBeaver
- Git

## Referências

https://www.postgresql.org/docs/

https://documentation.red-gate.com/flyway

https://hibernate.org/orm/documentation/

https://spring.io/projects/spring-data-jpa

