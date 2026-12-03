# Pet Bem-Estar - Sistema de Gestão

Projeto desenvolvido para a disciplina de Programação para Web I. O sistema permite o cadastro de tutores, bichos, atendimentos e conta com uma agenda diária para facilitar a rotina do petshop.

## Tecnologias Utilizadas
- Java / Spring Boot
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML / CSS

## Como Rodar o Projeto
1. Banco de Dados:
   - O projeto utiliza o banco de dados MySQL chamado petbemestar_spring.
   - Certifique-se de que o MySQL está rodando (pode ser via XAMPP ou instalação local).
   - As credenciais de acesso estão configuradas no arquivo src/main/resources/application.properties.

2. Execução:
   - Importe o projeto como um Maven Project na sua IDE (Eclipse, IntelliJ ou VS Code).
   - Aguarde o download das dependências do Maven.
   - Execute a classe principal PetbemestarApplication.java.
   - Acesse o sistema no navegador: http://localhost:8080/.

## O que foi feito em cada item da N3

- Item 1 (Os atendimentos): Cadastro completo de atendimentos com select de bichos, tipo de serviço (enum), data/hora e valor. Listagem com o nome do bicho, edição e alteração de situação (Marcado, Realizado, Desmarcado, Faltou). Tudo passando pela camada de serviço.

- Item 2 (As regras de horário): Validação no AtendimentoService impedindo choque de horário (a menos que o outro esteja desmarcado) e restringindo consultas apenas para terças, quintas e sábados.

- Item 3 (Histórico e Faturamento): 
  - Histórico: Na lista de bichos, o nome leva a uma página com o histórico de atendimentos ordenado do mais recente para o mais antigo (via JPQL no DAO).
  - Faturamento: Página com o total arrecadado no mês (com filtro para escolher o mês/ano), somando apenas os atendimentos Realizados (via JPQL no DAO).

- Item 4 (Funcionalidade Extra - Agenda de Hoje): 
  - O que foi feito: Criação de uma página inicial (Home) que funciona como uma Agenda de Hoje. Ela exibe cards com o total de atendimentos do dia, quantos foram realizados, faltas, desmarcados e o faturamento diário. Abaixo, uma lista dos agendamentos do dia com botões de ação rápida (Realizado, Faltou, Desmarcar) para alterar a situação com um único clique.
  - Por que ajuda a Marlene: Facilita a rotina no balcão, pois ela não precisa entrar na tela de edição completa apenas para avisar que o bicho foi atendido ou que faltou. Além disso, o faturamento do dia e as notificações dão uma visão rápida de como está o movimento do petshop.

## Autor
Seu Nome Completo - Sua Matrícula
