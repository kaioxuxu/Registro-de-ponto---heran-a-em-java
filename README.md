
# 📚 Projeto — Herança  Registro do Ponto

## 👨‍💻 Desenvolvido por
- Kaio Alexsander da Silva de Sá
- Isabela Marques Miletovic

## 🧑‍🏫 Professor
- Prof. Maromo

## 🏫 Disciplina
- Programação Orientada a Objetos (POO)

## 📝 Descrição do Projeto
Este projeto foi desenvolvido como parte da atividade prática da disciplina de **POO** com foco no **conceito de herança** em Java.  
O objetivo é demonstrar a reutilização de código e a especialização de classes através de uma estrutura hierárquica de funcionários.

## 🧱 Estrutura do Projeto
- `models/Gerente.java` — Classe que representa um gerente, herdando atributos e comportamentos da classe base de funcionário.  
- `models/Secretaria.java` — Classe que representa uma secretária.  
- `models/Operador.java` — Classe que representa um operador.  
- `models/RegistroPonto.java` — Classe responsável por registrar as entradas e saídas dos funcionários.  
- `GerenciarControlePonto.java` — Classe principal que executa e testa os registros de ponto dos funcionários.

## 🧠 Conceitos Utilizados
- Herança  
- Encapsulamento  
- Polimorfismo (implícito no uso de `RegistroPonto` com diferentes tipos de funcionários)  
- Manipulação de datas e horas com `LocalDate` e `LocalDateTime`  
- `Thread.sleep()` para simular passagem de tempo entre registros

## 🖥️ Exemplo de Execução
```bash
Registro de ponto:
Gerente João Barbosa registrou entrada em 17/10/2025 20:30:15
Operador Carlos Souza registrou entrada em 17/10/2025 20:30:16
Secretária Maria da Silva registrou entrada em 17/10/2025 20:30:17
...
