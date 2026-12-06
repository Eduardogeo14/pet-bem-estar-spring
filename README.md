# Pet Bem-Estar - Sistema de Gestão 🐾

Projeto desenvolvido para a disciplina de Programação para Web I. O sistema permite o cadastro de tutores, bichos, atendimentos e conta com uma agenda diária (Dashboard) para facilitar a rotina do petshop.

## 👨‍💻 Autor
**Eduardo Ibargoyen** - Matrícula: 2025020517

## 🛠 Tecnologias Utilizadas
* Java 17
* Spring Boot
* Spring Data JPA / Hibernate
* Thymeleaf
* MySQL
* HTML / CSS

## 🗄️ Banco de Dados e Como Rodar o Projeto
O projeto utiliza o banco de dados MySQL chamado `petbemestar_spring`.
1. Certifique-se de que o MySQL está rodando na porta 3306 (pode ser via XAMPP ou instalação local).
2. As credenciais de acesso estão configuradas no arquivo `src/main/resources/application.properties`. (O banco é criado automaticamente na primeira execução e as tabelas são geradas pelo Hibernate).
3. Importe o projeto como um Maven Project na sua IDE (Eclipse, IntelliJ ou VS Code).
4. Aguarde o download das dependências do Maven.
5. Execute a classe principal `PetbemestarApplication.java`.
6. Acesse o sistema no navegador: `http://localhost:8080/`.

## ⚙️ Arquitetura e Regras de Negócio (N2)
Nesta etapa, o sistema foi estruturado com uma **camada de serviços** (Services) para isolar as regras de negócio dos Controllers.
* **Integridade Referencial:** O sistema impede que um tutor com bichos seja removido. A regra é validada no `TutorService` antes de acionar o banco, lançando uma exceção amigável que é exibida na tela.
* **Um telefone, um cliente:** O sistema valida se o telefone já pertence a outro tutor no cadastro e na edição.
* **Autenticação:** Páginas de login e cadastro com senhas criptografadas via BCrypt. Um Interceptor protege as rotas, exigindo autenticação.
* **Identidade Visual:** Aplicação da paleta de cores (verde, laranja e fundo creme) e logo do Pet Bem-Estar em todas as páginas.

## 🚀 O que foi feito na N3
### Item 1: Os Atendimentos
Cadastro completo de atendimentos com select de bichos, tipo de serviço (enum), data/hora e valor. Listagem com o nome do bicho, edição e alteração de situação (Marcado, Realizado, Desmarcado, Faltou). Todas as operações passam pela camada de serviço (`AtendimentoService`).

### Item 2: As Regras de Horário
Validação no `AtendimentoService` impedindo choque de horário (não pode haver dois atendimentos no mesmo dia e hora, a menos que o anterior esteja desmarcado) e restringindo consultas veterinárias apenas para terças, quintas e sábados.

### Item 3: Histórico e Faturamento
* **Histórico:** Na lista de bichos, o nome leva a uma página com o histórico de atendimentos ordenado do mais recente para o mais antigo (via JPQL no DAO).
* **Faturamento:** Página com o total arrecadado no mês (com filtro para escolher o mês/ano), somando apenas os atendimentos com situação "Realizado" (via JPQL no DAO).

### ⭐ Item 4: Funcionalidade Extra - Agenda de Hoje (Dashboard)
* **O que foi feito:** Criação de uma página inicial (Home) que funciona como uma Agenda de Hoje. Ela exibe cards com o total de atendimentos do dia, quantos foram realizados, faltas, desmarcados e o faturamento diário. Abaixo, uma lista dos agendamentos do dia com botões de ação rápida (Realizado, Faltou, Desmarcar) para alterar a situação com um único clique.
* **Por que ajuda a Marlene:** Facilita a rotina no balcão, pois ela não precisa entrar na tela de edição completa apenas para avisar que o bicho foi atendido ou que faltou. Além disso, o faturamento do dia e as notificações dão uma visão rápida de como está o movimento do petshop.
