# ADR-001 - Arquitetura de Monólito Modular

## Status

Aceito

## Data

15/12/2026

## Contexto

O SkyHub é uma plataforma de gerenciamento educacional
desenvolvida para a equipe de robótica FTC SkyLanderz,
do SESI Boqueirão.

O sistema necessita de manutenibilidade, escalabilidade,
testabilidade e uma clara separação de responsabilidades.

Além disso, o projeto possui uma finalidade educacional,
possibilitando que os integrantes da equipe desenvolvam
competências relacionadas à engenharia de software e às
boas práticas do mercado de tecnologia.

## Decisão

Adotar a arquitetura de Monólito Modular
(Modular Monolith), utilizando Spring Boot e
Spring Modulith.

A aplicação será organizada em módulos de negócio,
com responsabilidades bem definidas, interfaces
públicas e implementações internas encapsuladas.

As regras arquiteturais serão verificadas por meio
de testes automatizados utilizando o Spring Modulith.

## Alternativas consideradas

- Monólito tradicional em camadas.
- Arquitetura de microsserviços.
- Arquitetura de monólito modular.

## Justificativa

A arquitetura de Monólito Modular foi escolhida
por proporcionar:

- Separação clara das responsabilidades de negócio.
- Redução da complexidade de infraestrutura.
- Simplificação do processo de implantação.
- Facilidade de manutenção e evolução do sistema.
- Verificação automatizada das regras arquiteturais.
- Redução do acoplamento entre os módulos.
- Ambiente adequado ao aprendizado de engenharia
  de software.

## Diretrizes arquiteturais

- Cada módulo deverá possuir responsabilidades
  bem definidas.
- Implementações internas deverão permanecer
  no pacote internal.
- A comunicação entre módulos deverá ocorrer
  por meio de interfaces públicas.
- Dependências circulares deverão ser evitadas.
- As regras arquiteturais deverão ser verificadas
  por testes automatizados.
- A aplicação será implantada inicialmente como
  uma única unidade de software.

## Consequências

### Positivas

- Maior organização do código-fonte.
- Facilidade de manutenção.
- Menor complexidade operacional.
- Facilidade de desenvolvimento local.
- Melhor separação das responsabilidades.
- Possibilidade de evolução gradual da arquitetura.
- Facilidade de integração de novos desenvolvedores.

### Negativas

- Necessidade de disciplina arquitetural.
- Impossibilidade de implantação independente
  dos módulos.
- Necessidade de gerenciamento cuidadoso das
  dependências entre módulos.
- Compartilhamento dos recursos da aplicação
  entre os diferentes módulos.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Modulith
- PostgreSQL
- Maven
- Docker

## Referências

https://spring.io/projects/spring-modulith

https://docs.spring.io/spring-modulith/reference/
