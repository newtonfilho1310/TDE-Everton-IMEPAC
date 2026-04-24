# Pesquisa Teórica – Java Collections Framework

**Aluno:** [Seu Nome]  
**Curso:** Análise e Desenvolvimento de Sistemas – 3º Período  
**Disciplina:** Estrutura de Dados  

---

## 1. O que é Estrutura de Dados?

Estrutura de dados é basicamente a forma como a gente **organiza e armazena dados** na memória do computador para que eles possam ser usados de forma eficiente. Dependendo do que a gente precisa fazer (buscar, inserir, remover, ordenar), uma estrutura pode ser melhor que outra.

Por exemplo, se eu tenho uma lista de compras onde a ordem importa, posso usar uma **lista**. Mas se eu preciso guardar dados únicos sem repetição, um **conjunto** é melhor. E se preciso associar um dado a outro (tipo CPF ao nome do dono), uso um **mapa**.

---

## 2. O que é o Java Collections Framework?

O **Java Collections Framework** é um conjunto de classes e interfaces que o Java já traz pronto para a gente usar. Ele fica no pacote `java.util` e fornece implementações prontas de várias estruturas de dados.

Antes do Collections Framework existir (Java 1.2), a gente tinha que implementar listas, pilhas, filas na mão, o que era muito trabalhoso e propenso a erros. Com o framework, a gente só escolhe qual estrutura usar e ele já cuida da implementação.

A hierarquia principal é assim:

```
Collection (interface raiz)
├── List (interface)
│   ├── ArrayList
│   └── LinkedList
├── Set (interface)
│   ├── HashSet
│   └── TreeSet
└── Queue (interface)
    └── LinkedList (também implementa Queue!)

Map (interface separada)
├── HashMap
└── TreeMap
```

---

## 3. Principais Interfaces

### 3.1 List (Lista)

A interface `List` representa uma **coleção ordenada** (sequência). Os elementos mantém a **ordem de inserção** e podem ser acessados pelo **índice** (posição).

**Características principais:**
- Mantém a ordem de inserção
- Permite elementos **duplicados**
- Permite acesso por **índice** (posição 0, 1, 2...)
- Exemplos: `ArrayList`, `LinkedList`

**Quando usar:** Quando eu preciso de uma lista onde a ordem importa e posso ter elementos repetidos. Por exemplo, uma lista de compras ou um ranking.

---

### 3.2 Set (Conjunto)

A interface `Set` representa um **conjunto matemático**. A principal regra é que **NÃO permite elementos duplicados**.

**Características principais:**
- **Não permite duplicados** (se tentar adicionar algo que já existe, ignora)
- A ordem depende da implementação (HashSet não garante, TreeSet ordena)
- Não tem acesso por índice
- Exemplos: `HashSet`, `TreeSet`

**Quando usar:** Quando preciso garantir que não vai ter elementos repetidos. Por exemplo, lista de CPFs cadastrados ou conjunto de tags.

---

### 3.3 Queue (Fila)

A interface `Queue` representa uma **fila**, seguindo o princípio **FIFO** (First In, First Out – o primeiro que entra é o primeiro que sai).

**Características principais:**
- Segue a lógica de fila (como uma fila de banco)
- Oferece métodos como `offer()` (adiciona), `poll()` (remove do início), `peek()` (olha o primeiro)
- Exemplos: `LinkedList` (que implementa tanto List quanto Queue), `PriorityQueue`

**Quando usar:** Quando preciso processar elementos na ordem em que chegaram. Por exemplo, fila de atendimento ou buffer de impressão.

---

### 3.4 Map (Mapa)

A interface `Map` é um pouco diferente das outras porque **não estende Collection**. Ela armazena pares de **chave-valor**, onde cada chave é única.

**Características principais:**
- Armazena pares **chave → valor**
- **Chaves não podem se repetir** (se colocar uma chave que já existe, o valor é substituído)
- Valores podem se repetir
- Exemplos: `HashMap`, `TreeMap`

**Quando usar:** Quando preciso associar dados, tipo matrícula → aluno, ou código → produto.

---

## 4. Comparações entre as Implementações

### 4.1 ArrayList vs LinkedList

| Característica | ArrayList | LinkedList |
|---|---|---|
| Estrutura interna | Array dinâmico | Lista duplamente encadeada |
| Acesso por índice | **Muito rápido** O(1) | Lento O(n) |
| Inserção no final | Rápido O(1)* | Rápido O(1) |
| Inserção no meio | Lento O(n) | **Rápido** O(1)** |
| Remoção no meio | Lento O(n) | **Rápido** O(1)** |
| Uso de memória | Menos memória | Mais memória (ponteiros) |

\* Amortizado – às vezes precisa redimensionar o array.  
\** O(1) para a inserção/remoção em si, mas encontrar o elemento é O(n).

**Resumindo:** Use `ArrayList` na maioria dos casos (mais leitura). Use `LinkedList` quando fizer muitas inserções/remoções no início ou no meio.

---

### 4.2 HashSet vs TreeSet

| Característica | HashSet | TreeSet |
|---|---|---|
| Estrutura interna | Tabela Hash | Árvore Red-Black |
| Ordenação | **Não** garante ordem | **Sim**, ordena automaticamente |
| Performance (add, remove, contains) | **O(1)** em média | O(log n) |
| Permite null | Sim (um null) | Não (lança exceção) |
| Uso ideal | Quando não precisa de ordem | Quando precisa de ordem |

**Resumindo:** Use `HashSet` quando performance é mais importante que ordem. Use `TreeSet` quando precisa dos elementos sempre ordenados.

---

### 4.3 HashMap vs TreeMap

| Característica | HashMap | TreeMap |
|---|---|---|
| Estrutura interna | Tabela Hash | Árvore Red-Black |
| Ordenação das chaves | **Não** garante ordem | **Sim**, ordena pelas chaves |
| Performance (get, put) | **O(1)** em média | O(log n) |
| Permite chave null | Sim (uma chave null) | Não |
| Métodos extras | Básicos | firstKey(), lastKey(), subMap()... |

**Resumindo:** Use `HashMap` na maioria dos casos (mais rápido). Use `TreeMap` quando precisa que as chaves fiquem ordenadas.

---

## 5. Conceitos Importantes

### 5.1 Ordenação

- **ArrayList/LinkedList:** Mantém a ordem de inserção. Para ordenar, precisa chamar `Collections.sort()`.
- **HashSet/HashMap:** NÃO garante nenhuma ordem. Os elementos parecem estar em ordem "aleatória".
- **TreeSet/TreeMap:** Ordenam automaticamente em ordem natural (alfabética para Strings, crescente para números). Se quiser uma ordem diferente, pode usar um `Comparator`.

### 5.2 Duplicidade de Elementos

- **List (ArrayList, LinkedList):** **Permite** duplicados sem problemas.
- **Set (HashSet, TreeSet):** **Não permite** duplicados. Se tentar adicionar um elemento que já existe, o `add()` retorna `false` e o conjunto não muda.
- **Map (HashMap, TreeMap):** **Chaves** não podem se repetir (se repetir, substitui o valor). **Valores** podem se repetir.

### 5.3 Performance

| Operação | ArrayList | LinkedList | HashSet | TreeSet | HashMap | TreeMap |
|---|---|---|---|---|---|---|
| Inserção | O(1)* | O(1) | O(1) | O(log n) | O(1) | O(log n) |
| Remoção | O(n) | O(1)** | O(1) | O(log n) | O(1) | O(log n) |
| Busca | O(n) | O(n) | O(1) | O(log n) | O(1) | O(log n) |
| Acesso por índice | O(1) | O(n) | N/A | N/A | N/A | N/A |

\* No final da lista.  
\** Quando já se tem a referência do elemento.

**O(1)** = Constante (instantâneo, não importa o tamanho)  
**O(log n)** = Logarítmico (muito rápido, cresce bem devagar)  
**O(n)** = Linear (tempo cresce junto com o tamanho dos dados)

---

## 6. Conclusão

O Java Collections Framework facilita muito a vida do programador porque já vem com essas estruturas prontas e bem otimizadas. O mais importante é saber **qual usar em cada situação**:

- Precisa de lista com acesso rápido por índice? → **ArrayList**
- Precisa inserir/remover muito no início? → **LinkedList**
- Precisa de elementos únicos sem ordem? → **HashSet**
- Precisa de elementos únicos E ordenados? → **TreeSet**
- Precisa associar chave a valor com busca rápida? → **HashMap**
- Precisa de chave-valor com chaves ordenadas? → **TreeMap**

Não existe a "melhor" estrutura, existe a **mais adequada para cada problema**. E é isso que a gente precisa aprender a identificar.

---

## Referências

- Documentação oficial Java: [https://docs.oracle.com/javase/tutorial/collections/](https://docs.oracle.com/javase/tutorial/collections/)
- DEITEL, P. J.; DEITEL, H. M. Java: Como Programar. 10ª ed. Pearson, 2016.
- Material de aula – Estrutura de Dados (3º período ADS)
