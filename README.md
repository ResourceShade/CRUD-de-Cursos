# Curso Web

Aplicação Web desenvolvida com Spring Boot e Thymeleaf para gerenciamento de cursos, integrada a uma API REST externa responsável pelas operações de persistência.

## Sobre o Projeto

O projeto foi criado com o objetivo de praticar conceitos modernos do ecossistema Java utilizando:

* Spring Boot
* Spring MVC
* Thymeleaf
* RestTemplate
* Consumo de API REST
* Arquitetura em camadas
* Integração entre aplicações
* Operações CRUD
* Toggle de status com PATCH

A aplicação funciona como um cliente web responsável pela interface visual e comunicação com a API principal.

---

# Arquitetura do Sistema

O sistema foi dividido em dois projetos separados:

## 1. Curso Web

Responsável por:

* Interface visual
* Renderização HTML com Thymeleaf
* Formulários
* Navegação entre páginas
* Consumo da API REST

## 2. API de Curso

Responsável por:

* Regras de negócio
* Persistência dos dados
* Operações CRUD
* Endpoints REST
* Banco de dados

---

# IMPORTANTE

## A aplicação NÃO funciona sozinha

Para o sistema funcionar corretamente, é obrigatório executar também o projeto:

## API de Curso

A aplicação web depende diretamente da API para buscar, criar, alterar e deletar cursos.

Sem a API rodando, as requisições irão retornar erro.

---

# Funcionalidades

## Listagem de cursos

Exibe todos os cursos cadastrados.

---

## Cadastro de cursos

Permite cadastrar novos cursos.

Campos utilizados:

* Nome
* Categoria
* Professor

---

## Visualização de detalhes

Permite visualizar informações individuais de um curso.

---

## Exclusão de cursos

Permite remover cursos cadastrados.

---

## Alteração de status

Permite ativar ou desativar cursos utilizando requisição PATCH.

---

# Tecnologias Utilizadas

## Backend

* Java
* Spring Boot 3
* Spring MVC
* RestTemplate
* Apache HttpClient 5

## Frontend

* Thymeleaf
* HTML5
* CSS3

---

# Estrutura do Projeto

```text
src/main/java
│
├── client
│   └── CursoClient
│
├── config
│   └── RestTemplateConfig
│
├── controller
│   └── CursoController
│
├── dto
│   ├── CursoRequestDTO
│   └── CursoResponseDTO
│
├── service
│   └── CursoService
│
└── templates
    └── cursos
        ├── list.html
        ├── form.html
        └── details.html
```

---

# Integração com API

A comunicação entre o projeto Web e a API ocorre através do `RestTemplate`.

Exemplo de operações utilizadas:

* GET
* POST
* DELETE
* PATCH

---

# Como Executar o Projeto

## 1. Clonar os repositórios

Clone:

* Curso Web
* API de Curso

---

## 2. Executar a API primeiro

A API deve estar rodando antes da aplicação web.

Por padrão:

```text
http://localhost:8080
```

---

## 3. Executar o projeto Web

Após iniciar a API, execute a aplicação web.

---

## 4. Acessar no navegador

```text
http://localhost:8081/cursos
```

A porta pode variar dependendo da configuração do projeto.

---

# Endpoints Consumidos

## Listar cursos

```http
GET /cursos
```

## Buscar curso por ID

```http
GET /cursos/{id}
```

## Criar curso

```http
POST /cursos
```

## Deletar curso

```http
DELETE /cursos/{id}
```

## Alterar status

```http
PATCH /cursos/{id}/active
```

---

# Aprendizados do Projeto

Durante o desenvolvimento foram praticados diversos conceitos importantes:

* Integração entre aplicações
* Arquitetura cliente-servidor
* Comunicação HTTP
* Separação de responsabilidades
* Organização em camadas
* Configuração de requisições PATCH
* Uso do Thymeleaf
* Manipulação de DTOs
* Estruturação de controllers e services

---

# Autor

Projeto desenvolvido para fins de estudo e prática com Java e Spring Boot.
