package exemplos.listas;

import java.util.LinkedList;

/*
 * Exemplo prático de LinkedList
 *
 * O LinkedList funciona como uma "lista encadeada", onde cada elemento
 * aponta para o próximo e para o anterior (duplamente encadeada).
 *
 * Escolhi o LinkedList aqui porque ele é ideal quando precisamos fazer
 * muitas inserções e remoções no INÍCIO ou no MEIO da lista.
 * Diferente do ArrayList, ele não precisa "empurrar" os outros elementos.
 *
 * Porém, a busca por índice é mais lenta (O(n)) porque ele precisa
 * percorrer a lista desde o início até chegar na posição desejada.
 *
 * Também implementa a interface Queue (fila), então dá pra usar
 * como uma fila, com métodos como addFirst, addLast, getFirst, etc.
 */
public class ExemploLinkedList {

    public static void main(String[] args) {

        System.out.println("===== EXEMPLO LINKEDLIST =====\n");

        // Criando o LinkedList de frutas
        LinkedList<String> frutas = new LinkedList<>();

        // --- INSERINDO DADOS ---
        System.out.println(">> Inserindo frutas...");
        frutas.add("Banana");
        frutas.add("Maçã");
        frutas.add("Laranja");
        frutas.add("Uva");

        System.out.println("Lista: " + frutas);

        // Inserindo no início (muito rápido no LinkedList!)
        frutas.addFirst("Morango");
        System.out.println("Após addFirst('Morango'): " + frutas);

        // Inserindo no final
        frutas.addLast("Manga");
        System.out.println("Após addLast('Manga'): " + frutas);

        // --- BUSCANDO ELEMENTOS ---
        System.out.println("\n>> Buscando elementos...");

        // Pegar o primeiro e último elemento
        System.out.println("Primeiro: " + frutas.getFirst());
        System.out.println("Último: " + frutas.getLast());

        // Buscar por índice (mais lento que ArrayList)
        System.out.println("Elemento na posição 2: " + frutas.get(2));

        // Verificar se contém
        System.out.println("Contém 'Uva'? " + frutas.contains("Uva"));

        // --- REMOVENDO DADOS ---
        System.out.println("\n>> Removendo elementos...");

        // Remover o primeiro (muito rápido!)
        String primeiro = frutas.removeFirst();
        System.out.println("Removido do início: " + primeiro);

        // Remover o último
        String ultimo = frutas.removeLast();
        System.out.println("Removido do final: " + ultimo);

        // Remover por valor
        frutas.remove("Laranja");
        System.out.println("Após remover 'Laranja': " + frutas);

        // --- ITERANDO SOBRE OS DADOS ---
        System.out.println("\n>> Iterando com for-each...");
        for (String fruta : frutas) {
            System.out.println("  - " + fruta);
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        // Usando LinkedList como FILA (Queue)
        System.out.println("\n>> Usando como Fila (Queue)...");
        LinkedList<String> fila = new LinkedList<>();
        fila.offer("Cliente 1"); // Adiciona no final da fila
        fila.offer("Cliente 2");
        fila.offer("Cliente 3");
        System.out.println("Fila: " + fila);

        // Atendendo (removendo do início)
        String atendido = fila.poll(); // Remove do início
        System.out.println("Atendido: " + atendido);
        System.out.println("Fila após atendimento: " + fila);

        // Usando como PILHA (Stack)
        System.out.println("\n>> Usando como Pilha (Stack)...");
        LinkedList<String> pilha = new LinkedList<>();
        pilha.push("Página 1"); // Empilha
        pilha.push("Página 2");
        pilha.push("Página 3");
        System.out.println("Pilha: " + pilha);

        String topo = pilha.pop(); // Desempilha
        System.out.println("Desempilhado: " + topo);
        System.out.println("Pilha após pop: " + pilha);

        System.out.println("\n===== FIM DO EXEMPLO LINKEDLIST =====");
    }
}
