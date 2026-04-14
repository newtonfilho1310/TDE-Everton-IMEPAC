package cadastroalunos.servico;

import cadastroalunos.modelo.Aluno;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeSet;
import java.util.Map;

/*
 * Classe de Serviço do sistema de cadastro de alunos.
 *
 * Aqui é onde fica toda a lógica do sistema.
 * Decidi usar TRÊS estruturas diferentes para mostrar como cada uma
 * pode ser útil em um cenário real:
 *
 * 1) HashMap<Integer, Aluno> - para buscar alunos pela matrícula de forma rápida.
 *    Usei HashMap porque a busca por chave é O(1), ou seja, instantânea.
 *    A matrícula é a chave perfeita porque é única para cada aluno.
 *
 * 2) TreeSet<Aluno> - para manter os alunos sempre ordenados pelo nome.
 *    Usei TreeSet porque ele ordena automaticamente e não permite duplicatas.
 *    Como o Aluno implementa Comparable, ele compara pelo nome.
 *
 * 3) ArrayList<String> - para guardar um log/histórico das operações realizadas.
 *    Usei ArrayList porque o histórico precisa manter a ordem de inserção
 *    e eu posso querer acessar por índice (qual foi a 5ª operação?).
 */
public class ServicoAluno {

    // HashMap para busca rápida por matrícula
    private HashMap<Integer, Aluno> alunosPorMatricula;

    // TreeSet para manter os alunos em ordem alfabética
    private TreeSet<Aluno> alunosOrdenados;

    // ArrayList para guardar o histórico de operações
    private ArrayList<String> historico;

    // Construtor
    public ServicoAluno() {
        this.alunosPorMatricula = new HashMap<>();
        this.alunosOrdenados = new TreeSet<>();
        this.historico = new ArrayList<>();
    }

    /*
     * Cadastrar um novo aluno.
     * Retorna true se cadastrou com sucesso, false se a matrícula já existe.
     */
    public boolean cadastrar(Aluno aluno) {
        // Verifica se a matrícula já existe no HashMap
        if (alunosPorMatricula.containsKey(aluno.getMatricula())) {
            System.out.println("ERRO: Matrícula " + aluno.getMatricula() + " já está cadastrada!");
            return false;
        }

        // Adiciona no HashMap (busca rápida por matrícula)
        alunosPorMatricula.put(aluno.getMatricula(), aluno);

        // Adiciona no TreeSet (mantém ordenado pelo nome)
        alunosOrdenados.add(aluno);

        // Registra no histórico
        historico.add("CADASTRO: Aluno " + aluno.getNome() + " (Mat: " + aluno.getMatricula() + ")");

        System.out.println("Aluno " + aluno.getNome() + " cadastrado com sucesso!");
        return true;
    }

    /*
     * Buscar um aluno pela matrícula.
     * Uso o HashMap aqui porque a busca por chave é muito rápida (O(1)).
     */
    public Aluno buscarPorMatricula(int matricula) {
        Aluno aluno = alunosPorMatricula.get(matricula);

        if (aluno == null) {
            System.out.println("Aluno com matrícula " + matricula + " não encontrado.");
        }

        return aluno;
    }

    /*
     * Buscar alunos pelo nome.
     * Aqui preciso percorrer todos os alunos, então uso o ArrayList
     * que é bom para iteração.
     */
    public ArrayList<Aluno> buscarPorNome(String nome) {
        ArrayList<Aluno> encontrados = new ArrayList<>();

        for (Aluno aluno : alunosOrdenados) {
            // Usando toLowerCase pra busca ser case-insensitive
            if (aluno.getNome().toLowerCase().contains(nome.toLowerCase())) {
                encontrados.add(aluno);
            }
        }

        if (encontrados.isEmpty()) {
            System.out.println("Nenhum aluno encontrado com o nome '" + nome + "'.");
        }

        return encontrados;
    }

    /*
     * Remover um aluno pela matrícula.
     * Preciso remover das duas estruturas (HashMap e TreeSet).
     */
    public boolean remover(int matricula) {
        Aluno aluno = alunosPorMatricula.get(matricula);

        if (aluno == null) {
            System.out.println("ERRO: Matrícula " + matricula + " não encontrada!");
            return false;
        }

        // Remove do HashMap
        alunosPorMatricula.remove(matricula);

        // Remove do TreeSet
        alunosOrdenados.remove(aluno);

        // Registra no histórico
        historico.add("REMOÇÃO: Aluno " + aluno.getNome() + " (Mat: " + matricula + ")");

        System.out.println("Aluno " + aluno.getNome() + " removido com sucesso!");
        return true;
    }

    /*
     * Atualizar os dados de um aluno.
     * Como o TreeSet usa comparação, preciso remover e adicionar novamente
     * caso o nome mude (senão a ordenação fica errada).
     */
    public boolean atualizar(int matricula, String novoNome, String novoCurso, double novaMedia) {
        Aluno aluno = alunosPorMatricula.get(matricula);

        if (aluno == null) {
            System.out.println("ERRO: Matrícula " + matricula + " não encontrada!");
            return false;
        }

        // Remove do TreeSet antes de atualizar (por causa da ordenação)
        alunosOrdenados.remove(aluno);

        // Atualiza os dados
        aluno.setNome(novoNome);
        aluno.setCurso(novoCurso);
        aluno.setMedia(novaMedia);

        // Adiciona novamente ao TreeSet com os dados atualizados
        alunosOrdenados.add(aluno);

        // Registra no histórico
        historico.add("ATUALIZAÇÃO: Aluno Mat: " + matricula + " -> " + novoNome);

        System.out.println("Aluno atualizado com sucesso!");
        return true;
    }

    /*
     * Listar todos os alunos em ordem alfabética.
     * Uso o TreeSet aqui porque ele já mantém os alunos ordenados!
     * Não preciso chamar nenhum método de ordenação.
     */
    public void listarTodosOrdenados() {
        if (alunosOrdenados.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("\n--- LISTA DE ALUNOS (Ordem Alfabética) ---");
        System.out.printf("%-10s %-25s %-20s %-10s%n", "Matrícula", "Nome", "Curso", "Média");
        System.out.println("-".repeat(65));

        for (Aluno aluno : alunosOrdenados) {
            System.out.printf("%-10d %-25s %-20s %-10.1f%n",
                    aluno.getMatricula(),
                    aluno.getNome(),
                    aluno.getCurso(),
                    aluno.getMedia());
        }

        System.out.println("-".repeat(65));
        System.out.println("Total de alunos: " + alunosOrdenados.size());
    }

    /*
     * Listar todos os alunos organizados por curso.
     * Aqui eu crio um novo HashMap onde a chave é o curso e o valor
     * é uma lista de alunos daquele curso.
     *
     * Isso mostra como podemos combinar diferentes Collections!
     */
    public void listarPorCurso() {
        if (alunosPorMatricula.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        // Criando um mapa: Curso -> Lista de Alunos
        HashMap<String, ArrayList<Aluno>> porCurso = new HashMap<>();

        for (Aluno aluno : alunosOrdenados) {
            String curso = aluno.getCurso();

            // Se o curso ainda não existe no mapa, cria uma nova lista
            if (!porCurso.containsKey(curso)) {
                porCurso.put(curso, new ArrayList<>());
            }

            // Adiciona o aluno na lista do curso
            porCurso.get(curso).add(aluno);
        }

        // Exibindo os alunos por curso
        System.out.println("\n--- ALUNOS POR CURSO ---");
        for (Map.Entry<String, ArrayList<Aluno>> entrada : porCurso.entrySet()) {
            System.out.println("\nCurso: " + entrada.getKey());
            System.out.println("  Quantidade: " + entrada.getValue().size());
            for (Aluno aluno : entrada.getValue()) {
                System.out.println("  - " + aluno.getNome() + " (Mat: " + aluno.getMatricula() + ", Média: " + aluno.getMedia() + ")");
            }
        }
    }

    /*
     * Exibir o histórico de operações.
     * Uso o ArrayList aqui porque o histórico precisa manter
     * a ordem cronológica (ordem de inserção).
     */
    public void exibirHistorico() {
        if (historico.isEmpty()) {
            System.out.println("Nenhuma operação realizada ainda.");
            return;
        }

        System.out.println("\n--- HISTÓRICO DE OPERAÇÕES ---");
        for (int i = 0; i < historico.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + historico.get(i));
        }
    }

    /*
     * Retorna a quantidade total de alunos cadastrados.
     */
    public int getTotalAlunos() {
        return alunosPorMatricula.size();
    }
}
