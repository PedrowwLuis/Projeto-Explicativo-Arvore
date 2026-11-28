/**
 * Árvore Binária de Busca (BST) de números inteiros.
 *
 * Regra que vale para TODO nó:
 *   tudo na subárvore esquerda < valor do nó < tudo na subárvore direita
 *
 * Nesta implementação, valores repetidos não são aceitos.
 * (As mensagens do terminal não têm acentos para não "quebrar" no Windows.)
 */
public class ArvoreBST {

    private No raiz; // null significa árvore vazia

    // ------------------------------------------------------------------
    // INSERÇÃO
    // ------------------------------------------------------------------
    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    // Recebe a raiz de uma subárvore e devolve essa raiz já atualizada
    private No inserir(No atual, int valor) {
        if (atual == null) {
            return new No(valor); // achou a vaga: o nó novo entra aqui
        }
        if (valor < atual.valor) {
            atual.esquerda = inserir(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserir(atual.direita, valor);
        } else {
            System.out.println("Valor " + valor + " ja existe: ignorado.");
        }
        return atual;
    }

    // ------------------------------------------------------------------
    // BUSCA (mostra o caminho percorrido)
    // ------------------------------------------------------------------
    public boolean buscar(int valor) {
        System.out.print("Buscando " + valor + ": ");
        No atual = raiz;
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            if (valor == atual.valor) {
                System.out.println("ENCONTRADO");
                return true;
            }
            // A cada comparação, uma subárvore inteira é descartada
            if (valor < atual.valor) {
                atual = atual.esquerda;
            } else {
                atual = atual.direita;
            }
        }
        System.out.println("null (NAO ENCONTRADO)");
        return false;
    }

    // ------------------------------------------------------------------
    // REMOÇÃO
    // ------------------------------------------------------------------
    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    // Mesma ideia da inserção: devolve a nova raiz da subárvore
    private No remover(No atual, int valor) {
        if (atual == null) {
            System.out.println("Valor " + valor + " nao esta na arvore.");
            return null;
        }

        // Primeiro é preciso ENCONTRAR o nó (igual à busca)
        if (valor < atual.valor) {
            atual.esquerda = remover(atual.esquerda, valor);
            return atual;
        }
        if (valor > atual.valor) {
            atual.direita = remover(atual.direita, valor);
            return atual;
        }

        // Daqui para baixo, "atual" é o nó que será removido

        // CASO 1: folha (nenhum filho). O pai passa a apontar para null
        if (atual.esquerda == null && atual.direita == null) {
            System.out.println("Caso 1: " + valor + " e folha. O pai deixa de apontar para ele.");
            return null;
        }

        // CASO 2: um filho só. O filho sobe para o lugar do nó removido
        if (atual.esquerda == null) {
            System.out.println("Caso 2: " + valor + " tem um filho (" + atual.direita.valor + "), que sobe.");
            return atual.direita;
        }
        if (atual.direita == null) {
            System.out.println("Caso 2: " + valor + " tem um filho (" + atual.esquerda.valor + "), que sobe.");
            return atual.esquerda;
        }

        // CASO 3: dois filhos. Usa o SUCESSOR (menor valor da subárvore direita)
        No sucessor = menorNo(atual.direita);
        System.out.println("Caso 3: " + valor + " tem dois filhos. Sucessor: " + sucessor.valor + ".");
        atual.valor = sucessor.valor;                           // 1) copia o valor
        atual.direita = remover(atual.direita, sucessor.valor); // 2) apaga o original
        return atual;
    }

    // O menor valor de uma subárvore é o nó que está mais à esquerda
    private No menorNo(No atual) {
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual;
    }

    // ------------------------------------------------------------------
    // PERCURSOS
    // ------------------------------------------------------------------
    public void preOrdem() { // raiz, esquerda, direita
        System.out.print("Pre-ordem: ");
        preOrdem(raiz);
        System.out.println();
    }

    private void preOrdem(No atual) {
        if (atual == null) {
            return;
        }
        System.out.print(atual.valor + " ");
        preOrdem(atual.esquerda);
        preOrdem(atual.direita);
    }

    public void emOrdem() { // esquerda, raiz, direita (sai em ordem crescente)
        System.out.print("Em ordem:  ");
        emOrdem(raiz);
        System.out.println();
    }

    private void emOrdem(No atual) {
        if (atual == null) {
            return;
        }
        emOrdem(atual.esquerda);
        System.out.print(atual.valor + " ");
        emOrdem(atual.direita);
    }

    public void posOrdem() { // esquerda, direita, raiz
        System.out.print("Pos-ordem: ");
        posOrdem(raiz);
        System.out.println();
    }

    private void posOrdem(No atual) {
        if (atual == null) {
            return;
        }
        posOrdem(atual.esquerda);
        posOrdem(atual.direita);
        System.out.print(atual.valor + " ");
    }

    // Largura (BFS): nível por nível, usando um vetor como fila
    public void emLargura() {
        System.out.print("Largura:   ");
        if (raiz != null) {
            No[] fila = new No[contarNos(raiz)];
            int inicio = 0; // próximo a sair
            int fim = 0;    // próxima posição livre
            fila[fim++] = raiz;
            while (inicio < fim) {
                No atual = fila[inicio++];
                System.out.print(atual.valor + " ");
                if (atual.esquerda != null) {
                    fila[fim++] = atual.esquerda;
                }
                if (atual.direita != null) {
                    fila[fim++] = atual.direita;
                }
            }
        }
        System.out.println();
    }

    // ------------------------------------------------------------------
    // APOIO: contagem, altura e desenho da árvore
    // ------------------------------------------------------------------
    private int contarNos(No atual) {
        if (atual == null) {
            return 0;
        }
        return 1 + contarNos(atual.esquerda) + contarNos(atual.direita);
    }

    // Altura medida em arestas: árvore vazia = -1, um único nó = 0
    public int altura() {
        return altura(raiz);
    }

    private int altura(No atual) {
        if (atual == null) {
            return -1;
        }
        return 1 + Math.max(altura(atual.esquerda), altura(atual.direita));
    }

    // Desenha a árvore no terminal. E = filho esquerdo, D = filho direito
    public void mostrar() {
        if (raiz == null) {
            System.out.println("(arvore vazia)");
            return;
        }
        System.out.println(raiz.valor);
        mostrarFilhos(raiz, "");
    }

    private void mostrarFilhos(No pai, String prefixo) {
        if (pai.esquerda != null) {
            boolean temIrmao = pai.direita != null;
            System.out.println(prefixo + (temIrmao ? "|-- " : "`-- ") + "E: " + pai.esquerda.valor);
            mostrarFilhos(pai.esquerda, prefixo + (temIrmao ? "|   " : "    "));
        }
        if (pai.direita != null) {
            System.out.println(prefixo + "`-- D: " + pai.direita.valor);
            mostrarFilhos(pai.direita, prefixo + "    ");
        }
    }
}
