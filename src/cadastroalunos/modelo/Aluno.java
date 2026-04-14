package cadastroalunos.modelo;

/*
 * Classe que representa um Aluno no nosso sistema.
 *
 * Essa é a classe modelo (ou entidade), que guarda os dados
 * de cada aluno. É como se fosse o "molde" do aluno.
 *
 * Implementei a interface Comparable para que o TreeSet e TreeMap
 * consigam ordenar os alunos pelo nome automaticamente.
 */
public class Aluno implements Comparable<Aluno> {

    private int matricula;
    private String nome;
    private String curso;
    private double media;

    // Construtor
    public Aluno(int matricula, String nome, String curso, double media) {
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
        this.media = media;
    }

    // Getters e Setters
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    // Sobrescrevendo o toString para exibir bonito no console
    @Override
    public String toString() {
        return "Aluno{" +
                "matricula=" + matricula +
                ", nome='" + nome + '\'' +
                ", curso='" + curso + '\'' +
                ", media=" + media +
                '}';
    }

    /*
     * Sobrescrevendo equals e hashCode baseado na matrícula.
     * Isso é MUITO IMPORTANTE para o HashSet funcionar corretamente!
     * Sem isso, o HashSet não consegue identificar duplicados.
     *
     * Dois alunos são iguais se tiverem a mesma matrícula.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aluno aluno = (Aluno) obj;
        return matricula == aluno.matricula;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(matricula);
    }

    /*
     * Implementando compareTo para ordenação pelo nome.
     * Isso é necessário para o TreeSet e TreeMap ordenarem os alunos.
     */
    @Override
    public int compareTo(Aluno outro) {
        return this.nome.compareTo(outro.nome);
    }
}
