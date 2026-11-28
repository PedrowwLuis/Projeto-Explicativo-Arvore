import java.util.Scanner;

/**
 * Demonstração da BST usada no vídeo.
 *
 * Executar tudo de uma vez:   java -cp out Main
 * Parar antes de cada etapa:  java -cp out Main pausa
 */
public class Main {

    private static final Scanner TECLADO = new Scanner(System.in);
    private static boolean comPausa = false;

    public static void main(String[] args) {
        comPausa = args.length > 0 && args[0].equals("pausa");

        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        ArvoreBST arvore = new ArvoreBST();

        titulo("1. INSERCAO: 50, 30, 70, 20, 40, 60, 80");
        inserirTodos(arvore, valores);
        arvore.mostrar();
        System.out.println("Altura: " + arvore.altura());

        titulo("2. PERCURSOS");
        arvore.preOrdem();
        arvore.emOrdem();
        arvore.posOrdem();
        arvore.emLargura();

        titulo("3. BUSCA BEM-SUCEDIDA");
        arvore.buscar(40);

        titulo("4. BUSCA MALSUCEDIDA");
        arvore.buscar(90);

        titulo("5. REMOVER 20 (no folha)");
        arvore.remover(20);
        arvore.mostrar();

        titulo("6. REMOVER 30 (no com um filho)");
        arvore.remover(30);
        arvore.mostrar();

        titulo("7. REMOVER 50 (no com dois filhos)");
        arvore.remover(50);
        arvore.mostrar();

        titulo("8. PERCURSOS DEPOIS DAS REMOCOES");
        arvore.preOrdem();
        arvore.emOrdem(); // continua crescente: a regra da BST foi preservada
        arvore.posOrdem();

        titulo("9. CASOS DE BORDA");
        arvore.inserir(60); // valor repetido
        arvore.remover(99); // valor que não existe

        titulo("10. MESMOS NUMEROS, INSERIDOS EM ORDEM CRESCENTE");
        ArvoreBST degenerada = new ArvoreBST();
        inserirTodos(degenerada, new int[] {20, 30, 40, 50, 60, 70, 80});
        degenerada.mostrar();
        System.out.println("Altura: " + degenerada.altura());
        degenerada.buscar(80);

        System.out.println("\nComparando com a ordem original:");
        ArvoreBST equilibrada = new ArvoreBST();
        inserirTodos(equilibrada, valores);
        System.out.println("Altura: " + equilibrada.altura());
        equilibrada.buscar(80);
    }

    private static void inserirTodos(ArvoreBST arvore, int[] valores) {
        for (int valor : valores) {
            arvore.inserir(valor);
        }
    }

    private static void titulo(String texto) {
        if (comPausa) {
            System.out.print("\n[Enter para continuar]");
            TECLADO.nextLine();
        }
        System.out.println("\n=== " + texto + " ===");
    }
}
