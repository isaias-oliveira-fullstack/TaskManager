# TaskManager - Gerenciador de Tarefas em Java

![Java](https://img.shields.io/badge/Java-17+-orange)
![POO](https://img.shields.io/badge/POO-Orienta%C3%A7%C3%A3o%20a%20Objetos-blue)
![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-success)
![Console](https://img.shields.io/badge/Aplica%C3%A7%C3%A3o-Console-lightgrey)
![ArrayList](https://img.shields.io/badge/Collections-ArrayList-yellow)
![Exceptions](https://img.shields.io/badge/Tratamento-Exce%C3%A7%C3%B5es-red)

## Descrição

O **TaskManager** é uma aplicação desenvolvida em Java para gerenciamento de tarefas via console. O projeto foi criado com o objetivo de aplicar os principais conceitos estudados no módulo inicial de Programação Orientada a Objetos (POO), utilizando estruturas de controle, coleções com ArrayList, tratamento de exceções e organização modular do código em pacotes.

O sistema permite que o usuário cadastre tarefas, visualize todas as tarefas cadastradas, marque tarefas como concluídas e remova tarefas da lista, tudo através de um menu interativo executado no terminal.

Este projeto foi desenvolvido como atividade prática da Unidade 3 do curso Capacita Brasil (iRede) - Desenvolvimento Java.

## Informações do Aluno

- **Nome Completo:** Francisco Isaías Oliveira de Sousa
- **Matrícula:** Capacita Brasil (iRede) - Desenvolvimento Java
- **Data da Entrega:** 18/06/2026

## Objetivos do Projeto

- Aplicar conceitos fundamentais da linguagem Java.
- Desenvolver um sistema orientado a objetos.
- Utilizar listas dinâmicas com ArrayList.
- Implementar tratamento de exceções.
- Organizar o projeto em pacotes.
- Praticar estruturas de decisão e repetição.
- Simular um sistema real de gerenciamento de tarefas.

## Funcionalidades

- Criar novas tarefas.
- Criar tarefas prioritárias.
- Listar tarefas cadastradas.
- Marcar tarefas como concluídas.
- Remover tarefas.
- Menu interativo em loop.
- Tratamento de entradas inválidas.

## Tecnologias Utilizadas

- Java 17+
- Programação Orientada a Objetos (POO)
- ArrayList
- Scanner
- Tratamento de Exceções
- Estruturas Condicionais
- Estruturas de Repetição

## Conceitos Aplicados

### Encapsulamento

Os atributos das classes são privados e acessados através de métodos apropriados.

### Herança

A classe `TarefaPrioritaria` herda características da classe `Tarefa`.

### Polimorfismo

Objetos de `TarefaPrioritaria` são armazenados e manipulados como objetos do tipo `Tarefa`.

### Classes e Objetos

Foram criadas classes específicas para representar entidades do sistema e suas responsabilidades.

## Estrutura do Projeto

```text
taskmanager/
├── app/
│   └── Main.java
│
├── controller/
│   └── TaskManager.java
│
├── exceptions/
│   └── EntradaInvalidaException.java
│
├── model/
│   ├── Tarefa.java
│   └── TarefaPrioritaria.java
│
├── .gitignore
├── LICENSE
└── README.md
```

## Descrição dos Pacotes

### app

Contém a classe principal responsável pela execução da aplicação e exibição do menu.

#### Main.java

- Inicializa o sistema.
- Exibe o menu principal.
- Recebe as entradas do usuário.
- Chama os métodos do controlador.

### controller

Responsável pela lógica de gerenciamento das tarefas.

#### TaskManager.java

Métodos implementados:

- `adicionarTarefa()`
- `listarTarefas()`
- `concluirTarefa()`
- `removerTarefa()`

### model

Contém as classes que representam os objetos do sistema.

#### Tarefa.java

Representa uma tarefa comum.

**Atributos:**

- titulo
- concluida

**Métodos:**

- getTitulo()
- isConcluida()
- concluir()
- toString()

#### TarefaPrioritaria.java

Representa uma tarefa com prioridade elevada.

Herda da classe:

- Tarefa

### exceptions

Contém exceções personalizadas utilizadas pelo sistema.

#### EntradaInvalidaException.java

Responsável por tratar entradas incorretas informadas pelo usuário.

## Exemplo de Uso

### Menu Principal

```text
===== GERENCIADOR DE TAREFAS =====

1. Criar nova tarefa
2. Listar tarefas
3. Marcar tarefa como concluida
4. Remover tarefa
5. Sair

Escolha uma opcao:
```

### Cadastro de Tarefa

```text
Titulo da tarefa: Estudar Java

E prioritária? (s/n): s

Tarefa adicionada!
```

### Listagem

```text
1 - [PRIORIDADE] [ ] Estudar Java
```

### Conclusão

```text
1 - [PRIORIDADE] [ ] Estudar Java

Numero da tarefa: 1

Tarefa concluida!
```

### Resultado

```text
1 - [PRIORIDADE] [✓] Estudar Java
```

## Tratamento de Exceções

O sistema utiliza blocos `try/catch` para evitar falhas durante a execução quando o usuário informa valores inválidos.

Exemplo:

```java
try {
    opcao = Integer.parseInt(scanner.nextLine());
} catch (NumberFormatException e) {
    System.out.println("Digite apenas numeros.");
}
```

## Como Executar o Projeto

### Pré-requisitos

Antes de executar o sistema, verifique se possui os seguintes requisitos instalados:

- Java JDK 17 ou superior
- Terminal (CMD, PowerShell ou Terminal Linux)
- IDE opcional (VS Code, IntelliJ IDEA ou Eclipse)

### Verificando a Instalação do Java

Abra o terminal e execute:

```bash
java -version
```

ou

```bash
javac -version
```

Se o Java estiver instalado corretamente, será exibida uma saída semelhante a:

```text
java version "17.0.x"
```

### Passo 1 - Abrir o Projeto

Abra o terminal na pasta raiz do projeto:

```bash
cd taskmanager
```

### Passo 2 - Compilar o Projeto

Compile todos os arquivos Java:

```bash
javac app/Main.java controller/TaskManager.java model/Tarefa.java model/TarefaPrioritaria.java exceptions/EntradaInvalidaException.java
```

Se não houver mensagens de erro, a compilação foi realizada com sucesso.

### Passo 3 - Executar o Sistema

Execute o programa com o comando:

```bash
java app.Main
```

### Passo 4 - Utilizar o Sistema

Ao iniciar, será exibido o seguinte menu:

```text
===== GERENCIADOR DE TAREFAS =====

1. Criar nova tarefa
2. Listar tarefas
3. Marcar tarefa como concluida
4. Remover tarefa
5. Sair

Escolha uma opcao:
```

### Exemplo de Utilização

#### Criando uma tarefa

Digite:

```text
1
```

Informe o título:

```text
Estudar Java
```

Defina se a tarefa é prioritária:

```text
s
```

Resultado:

```text
Tarefa adicionada!
```

#### Listando tarefas

Digite:

```text
2
```

Resultado esperado:

```text
1 - [PRIORIDADE] [ ] Estudar Java
```

#### Concluindo uma tarefa

Digite:

```text
3
```

Informe o número da tarefa:

```text
1
```

Resultado:

```text
Tarefa concluida!
```

#### Verificando a conclusão

Digite:

```text
2
```

Resultado esperado:

```text
1 - [PRIORIDADE] [✓] Estudar Java
```

#### Removendo uma tarefa

Digite:

```text
4
```

Informe o número da tarefa:

```text
1
```

Resultado:

```text
Tarefa removida!
```

#### Encerrando o sistema

Digite:

```text
5
```

Resultado:

```text
Encerrando sistema...
```

### Possíveis Problemas

#### Caracteres estranhos nos acentos

Caso apareçam caracteres como:

```text
op├º├úo
conclu├¡da
```

Execute o comando abaixo antes de iniciar o programa:

```cmd
chcp 65001
```

Em seguida execute novamente:

```bash
java app.Main
```

Outra alternativa é salvar todos os arquivos do projeto utilizando a codificação UTF-8.

## Critérios Atendidos da Atividade

| Requisito | Status |
|------------|---------|
| Classes e Objetos | ✅ |
| Encapsulamento | ✅ |
| Herança | ✅ |
| Polimorfismo | ✅ |
| ArrayList | ✅ |
| Scanner | ✅ |
| Estruturas Condicionais | ✅ |
| Estruturas de Repetição | ✅ |
| Tratamento de Exceções | ✅ |
| Organização em Pacotes | ✅ |
| Aplicação Console | ✅ |

## Possíveis Melhorias Futuras

- Persistência de dados em arquivos.
- Integração com banco de dados.
- Interface gráfica com JavaFX.
- API REST com Spring Boot.
- Sistema de categorias.
- Datas de vencimento das tarefas.
- Filtros e pesquisa de tarefas.

## Conclusão

O **TaskManager** foi desenvolvido para cumprir os critérios da atividade prática da Unidade 3 do curso **Capacita Brasil (iRede) - Desenvolvimento Java**, demonstrando o uso de conceitos de Programação Orientada a Objetos (POO) em Java.

## Contribuição

Se quiser contribuir com feedback ou sugestões, fique à vontade para abrir uma **[Issue](https://github.com/isaias-oliveira-fullstack/TaskManager/issues)** ou **[enviar ideias](https://github.com/isaias-oliveira-fullstack/TaskManager/pulls)**. 

## Licença

Este projeto está licenciado sob a **Licença MIT**.

Veja o arquivo **[LICENSE](./LICENSE)** para mais detalhes.

## Autor

Projeto desenvolvido por **Isaias Oliveira**.  
Conecte-se comigo no **[in/isaias-oliveira-dev](https://www.linkedin.com/in/isaias-oliveira-dev/)**