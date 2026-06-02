# Projeto Multiplicidade UML

Este projeto demonstra o uso de **interfaces** em Java e a implementação de múltiplas funcionalidades em uma única classe (`SmartPhone`).  
O objetivo é simular um smartphone que atua como **Reprodutor de música**, **Celular** e **Navegador de internet**.

<img width="1109" height="740" alt="image" src="https://github.com/user-attachments/assets/f4633dea-e9bf-4632-92a5-a0fa5e34c8f7" />

## 📘 Estrutura UML

```text
«interface» Reprodutor
+ tocarMusica(): void
+ pausarMusica(): void
+ selecionarMusica(nome: String): void

«interface» Celular
+ ligar(numero: String): void
+ atender(): void
+ enviarMensagem(numero: String, texto: String): void
+ acessarCorreioVoz(): void

«interface» Navegador
+ exibirPagina(url: String): void
+ novaAba(): void
+ atualizarPagina(): void

SmartPhone
- modelo: String
- numero: String
- caixaPostal: CaixaPostal
+ tocarMusica(): void
+ pausarMusica(): void
+ selecionarMusica(nome: String): void
+ ligar(numero: String): void
+ atender(): void
+ enviarMensagem(numero: String, texto: String): void
+ acessarCorreioVoz(): void
+ exibirPagina(url: String): void
+ novaAba(): void
+ atualizarPagina(): void


