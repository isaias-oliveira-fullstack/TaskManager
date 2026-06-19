package app;

import controller.TaskManager;
import model.Tarefa;
import model.TarefaPrioritaria;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
            System.out.println("1. Criar nova tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Marcar tarefa como concluída");
            System.out.println("4. Remover tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            try {

                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:

                        System.out.print("Título da tarefa: ");
                        String titulo = scanner.nextLine();

                        System.out.print("É prioritária? (s/n): ");
                        String resposta = scanner.nextLine();

                        if (resposta.equalsIgnoreCase("s")) {
                            manager.adicionarTarefa(
                                new TarefaPrioritaria(titulo)
                            );
                        } else {
                            manager.adicionarTarefa(
                                new Tarefa(titulo)
                            );
                        }

                        System.out.println("Tarefa adicionada!");
                        break;

                    case 2:
                        manager.listarTarefas();
                        break;

                    case 3:

                        manager.listarTarefas();

                        System.out.print("Número da tarefa: ");
                        int concluir = Integer.parseInt(scanner.nextLine());

                        manager.concluirTarefa(concluir - 1);
                        break;

                    case 4:

                        manager.listarTarefas();

                        System.out.print("Número da tarefa: ");
                        int remover = Integer.parseInt(scanner.nextLine());

                        manager.removerTarefa(remover - 1);
                        break;

                    case 5:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números.");
            }
        }

        scanner.close();
    }
}