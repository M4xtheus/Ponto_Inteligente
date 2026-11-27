# 🅿️ Ponto Inteligente - API e Painel de Embarque

Sistema Fullstack desenvolvido para gerenciar pontos de embarque (vagas de estacionamento/parada) nas proximidades do Senac Nações Unidas. O projeto resolve problemas de congestionamento e organização, permitindo o controle de vagas e chamadas de veículos em tempo real.

<img src="images/tela-inicial.png" alt="Tela do Sistema" width="1200">

## 🔑 Acesso para Teste (Demo)
Para facilitar a avaliação do projeto, você pode utilizar a conta de demonstração abaixo:

- **E-mail:** `teste@gmail.com`
- **Senha:** `123456`

*(Você também pode criar uma nova conta pela tela de registro).*

## 🛠️ Tecnologias Utilizadas
- **Backend:** Java 17, Spring Boot, Spring JDBC, Spring Validation, Spring Security Crypto.
- **Banco de Dados:** MySQL (XAMPP).
- **Frontend:** HTML5, CSS3, JavaScript (Vanilla) consumindo a API.

## 🔒 Segurança e Autenticação
- **Senhas Criptografadas:** As senhas dos usuários não são salvas em texto puro. Utilizamos o **BCrypt** (via Spring Security) para gerar um hash seguro antes de salvar no banco de dados.
- **Controle de Acesso:** O sistema possui telas de Login e Cadastro. O acesso ao painel principal é protegido por sessão (sessionStorage), impedindo que usuários não autenticados acessem as funcionalidades.

## ⚙️ Funcionalidades
- **Cadastro e Login:** Criação de novas contas e autenticação segura de usuários.
- **Status de Vagas:** Visualização em tempo real se uma baia está `LIVRE` ou `OCUPADA`.
- **Registro de Chamadas:** O usuário pode registrar um veículo informando o nome, a placa (com validação de padrão Mercosul) e o tipo de veículo.
- **Ocupação Automática:** Ao registrar uma chamada, o sistema marca a baia correspondente como `OCUPADA` automaticamente.
- **Conclusão e Cancelamento Manual:** As chamadas podem ser finalizadas (o carro embarcou) ou canceladas pelo usuário, liberando a vaga para o próximo.
- **Expiração Automática (Robô de 5 min):** Uma tarefa agendada (`@Scheduled`) no Backend roda em segundo plano a cada minuto. Se uma chamada ficar no status `AGUARDANDO` por mais de 5 minutos, o sistema cancela a chamada e libera a vaga sozinho, evitando que o local fique preso.
- **Histórico:** Todas as ações ficam registradas no banco de dados com data e hora (Soft Delete).

## 🚀 Como rodar o projeto localmente

### 1. Pré-requisitos
- Ter o **Java 17+** instalado.
- Ter o **MySQL** (ou XAMPP) instalado e rodando na porta 3306.

### 2. Configurar o Banco de Dados
1. Abra o phpMyAdmin e crie um banco de dados chamado `ponto_inteligente`.
2. Importe o arquivo `ponto_inteligente.sql` (localizado em `src/main/resources`).
3. *Nota: O script já contém a estrutura atualizada, sem a tabela de avaliações e com as chaves estrangeiras configuradas.*

### 3. Rodar a Aplicação
1. Abra o projeto no VS Code (ou IntelliJ).
2. Verifique o arquivo `src/main/resources/application.properties` e insira a sua senha do MySQL (se houver).
3. Execute a classe `PontoInteligenteApplication.java`.
4. O servidor iniciará na porta `8080`.

### 4. Acessar o Frontend
Abra o seu navegador e acesse:
👉 **http://localhost:8080/login.html**
*(Você pode criar uma nova conta na tela de cadastro ou usar a conta de teste informada acima).*

## 📌 Endpoints da API (Para testes no Postman/Insomnia)
- `POST /api/v1/auth/login` - Autentica um usuário.
- `POST /api/v1/auth/registro` - Cria um novo usuário.
- `GET /api/v1/spots` - Lista todas as vagas e seus status.
- `PATCH /api/v1/spots/{id}/status` - Altera o status manualmente (admin).
- `POST /api/v1/boarding-calls` - Registra uma nova chamada.
- `PATCH /api/v1/boarding-calls/{id}/conclude` - Finaliza uma chamada.
- `PATCH /api/v1/boarding-calls/{id}/cancel` - Cancela uma chamada.

---
Desenvolvido como projeto acadêmico e de portfólio.
