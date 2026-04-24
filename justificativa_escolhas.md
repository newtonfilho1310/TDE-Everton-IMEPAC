# Justificativa de Escolha das Estruturas de Dados

**Aluno:** [Seu Nome]  
**Curso:** Análise e Desenvolvimento de Sistemas – 3º Período  
**Disciplina:** Estrutura de Dados  

---

## 1. Introdução

Neste relatório vou explicar **por que** escolhi cada estrutura de dados em cada parte do projeto. O objetivo é mostrar que não existe uma estrutura "melhor que todas", mas sim a **mais adequada para cada situação**.

---

## 2. Justificativa das Escolhas nos Exemplos Práticos

### 2.1 ArrayList – Exemplo com lista de nomes

**Por que escolhi ArrayList aqui?**

Nesse exemplo eu queria mostrar uma lista simples de nomes onde a gente precisa:
- Manter a ordem em que os nomes foram adicionados
- Acessar nomes pela posição (índice)
- Permitir nomes repetidos (duas pessoas podem ter o mesmo nome)

O ArrayList é perfeito pra isso porque ele funciona como um "vetor que cresce sozinho". A busca por índice é instantânea (O(1)), então se eu quero o nome na posição 3, ele retorna na hora.

**Quando o ArrayList NÃO seria ideal:** Se eu precisasse inserir e remover nomes do meio da lista o tempo todo, porque ele precisa mover todos os elementos para "tapar o buraco". Nesse caso, o LinkedList seria melhor.

---

### 2.2 LinkedList – Exemplo com lista de frutas e fila/pilha

**Por que escolhi LinkedList aqui?**

Quis mostrar que o LinkedList é mais versátil que o ArrayList porque ele implementa várias interfaces (List, Queue, Deque). Então dá pra usar como:
- Lista normal
- Fila (FIFO)
- Pilha (LIFO)

Os métodos `addFirst()`, `addLast()`, `removeFirst()`, `removeLast()` são muito rápidos no LinkedList porque ele não precisa mover os outros elementos, só atualiza os ponteiros.

**Quando o LinkedList NÃO seria ideal:** Se eu precisasse acessar muitos elementos por índice (tipo `get(500)`), porque ele teria que percorrer a lista inteira desde o início até chegar na posição 500. Nesse caso, o ArrayList seria melhor.

---

### 2.3 HashSet – Exemplo com conjunto de cidades

**Por que escolhi HashSet aqui?**

Nesse exemplo eu queria mostrar uma coleção de cidades onde:
- Cada cidade deve aparecer **uma única vez** (não faz sentido cadastrar "São Paulo" duas vezes)
- Preciso verificar rapidamente se uma cidade já está cadastrada
- A ordem das cidades não importa

O HashSet é perfeito porque a verificação de duplicatas é automática e muito rápida (O(1)). Quando eu faço `cidades.add("São Paulo")` e São Paulo já existe, ele simplesmente retorna `false` e não adiciona.

**Quando o HashSet NÃO seria ideal:** Se eu precisasse das cidades em ordem alfabética. Nesse caso, o TreeSet seria melhor porque ordena automaticamente.

---

### 2.4 TreeSet – Exemplo com conjunto de nomes ordenados

**Por que escolhi TreeSet aqui?**

Aqui eu queria mostrar que às vezes a gente precisa de elementos **únicos E ordenados** ao mesmo tempo. O TreeSet faz os dois automaticamente:
- Não permite duplicatas (como o HashSet)
- Mantém tudo em ordem natural (alfabética para Strings)

Além disso, ele tem métodos muito úteis como `first()`, `last()`, `lower()`, `higher()`, que permitem navegar pelos elementos de forma inteligente.

**Quando o TreeSet NÃO seria ideal:** Se eu tivesse milhões de dados e performance fosse a prioridade máxima. O TreeSet é O(log n) enquanto o HashSet é O(1). Para poucos dados a diferença é imperceptível, mas para muitos dados o HashSet seria mais rápido.

---

### 2.5 HashMap – Exemplo com matrícula → nome do aluno

**Por que escolhi HashMap aqui?**

Nesse exemplo eu tinha uma situação clássica de **associação**: cada matrícula (número) está ligada a um nome de aluno. O HashMap é perfeito para isso porque:
- A busca por chave é instantânea (O(1))
- Cada chave (matrícula) é única
- É o mapa mais rápido em termos de performance

É como um dicionário: eu sei a "palavra" (matrícula) e quero encontrar a "definição" (nome do aluno).

**Quando o HashMap NÃO seria ideal:** Se eu precisasse listar os alunos em ordem de matrícula. O HashMap não garante nenhuma ordem, então a listagem sairia "misturada".

---

### 2.6 TreeMap – Exemplo com produtos e preços

**Por que escolhi TreeMap aqui?**

Aqui eu queria demonstrar um mapa onde as chaves ficam **sempre em ordem**. Usei produtos como chave porque assim eles ficam automaticamente em ordem alfabética.

O TreeMap é ideal quando:
- Preciso que as chaves fiquem ordenadas
- Preciso fazer consultas por intervalo (subMap, headMap, tailMap)
- Por exemplo: "me dá todos os produtos de A até M"

**Quando o TreeMap NÃO seria ideal:** Se eu não preciso de ordem e tenho muitos dados. O HashMap seria mais rápido para operações básicas de put e get.

---

## 3. Justificativa das Escolhas no Sistema de Cadastro de Alunos

No sistema de cadastro eu usei **três estruturas diferentes combinadas**, e cada uma tem um papel específico:

### 3.1 HashMap<Integer, Aluno> – Busca rápida por matrícula

**Por que escolhi?**

A matrícula é o identificador único de cada aluno. No dia a dia, a operação mais comum de um sistema de cadastro é **buscar um aluno pela matrícula**. O HashMap faz isso em O(1), ou seja, não importa se tem 10 ou 10.000 alunos, a busca é instantânea.

A matrícula como chave do HashMap é perfeita porque:
- É um número inteiro simples
- É única para cada aluno
- É o campo mais usado para busca

### 3.2 TreeSet<Aluno> – Lista ordenada por nome

**Por que escolhi?**

O TreeSet mantém os alunos ordenados pelo nome automaticamente (porque a classe `Aluno` implementa `Comparable` comparando pelo nome). Isso é muito útil quando o usuário quer ver a lista de todos os alunos em ordem alfabética.

Se eu usasse só o HashMap, para listar em ordem eu teria que:
1. Pegar todos os alunos
2. Colocar numa lista
3. Chamar `Collections.sort()`
4. Exibir

Com o TreeSet, basta iterar sobre ele que já vem em ordem. Menos código e mais eficiente.

Além disso, o TreeSet não permite duplicatas, o que é uma camada extra de segurança contra cadastros duplicados.

### 3.3 ArrayList<String> – Histórico de operações

**Por que escolhi?**

O histórico precisa:
- Manter a ordem cronológica (quem foi cadastrado primeiro aparece primeiro)
- Eu possa querer acessar por índice ("qual foi a 3ª operação?")
- Permitir entradas duplicadas (se o mesmo aluno for atualizado duas vezes, quero duas entradas no histórico)

O ArrayList é a escolha natural aqui porque ele:
- Mantém a ordem de inserção
- Permite duplicados
- Tem acesso rápido por índice

Um LinkedList também funcionaria, mas como eu não faço inserções/remoções no meio do histórico, o ArrayList é mais eficiente.

---

## 4. Resumo: Qual Estrutura Para Qual Problema?

| Problema | Melhor Estrutura | Motivo |
|---|---|---|
| Lista com acesso por posição | **ArrayList** | Acesso por índice O(1) |
| Muitas inserções/remoções no início | **LinkedList** | Não precisa mover elementos |
| Fila de atendimento (FIFO) | **LinkedList** (como Queue) | Implementa interface Queue |
| Elementos únicos, sem ordem | **HashSet** | O(1) para add/contains |
| Elementos únicos, ordenados | **TreeSet** | Ordena automaticamente |
| Busca rápida por chave | **HashMap** | O(1) para get/put |
| Chave-valor com chaves ordenadas | **TreeMap** | Ordena pelas chaves |
| Cadastro com busca por ID | **HashMap** | Chave = ID, busca instantânea |
| Listagem ordenada sem duplicatas | **TreeSet** | Ordem + unicidade |
| Histórico/log de eventos | **ArrayList** | Mantém ordem de inserção |

---

## 5. Lições Aprendidas

1. **Não existe estrutura perfeita** – cada uma tem vantagens e desvantagens. O segredo é entender o problema primeiro e depois escolher a melhor estrutura.

2. **Dá pra combinar estruturas** – no sistema de cadastro eu usei HashMap + TreeSet + ArrayList juntos, cada um com um papel diferente. Isso é muito comum em sistemas reais.

3. **Performance importa** – para poucos dados (tipo 100 elementos) não faz diferença usar HashMap ou TreeMap. Mas para milhares ou milhões de dados, a escolha certa pode fazer o sistema ser 100x mais rápido.

4. **equals() e hashCode() são essenciais** – para o HashSet e HashMap funcionarem direito, a classe precisa implementar esses métodos. Sem isso, o Java não sabe comparar os objetos e podem aparecer duplicatas indesejadas.

5. **Comparable é importante pro TreeSet/TreeMap** – se eu quero que meus objetos sejam ordenados automaticamente, preciso implementar a interface Comparable e definir o critério de ordenação.

---

## Referências

- Documentação oficial Java: [https://docs.oracle.com/javase/tutorial/collections/](https://docs.oracle.com/javase/tutorial/collections/)
- DEITEL, P. J.; DEITEL, H. M. Java: Como Programar. 10ª ed. Pearson, 2016.
- Material de aula – Estrutura de Dados (3º período ADS)
