package exemplos.listas;

import java.util.ArrayList;
import java.util.Collections;

/*
 * Exemplo prático de ArrayList
 *
 * O ArrayList é como um "vetor dinâmico", ou seja, ele cresce conforme
 * a gente vai adicionando elementos. Ele mantém a ORDEM de inserção
 * e permite elementos duplicados.
 *
 * Escolhi o ArrayList aqui porque é a estrutura mais simples e mais usada
 * quando a gente precisa de uma lista que vai ser mais lida do que alterada.
 * O acesso por índice é muito rápido (O(1)), então se eu preciso pegar
 * o elemento na posição 3, por exemplo, é instantâneo.
 *
 * Porém, inserir ou remover no meio da lista é mais lento porque ele
 * precisa "empurrar" os outros elementos.
 */
public class ExemploArrayList {

    public static void main(String[] args) {

        System.out.println("===== EXEMPLO ARRAYLIST =====\n");

        // Criando o ArrayList de nomes
        ArrayList<String> nomes = new ArrayList<>();

        // --- INSERINDO DADOS ---
        System.out.println(">> Inserindo nomes...");
        nomes.add("João");
        nomes.add("Maria");
        nomes.add("Pedro");
        nomes.add("Ana");
        nomes.add("João"); // Permite duplicados!

        System.out.println("Lista após inserção: " + nomes);
        System.out.println("Tamanho da lista: " + nomes.size());

        // Inserindo em uma posição específica
        nomes.add(2, "Carlos"); // Insere na posição 2
        System.out.println("Após inserir Carlos na posição 2: " + nomes);

        // --- BUSCANDO ELEMENTOS ---
        System.out.println("\n>> Buscando elementos...");

        // Busca por índice (muito rápido no ArrayList!)
        String nome = nomes.get(0);
        System.out.println("Elemento na posição 0: " + nome);

        // Busca pelo valor
        boolean temMaria = nomes.contains("Maria");
        System.out.println("Contém 'Maria'? " + temMaria);

        // Busca o índice de um elemento
        int indice = nomes.indexOf("Pedro");
        System.out.println("Índice do 'Pedro': " + indice);

        // --- REMOVENDO DADOS ---
        System.out.println("\n>> Removendo elementos...");

        // Remove por índice
        String removido = nomes.remove(0);
        System.out.println("Removido da posição 0: " + removido);

        // Remove por valor (remove a primeira ocorrência)
        nomes.remove("João");
        System.out.println("Após remover 'João': " + nomes);

        // --- ITERANDO SOBRE OS DADOS ---
        System.out.println("\n>> Iterando com for-each...");
        for (String n : nomes) {
            System.out.println("  - " + n);
        }

        // Iterando com for tradicional (possível porque tem acesso por índice)
        System.out.println("\n>> Iterando com for tradicional...");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println("  Posição " + i + ": " + nomes.get(i));
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        // Demonstrando que ArrayList mantém a ordem de inserção
        System.out.println("\n>> Demonstrando ordenação...");
        System.out.println("Antes de ordenar: " + nomes);
        Collections.sort(nomes); // Ordena em ordem alfabética
        System.out.println("Depois de ordenar: " + nomes);

        // Demonstrando que permite duplicados
        System.out.println("\n>> Demonstrando duplicados...");
        nomes.add("Ana");
        nomes.add("Ana");
        System.out.println("Lista com duplicados: " + nomes);

        System.out.println("\n===== FIM DO EXEMPLO ARRAYLIST =====");
    }
}
