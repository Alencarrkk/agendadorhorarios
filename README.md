# Agendador de Horários API

Uma API REST desenvolvida em **Java** e **Spring Boot** para facilitar o agendamento de serviços. O sistema permite a gestão de horários disponíveis, marcação de consultas ou serviços e controle de clientes de forma eficiente.

---

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3**
* **Spring Data JPA** (Persistência de dados)
* **Lombok** (Produtividade e redução de código boilerplate)
* **H2 Database** (Banco de dados em memória para desenvolvimento)
* **Maven** (Gerenciador de dependências)

---

## ✨ Funcionalidades

* **Cadastro de Clientes:** Gestão de informações básicas para identificação nos agendamentos.
* **Agendamento:**
    * Marcação de horários específicos para serviços.
    * Validação de disponibilidade para evitar conflitos de horários.
    * Listagem de agendamentos por data ou por cliente.
* **Status do Agendamento:** Controle de estados (Confirmado, Pendente, Cancelado).

---

## 🛠 Estrutura do Projeto

O projeto segue a arquitetura multicamadas do Spring:

* **Controller**: Define as rotas da API e lida com as requisições HTTP de agendamento.
* **Model/Entity**: Define os modelos de dados para agendamentos e clientes.
* **Repository**: Interface de abstração para acesso ao banco de dados com JPA.
* **Service**: Camada contendo a lógica de negócio (ex: validação de horários e regras de cancelamento).

---

## 🔒 Segurança e Regras de Negócio

* **Consistência de Dados**: O sistema garante que não existam dois agendamentos sobrepostos para o mesmo profissional ou recurso.
* **Validação de Horários**: Bloqueio de agendamentos em datas passadas ou fora do horário comercial configurado.
* **Integridade**: Relacionamentos entre tabelas via JPA para garantir que cada agendamento esteja corretamente vinculado a um cliente e serviço.
