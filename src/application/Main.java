//2625050009 - Nadia
//2625050019 - Ryan
//2625050004 - Victor

package application;

import entities.Livro;
import services.Acervo;
import services.ControleEmprestimos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Acervo acervo = new Acervo();
        ControleEmprestimos emprestimos = new ControleEmprestimos(acervo);

        int opcao = 0;

        do {
            System.out.println("\n=== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA ===");
            System.out.println("1. Adicionar Novo Livro");
            System.out.println("2. Pesquisar Livro por Título");
            System.out.println("3. Realizar Empréstimo");
            System.out.println("4. Realizar Devolução");
            System.out.println("5. Listar Livros");
            System.out.println("6. Excluir Livro");
            System.out.println("7. Sair do Sistema");
            System.out.print("Escolha uma opção: ");

            if (!sc.hasNextInt()) {
                System.out.println("Por favor, digite um número válido.");
                sc.nextLine();
                continue;
            }

            opcao = sc.nextInt();
            sc.nextLine(); // limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Título do livro: ");
                    String tituloAdd = sc.nextLine();
                    System.out.print("Autor do livro: ");
                    String autorAdd = sc.nextLine();

                    if (!campoValido(tituloAdd) || !campoValido(autorAdd)) {
                        System.out.println("Por favor, preencha todos os campos obrigatórios.");
                    } else {
                        acervo.adicionarLivro(tituloAdd.trim(), autorAdd.trim());
                    }
                    break;

                case 2:
                    System.out.print("Digite o título para pesquisar: ");
                    String tituloBusca = sc.nextLine();

                    if (!campoValido(tituloBusca)) {
                        System.out.println("Por favor, preencha todos os campos obrigatórios.");
                    } else {
                        Livro livroEncontrado = acervo.buscarPorTitulo(tituloBusca.trim());
                        if (livroEncontrado != null) {
                            System.out.println(livroEncontrado);
                        } else {
                            System.out.println("Livro não encontrado.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Título do livro para empréstimo: ");
                    String tituloEmp = sc.nextLine();
                    System.out.print("Nome do usuário (locatário): ");
                    String nomeUsuario = sc.nextLine();

                    if (!campoValido(tituloEmp) || !campoValido(nomeUsuario)) {
                        System.out.println("Por favor, preencha todos os campos obrigatórios.");
                    } else {
                        emprestimos.realizarEmprestimo(tituloEmp.trim(), nomeUsuario.trim());
                    }
                    break;

                case 4:
                    System.out.print("Título do livro para devolução: ");
                    String tituloDev = sc.nextLine();

                    if (!campoValido(tituloDev)) {
                        System.out.println("Por favor, preencha todos os campos obrigatórios.");
                        break;
                    }

                    System.out.print("Quantos dias se passaram desde o empréstimo? ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Número de dias inválido.");
                        sc.nextLine();
                        break;
                    }
                    int diasPassados = sc.nextInt();
                    sc.nextLine();

                    emprestimos.realizarDevolucao(tituloDev.trim(), diasPassados);
                    break;

                case 5:
                    System.out.println("\n--- Listar Livros ---");
                    System.out.println("1. Todos");
                    System.out.println("2. Disponíveis");
                    System.out.println("3. Por Autor");
                    System.out.print("Escolha uma opção: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Opção inválida.");
                        sc.nextLine();
                        break;
                    }
                    int subOpcao = sc.nextInt();
                    sc.nextLine();

                    switch (subOpcao) {
                        case 1:
                            acervo.listarTodos();
                            break;
                        case 2:
                            acervo.listarDisponiveis();
                            break;
                        case 3:
                            System.out.print("Digite o nome do autor: ");
                            String autorBusca = sc.nextLine();
                            if (!campoValido(autorBusca)) {
                                System.out.println("Por favor, preencha todos os campos obrigatórios.");
                            } else {
                                acervo.listarPorAutor(autorBusca.trim());
                            }
                            break;
                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;

                case 6:
                    System.out.print("Título do livro a excluir: ");
                    String tituloExc = sc.nextLine();

                    if (!campoValido(tituloExc)) {
                        System.out.println("Por favor, preencha todos os campos obrigatórios.");
                    } else {
                        acervo.excluirLivro(tituloExc.trim());
                    }
                    break;

                case 7:
                    System.out.println("Saindo do sistema. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 7);

        sc.close();
    }

    private static boolean campoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}
