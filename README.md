# Árvores Binárias de Busca (BST) em Java

Trabalho em vídeo da disciplina **Estruturas de Dados 2**\
**Instituição:** Unipê — Centro Universitário de João Pessoa\
**Professor:** Edkallenn (Ed)\
**Tema 4:** Árvores Binárias de Busca: propriedades, inserção, busca, remoção e percursos

## Integrantes

- [Nome do Integrante 1]
- [Nome do Integrante 2]

## Vídeo

▶️ **Link do vídeo:** [inserir link do YouTube, TikTok ou Kwai]

## O que é uma BST?

É uma árvore em que cada nó tem no máximo dois filhos e, **para todo nó**:

> tudo na subárvore esquerda **<** valor do nó **<** tudo na subárvore direita

Por causa dessa regra, buscar um valor é seguir um único caminho da raiz para baixo.
Nesta implementação, valores repetidos são ignorados.

Árvore usada no vídeo (inserção de `50, 30, 70, 20, 40, 60, 80`):

```
            50
          /    \
        30      70
       /  \    /  \
     20   40  60   80
```

### Complexidade

| Operação        | Árvore equilibrada | Árvore degenerada |
|-----------------|--------------------|-------------------|
| Buscar          | O(log n)           | O(n)              |
| Inserir         | O(log n)           | O(n)              |
| Remover         | O(log n)           | O(n)              |
| Percorrer tudo  | O(n)               | O(n)              |

Uma BST comum **não se balanceia sozinha**: o formato depende da ordem de inserção.
Árvores AVL e rubro-negras resolvem isso com rotações.

## O que o programa faz

- Inserção, busca (mostrando o caminho) e remoção nos três casos:
  folha, um filho e dois filhos (usando o sucessor em ordem)
- Percursos em pré-ordem, em ordem, pós-ordem e em largura (BFS)
- Cálculo da altura (em número de ligações)
- Desenho da árvore no terminal (`E` = filho esquerdo, `D` = filho direito)
- Comparação entre uma árvore equilibrada e uma degenerada

Não usa bibliotecas externas nem coleções prontas para a árvore.

## Estrutura do projeto

```
bst-estruturas-de-dados/
├── README.md
├── .gitignore
├── saida-esperada.txt      saída completa do programa
└── src/
    ├── No.java             um nó da árvore
    ├── ArvoreBST.java      as operações da BST
    └── Main.java           demonstração usada no vídeo
```

## Como compilar e executar

### 1. Pré-requisito

JDK 8 ou superior. Para conferir:

```bash
javac -version
java -version
```

Se o comando não for reconhecido, instale um JDK (por exemplo, o Eclipse Temurin) e abra um novo terminal.

### 2. Baixar o projeto

```bash
git clone [URL do repositório]
cd [nome da pasta clonada]
```

Também dá para usar o botão **Code → Download ZIP** do GitHub e extrair a pasta.

### 3. Compilar

Dentro da pasta do projeto (onde está este README):

```bash
javac -encoding UTF-8 -d out src/*.java
```

Se o terminal não aceitar o `*`, liste os arquivos:

```bash
javac -encoding UTF-8 -d out src/No.java src/ArvoreBST.java src/Main.java
```

### 4. Executar

```bash
java -cp out Main
```

Para gravar ou apresentar, use o modo com pausas (aperte Enter para avançar cada etapa):

```bash
java -cp out Main pausa
```

### Usando uma IDE

Abra a pasta do projeto no IntelliJ IDEA, VS Code ou Eclipse, marque `src` como pasta
de código-fonte (se a IDE pedir) e execute a classe `Main`.

## Saída esperada

A saída completa está em [`saida-esperada.txt`](saida-esperada.txt). Trecho:

```
=== 7. REMOVER 50 (no com dois filhos) ===
Caso 3: 50 tem dois filhos. Sucessor: 60.
Caso 1: 60 e folha. O pai deixa de apontar para ele.
60
|-- E: 40
`-- D: 70
    `-- D: 80
```

As mensagens do programa não têm acentos de propósito, para não aparecerem
caracteres quebrados no terminal do Windows.
