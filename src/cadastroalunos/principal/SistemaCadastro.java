package cadastroalunos.principal;

import cadastroalunos.modelo.Aluno;
import cadastroalunos.servico.ServicoAluno;

import java.util.ArrayList;
import java.util.Scanner;

/*
 * Classe principal do Sistema de Cadastro de Alunos.
 *
 * Essa é a classe que o usuário interage. Ela tem um menu
 * no console para o usuário escolher o que quer fazer.
 *
 * A lógica de negócio fica no ServicoAluno, aqui só tem
 * a parte de interface com o usuário (entrada e saída).
 */
public class SistemaCadastro {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ServicoAluno servico = new ServicoAluno();

        // Cadastrando alguns alunos de exemplo para teste
        cadastrarAlunosExemplo(servico);

        int opcao = -1;

        System.out.println("========================================");
        System.out.println("   SISTEMA DE CADASTRO DE ALUNOS");
        System.out.println("========================================");

        while (opcao != 0) {

            exibirMenu();

            System.out.print("Escolha uma opção: ");

            // Tratamento de erro caso o usuário digite algo que não é número
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido!");
                continue;
            }

            System.out.println(); // Pula uma linha pra ficar mais bonito

            switch (opcao) {
                case 1:
                    cadastrarAluno(scanner, servico);
                    break;
                case 2:
                    buscarPorMatricula(scanner, servico);
                    break;
                case 3:
                    buscarPorNome(scanner, servico);
                    break;
                case 4:
                    servico.listarTodosOrdenados();
                    break;
                case 5:
                    servico.listarPorCurso();
                    break;
                case 6:
                    atualizarAluno(scanner, servico);
                    break;
                case 7:
                    removerAluno(scanner, servico);
                    break;
                case 8:
                    servico.exibirHistorico();
                    break;
                case 0:
                    System.out.println("Saindo do sistema... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

            System.out.println(); // Espaço entre as operações
        }

        scanner.close();
    }

    /*
     * Exibe o menu de opções no console.
     */
    private static void exibirMenu() {
        System.out.println("--------- MENU ---------");
        System.out.println("1. Cadastrar aluno");
        System.out.println("2. Buscar por matrícula");
        System.out.println("3. Buscar por nome");
        System.out.println("4. Listar todos (ordenado)");
        System.out.println("5. Listar por curso");
        System.out.println("6. Atualizar aluno");
        System.out.println("7. Remover aluno");
        System.out.println("8. Ver histórico");
        System.out.println("0. Sair");
        System.out.println("------------------------");
    }

    /*
     * Método para cadastrar um novo aluno, lendo os dados do teclado.
     */
    private static void cadastrarAluno(Scanner scanner, ServicoAluno servico) {
        System.out.println("--- CADASTRAR ALUNO ---");

        System.out.print("Matrícula: ");
        int matricula;
        try {
            matricula = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Matrícula inválida!");
            return;
        }

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Curso: ");
        String curso = scanner.nextLine();

        System.out.print("Média: ");
        double media;
        try {
            media = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Média inválida!");
            return;
        }

        Aluno aluno = new Aluno(matricula, nome, curso, media);
        servico.cadastrar(aluno);
    }

    /*
     * Busca um aluno pela matrícula.
     */
    private static void buscarPorMatricula(Scanner scanner, ServicoAluno servico) {
        System.out.println("--- BUSCAR POR MATRÍCULA ---");
        System.out.print("Digite a matrícula: ");

        int matricula;
        try {
            matricula = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Matrícula inválida!");
            return;
        }

        Aluno aluno = servico.buscarPorMatricula(matricula);
        if (aluno != null) {
            System.out.println("Aluno encontrado: " + aluno);
        }
    }

    /*
     * Busca alunos pelo nome (busca parcial).
     */
    private static void buscarPorNome(Scanner scanner, ServicoAluno servico) {
        System.out.println("--- BUSCAR POR NOME ---");
        System.out.print("Digite o nome (ou parte dele): ");
        String nome = scanner.nextLine();

        ArrayList<Aluno> encontrados = servico.buscarPorNome(nome);
        if (!encontrados.isEmpty()) {
            System.out.println("Alunos encontrados:");
            for (Aluno aluno : encontrados) {
                System.out.println("  " + aluno);
            }
        }
    }

    /*
     * Atualiza os dados de um aluno.
     */
    private static void atualizarAluno(Scanner scanner, ServicoAluno servico) {
        System.out.println("--- ATUALIZAR ALUNO ---");
        System.out.print("Digite a matrícula do aluno: ");

        int matricula;
        try {
            matricula = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Matrícula inválida!");
            return;
        }

        // Verifica se existe antes de pedir os novos dados
        Aluno aluno = servico.buscarPorMatricula(matricula);
        if (aluno == null) {
            return;
        }

        System.out.println("Dados atuais: " + aluno);

        System.out.print("Novo nome (ou Enter para manter): ");
        String novoNome = scanner.nextLine();
        if (novoNome.isEmpty()) novoNome = aluno.getNome();

        System.out.print("Novo curso (ou Enter para manter): ");
        String novoCurso = scanner.nextLine();
        if (novoCurso.isEmpty()) novoCurso = aluno.getCurso();

        System.out.print("Nova média (ou Enter para manter): ");
        String mediaStr = scanner.nextLine();
        double novaMedia = aluno.getMedia();
        if (!mediaStr.isEmpty()) {
            try {
                novaMedia = Double.parseDouble(mediaStr);
            } catch (NumberFormatException e) {
                System.out.println("Média inválida! Mantendo a anterior.");
            }
        }

        servico.atualizar(matricula, novoNome, novoCurso, novaMedia);
    }

    /*
     * Remove um aluno do sistema.
     */
    private static void removerAluno(Scanner scanner, ServicoAluno servico) {
        System.out.println("--- REMOVER ALUNO ---");
        System.out.print("Digite a matrícula do aluno: ");

        int matricula;
        try {
            matricula = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Matrícula inválida!");
            return;
        }

        servico.remover(matricula);
    }

    /*
     * Cadastra alguns alunos de exemplo para facilitar o teste.
     * Assim quando o sistema inicia já tem dados para trabalhar.
     */
    private static void cadastrarAlunosExemplo(ServicoAluno servico) {
        System.out.println(">> Cadastrando alunos de exemplo...\n");

        servico.cadastrar(new Aluno(1001, "Ana Carolina", "ADS", 8.5));
        servico.cadastrar(new Aluno(1002, "Bruno Henrique", "ADS", 7.2));
        servico.cadastrar(new Aluno(1003, "Carla Souza", "Engenharia", 9.0));
        servico.cadastrar(new Aluno(1004, "Diego Ferreira", "ADS", 6.8));
        servico.cadastrar(new Aluno(1005, "Elena Martins", "Engenharia", 8.7));
        servico.cadastrar(new Aluno(1006, "Felipe Costa", "Direito", 7.5));
        servico.cadastrar(new Aluno(1007, "Gabriela Lima", "ADS", 9.2));
        servico.cadastrar(new Aluno(1008, "Henrique Alves", "Direito", 6.5));

        System.out.println("\n>> " + servico.getTotalAlunos() + " alunos cadastrados para teste!\n");
    }
}
