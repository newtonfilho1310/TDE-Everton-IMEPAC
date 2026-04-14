package exemplos.conjuntos;

import java.util.HashSet;
import java.util.Iterator;

/*
 * Exemplo prático de HashSet
 *
 * O HashSet é um conjunto que NÃO permite elementos duplicados.
 * Ele usa uma tabela hash por trás, então a inserção, remoção e
 * busca são muito rápidas (O(1) em média).
 *
 * Escolhi o HashSet quando preciso garantir que não vai ter
 * elementos repetidos e não me importo com a ordem dos elementos.
 * Ele NÃO mantém a ordem de inserção (a ordem pode parecer "aleatória").
 *
 * É muito útil quando preciso verificar rapidamente se um elemento
 * já existe na coleção, tipo verificar se um CPF já foi cadastrado.
 */
public class ExemploHashSet {

    public static void main(String[] args) {

        System.out.println("===== EXEMPLO HASHSET =====\n");

        // Criando o HashSet de cidades
        HashSet<String> cidades = new HashSet<>();

        // --- INSERINDO DADOS ---
        System.out.println(">> Inserindo cidades...");
        cidades.add("São Paulo");
        cidades.add("Rio de Janeiro");
        cidades.add("Belo Horizonte");
        cidades.add("Curitiba");
        cidades.add("Salvador");

        System.out.println("Conjunto: " + cidades);
        System.out.println("Tamanho: " + cidades.size());

        // --- DEMONSTRANDO QUE NÃO PERMITE DUPLICADOS ---
        System.out.println("\n>> Tentando inserir duplicados...");
        boolean jaExiste = cidades.add("São Paulo"); // Retorna false se já existe!
        System.out.println("Conseguiu adicionar 'São Paulo' de novo? " + jaExiste);
        System.out.println("Conjunto continua igual: " + cidades);
        System.out.println("Tamanho continua: " + cidades.size());

        // --- BUSCANDO ELEMENTOS ---
        System.out.println("\n>> Buscando elementos...");
        boolean temCuritiba = cidades.contains("Curitiba");
        System.out.println("Contém 'Curitiba'? " + temCuritiba);

        boolean temManaus = cidades.contains("Manaus");
        System.out.println("Contém 'Manaus'? " + temManaus);

        // OBS: HashSet NÃO tem método get(índice)!
        // Se eu precisar acessar por índice, não devo usar HashSet.

        // --- REMOVENDO DADOS ---
        System.out.println("\n>> Removendo elementos...");
        boolean removeu = cidades.remove("Salvador");
        System.out.println("Removeu 'Salvador'? " + removeu);
        System.out.println("Conjunto após remoção: " + cidades);

        // Tentando remover algo que não existe
        boolean removeu2 = cidades.remove("Manaus");
        System.out.println("Removeu 'Manaus'? " + removeu2);

        // --- ITERANDO SOBRE OS DADOS ---
        System.out.println("\n>> Iterando com for-each...");
        for (String cidade : cidades) {
            System.out.println("  - " + cidade);
        }

        // Iterando com Iterator
        System.out.println("\n>> Iterando com Iterator...");
        Iterator<String> iterator = cidades.iterator();
        while (iterator.hasNext()) {
            String cidade = iterator.next();
            System.out.println("  * " + cidade);
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        // Demonstrando que a ordem NÃO é garantida
        System.out.println("\n>> Demonstrando que a ordem não é garantida...");
        HashSet<Integer> numeros = new HashSet<>();
        numeros.add(10);
        numeros.add(5);
        numeros.add(20);
        numeros.add(1);
        numeros.add(15);
        System.out.println("Inseridos: 10, 5, 20, 1, 15");
        System.out.println("No HashSet: " + numeros);
        System.out.println("(Perceba que a ordem pode ser diferente da inserção!)");

        // Verificando se o conjunto está vazio
        System.out.println("\nEstá vazio? " + cidades.isEmpty());

        // Limpando o conjunto
        cidades.clear();
        System.out.println("Após clear(), está vazio? " + cidades.isEmpty());

        System.out.println("\n===== FIM DO EXEMPLO HASHSET =====");
    }
}
