package exemplos.mapas;

import java.util.Map;
import java.util.TreeMap;

/*
 * Exemplo prático de TreeMap
 *
 * O TreeMap é parecido com o HashMap, mas com uma diferença importante:
 * ele mantém as CHAVES sempre ORDENADAS automaticamente!
 *
 * Escolhi o TreeMap quando preciso que os dados fiquem organizados
 * pela chave. Por exemplo, se eu quiser listar alunos em ordem
 * alfabética pelo nome (usando o nome como chave).
 *
 * Internamente ele usa uma árvore Red-Black (mesma do TreeSet),
 * então as operações são O(log n) - um pouco mais lento que HashMap,
 * mas compensa pela ordenação automática.
 *
 * É muito útil quando preciso de métodos como firstKey(), lastKey(),
 * ou pegar um intervalo de chaves.
 */
public class ExemploTreeMap {

    public static void main(String[] args) {

        System.out.println("===== EXEMPLO TREEMAP =====\n");

        // Criando TreeMap de produto -> preço
        TreeMap<String, Double> produtos = new TreeMap<>();

        // --- INSERINDO DADOS ---
        System.out.println(">> Inserindo produtos (fora de ordem alfabética)...");
        produtos.put("Teclado", 89.90);
        produtos.put("Mouse", 49.90);
        produtos.put("Monitor", 899.00);
        produtos.put("Headset", 159.90);
        produtos.put("Webcam", 199.90);
        produtos.put("Caixa de Som", 79.90);

        // Perceba que as chaves ficam em ordem alfabética!
        System.out.println("Mapa (ordenado por chave!): " + produtos);

        // --- BUSCANDO ELEMENTOS ---
        System.out.println("\n>> Buscando elementos...");

        // Busca por chave
        Double precoMouse = produtos.get("Mouse");
        System.out.println("Preço do Mouse: R$ " + precoMouse);

        // Métodos exclusivos do TreeMap!
        System.out.println("Primeira chave (menor): " + produtos.firstKey());
        System.out.println("Última chave (maior): " + produtos.lastKey());

        // Primeiro e último par chave-valor
        System.out.println("Primeira entrada: " + produtos.firstEntry());
        System.out.println("Última entrada: " + produtos.lastEntry());

        // Chave anterior e posterior
        System.out.println("Chave antes de 'Mouse': " + produtos.lowerKey("Mouse"));
        System.out.println("Chave depois de 'Mouse': " + produtos.higherKey("Mouse"));

        // Verificar se contém chave
        System.out.println("Contém 'Teclado'? " + produtos.containsKey("Teclado"));

        // --- REMOVENDO DADOS ---
        System.out.println("\n>> Removendo elementos...");
        Double removido = produtos.remove("Webcam");
        System.out.println("Removido 'Webcam' com preço R$ " + removido);
        System.out.println("Mapa após remoção: " + produtos);

        // Remover o primeiro
        Map.Entry<String, Double> primeiroRemovido = produtos.pollFirstEntry();
        System.out.println("Removido primeiro: " + primeiroRemovido);

        // --- ITERANDO SOBRE OS DADOS ---
        System.out.println("\n>> Iterando (sempre em ordem pela chave!)...");
        for (Map.Entry<String, Double> entrada : produtos.entrySet()) {
            System.out.printf("  %s -> R$ %.2f%n", entrada.getKey(), entrada.getValue());
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        // SubMap - pegar um intervalo de chaves
        System.out.println("\n>> Demonstrando subMap, headMap e tailMap...");
        TreeMap<Integer, String> meses = new TreeMap<>();
        meses.put(1, "Janeiro");
        meses.put(2, "Fevereiro");
        meses.put(3, "Março");
        meses.put(4, "Abril");
        meses.put(5, "Maio");
        meses.put(6, "Junho");
        meses.put(7, "Julho");
        meses.put(8, "Agosto");
        meses.put(9, "Setembro");
        meses.put(10, "Outubro");
        meses.put(11, "Novembro");
        meses.put(12, "Dezembro");

        System.out.println("Todos os meses: " + meses);
        System.out.println("Primeiro trimestre (1-3): " + meses.subMap(1, 4));
        System.out.println("Até maio: " + meses.headMap(6));
        System.out.println("A partir de outubro: " + meses.tailMap(10));

        // Demonstrando ordem reversa
        System.out.println("\n>> Ordem reversa (descendingMap)...");
        System.out.println("Meses em ordem reversa: " + meses.descendingMap());

        System.out.println("\n===== FIM DO EXEMPLO TREEMAP =====");
    }
}
