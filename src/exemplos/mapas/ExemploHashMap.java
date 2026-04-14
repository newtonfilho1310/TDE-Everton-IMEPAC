package exemplos.mapas;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
 * Exemplo prático de HashMap
 *
 * O HashMap é uma estrutura de dados que armazena pares de
 * chave-valor. Cada chave é única, mas os valores podem se repetir.
 *
 * Escolhi o HashMap porque ele é muito rápido para buscar valores
 * pela chave (O(1) em média). É perfeito quando preciso associar
 * uma informação a outra, tipo: CPF -> Nome do aluno.
 *
 * Assim como o HashSet, ele NÃO garante a ordem dos elementos.
 * Se eu precisar de ordem, devo usar o TreeMap.
 *
 * Internamente ele usa uma tabela hash, por isso o nome "Hash"Map.
 */
public class ExemploHashMap {

    public static void main(String[] args) {

        System.out.println("===== EXEMPLO HASHMAP =====\n");

        // Criando o HashMap de matrícula -> nome do aluno
        HashMap<Integer, String> alunos = new HashMap<>();

        // --- INSERINDO DADOS ---
        System.out.println(">> Inserindo alunos (matrícula -> nome)...");
        alunos.put(1001, "João Silva");
        alunos.put(1002, "Maria Santos");
        alunos.put(1003, "Pedro Oliveira");
        alunos.put(1004, "Ana Costa");
        alunos.put(1005, "Carlos Souza");

        System.out.println("Mapa: " + alunos);
        System.out.println("Tamanho: " + alunos.size());

        // Se colocar uma chave que já existe, o valor é SUBSTITUÍDO
        System.out.println("\n>> Substituindo valor de chave existente...");
        alunos.put(1001, "João Silva Jr."); // Substitui o antigo!
        System.out.println("Matrícula 1001 agora é: " + alunos.get(1001));

        // --- BUSCANDO ELEMENTOS ---
        System.out.println("\n>> Buscando elementos...");

        // Busca por chave (muito rápido!)
        String nome = alunos.get(1003);
        System.out.println("Aluno com matrícula 1003: " + nome);

        // Busca por chave que não existe
        String naoExiste = alunos.get(9999);
        System.out.println("Aluno com matrícula 9999: " + naoExiste); // null

        // Verificar se uma chave existe
        boolean temChave = alunos.containsKey(1002);
        System.out.println("Existe matrícula 1002? " + temChave);

        // Verificar se um valor existe
        boolean temValor = alunos.containsValue("Ana Costa");
        System.out.println("Existe aluna 'Ana Costa'? " + temValor);

        // getOrDefault - retorna um valor padrão se a chave não existir
        String resultado = alunos.getOrDefault(9999, "Aluno não encontrado");
        System.out.println("Busca matrícula 9999: " + resultado);

        // --- REMOVENDO DADOS ---
        System.out.println("\n>> Removendo elementos...");

        // Remover por chave
        String removido = alunos.remove(1005);
        System.out.println("Removido matrícula 1005: " + removido);
        System.out.println("Mapa após remoção: " + alunos);

        // --- ITERANDO SOBRE OS DADOS ---
        System.out.println("\n>> Iterando pelas chaves...");
        Set<Integer> chaves = alunos.keySet();
        for (Integer matricula : chaves) {
            System.out.println("  Matrícula: " + matricula);
        }

        System.out.println("\n>> Iterando pelos valores...");
        for (String aluno : alunos.values()) {
            System.out.println("  Aluno: " + aluno);
        }

        System.out.println("\n>> Iterando por chave E valor (entrySet)...");
        for (Map.Entry<Integer, String> entrada : alunos.entrySet()) {
            System.out.println("  Matrícula " + entrada.getKey() + " -> " + entrada.getValue());
        }

        // --- COMPORTAMENTO ESPECÍFICO ---
        System.out.println("\n>> Demonstrando que chaves não se repetem...");
        System.out.println("Antes: " + alunos.get(1002));
        alunos.put(1002, "Maria Santos Atualizada");
        System.out.println("Depois de put com mesma chave: " + alunos.get(1002));
        System.out.println("(O valor antigo foi substituído!)");

        System.out.println("\n>> Demonstrando que a ordem não é garantida...");
        HashMap<String, Integer> idades = new HashMap<>();
        idades.put("Zélia", 25);
        idades.put("Ana", 20);
        idades.put("Maria", 22);
        idades.put("Carlos", 21);
        System.out.println("Idades: " + idades);
        System.out.println("(A ordem pode não ser a de inserção!)");

        System.out.println("\n===== FIM DO EXEMPLO HASHMAP =====");
    }
}
