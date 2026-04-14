import java.util.Scanner;

/*
 * Classe Main - Ponto de entrada do projeto.
 *
 * Essa classe serve como um menu central para executar
 * todos os exemplos práticos e o sistema de cadastro.
 *
 * Para rodar cada exemplo individualmente, basta executar
 * a classe main de cada um diretamente.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println("================================================");
        System.out.println("  TRABALHO - JAVA COLLECTIONS FRAMEWORK");
        System.out.println("  Estrutura de Dados - 3º Período ADS");
        System.out.println("================================================");

        while (opcao != 0) {

            System.out.println("\n---------- MENU PRINCIPAL ----------");
            System.out.println("  EXEMPLOS PRÁTICOS:");
            System.out.println("  1. ArrayList");
            System.out.println("  2. LinkedList");
            System.out.println("  3. HashSet");
            System.out.println("  4. TreeSet");
            System.out.println("  5. HashMap");
            System.out.println("  6. TreeMap");
            System.out.println("");
            System.out.println("  SISTEMA:");
            System.out.println("  7. Sistema de Cadastro de Alunos");
            System.out.println("");
            System.out.println("  0. Sair");
            System.out.println("------------------------------------");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
                continue;
            }

            System.out.println();

            switch (opcao) {
                case 1:
                    exemplos.listas.ExemploArrayList.main(args);
                    break;
                case 2:
                    exemplos.listas.ExemploLinkedList.main(args);
                    break;
                case 3:
                    exemplos.conjuntos.ExemploHashSet.main(args);
                    break;
                case 4:
                    exemplos.conjuntos.ExemploTreeSet.main(args);
                    break;
                case 5:
                    exemplos.mapas.ExemploHashMap.main(args);
                    break;
                case 6:
                    exemplos.mapas.ExemploTreeMap.main(args);
                    break;
                case 7:
                    cadastroalunos.principal.SistemaCadastro.main(args);
                    break;
                case 0:
                    System.out.println("Encerrando... Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}