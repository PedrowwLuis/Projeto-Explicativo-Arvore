/**
 * Um nó da árvore: guarda um valor e as referências para os dois filhos.
 */
public class No {
    int valor;
    No esquerda; // subárvore com os valores MENORES
    No direita;  // subárvore com os valores MAIORES

    No(int valor) {
        this.valor = valor;
        // esquerda e direita começam como null: todo nó nasce folha
    }
}
