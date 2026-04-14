package exemplos.conjuntos;

import java.util.TreeSet;

/*
 * Exemplo prático de TreeSet
 *
 * O TreeSet também é um conjunto que NÃO permite duplicados,
 * mas a grande diferença dele pro HashSet é que ele mantém os
 * elementos ORDENADOS automaticamente!
 *
 * Escolhi o TreeSet quando preciso que os elementos fiquem sempre
 * em ordem natural (alfabética pra Strings, crescente pra números).
 * Internamente ele usa uma árvore Red-Black, então as operações
 * de inserção, remoção e busca são O(log n).
 *
 * É um pouco mais lento que o HashSet, mas compensa quando
 * a ordenação é importante.
 */
public class ExemploTreeSet {

    public static void main(String[] args) {

        System.out.println("===== EXEMPLO TREESET =====\n");

        // Criando o TreeSet de nomes
        TreeSet<String> nomes = new TreeSet<>();

        // --- INSERINDO DADOS ---
        System.out.println(">> Inserindo nomes (fora de ordem)...");
        nomes.add("Zélia");
        nomes.add("Ana");
        nomes.add("Maria");
        nomes.add("Carlos");
        nomes.add("Beatriz");

        // Perceba que mesmo inserindo fora de ordem, eles ficam ordenados!
        System.out.println("Conjunto (ordenado automaticamente!): " + nomes);

        // --- DEMONSTRANDO QUE NÃO PERMITE DUPLICADOS ---
        System.out.println("\n>> Tentando inserir duplicado...");
        boolean adicionou = nomes.add("Ana");
        System.out.println("Conseguiu adicionar 'Ana' de novo? " + adicionou);
        System.out.println("Conjunto: " + nomes);

        // --- BUSCANDO ELEMENTOS ---
        System.out.println("\n>> Buscando elementos...");
        System.out.println("Contém 'Maria'? " + nomes.contains("Maria"));

        // Métodos exclusivos do TreeSet!
        System.out.println("Primeiro elemento: " + nomes.first());
        System.out.println("Último elemento: " + nomes.last());

        // Pegar elementos menores ou maiores
        System.out.println("Elemento antes de 'Maria': " + nomes.lower("Maria"));
        System.out.println("Elemento depois de 'Maria': " + nomes.higher("Maria"));

        // --- REMOVENDO DADOS ---
        System.out.println("\n>> Removendo elementos...");
        nomes.remove("Carlos");
        System.out.println("Após remover 'Carlos': " + nomes);

        // Remover o primeiro
        String primeiroRemovido = nomes.pollFirst();
        System.out.println("Removido o primeiro (" + primeiroRemovido + "): " + nomes);

        // Remover o último
        String ultimoRemovido = nomes.pollLast();
        System.out.println("Removido o último (" + ultimoRemovido + "): " + nomes);

        // --- ITERANDO SOBRE OS DADOS ---
        // Vamos adicionar mais elementos para ter mais dados
        nomes.add("Fernando");
        nomes.add("Daniela");
        nomes.add("Eduardo");
        nomes.add("Gabriela");

        System.out.println("\n>> Iterando (sempre em ordem!)...");
        for (String nome : nomes) {
            System.out.println("  - " + nome);
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        // Demonstrando com números para ficar mais claro
        System.out.println("\n>> TreeSet com números...");
        TreeSet<Integer> numeros = new TreeSet<>();
        numeros.add(50);
        numeros.add(10);
        numeros.add(30);
        numeros.add(20);
        numeros.add(40);

        System.out.println("Inseridos: 50, 10, 30, 20, 40");
        System.out.println("No TreeSet: " + numeros);
        System.out.println("(Sempre em ordem crescente!)");

        // SubSet - pegar um intervalo
        System.out.println("\nSubconjunto de 20 até 40: " + numeros.subSet(20, 40));
        System.out.println("Elementos menores que 30: " + numeros.headSet(30));
        System.out.println("Elementos maiores ou iguais a 30: " + numeros.tailSet(30));

        System.out.println("\n===== FIM DO EXEMPLO TREESET =====");
    }
}
