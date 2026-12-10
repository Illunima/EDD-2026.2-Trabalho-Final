import java.io.File;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Grafo4 {

    static Random rng = new Random();

    private static int valAleatorio(AtomicInteger alcance, int[] valores){
        int pos = rng.nextInt(alcance.get());
        int x = valores[pos];
        valores[pos] = valores[alcance.decrementAndGet()];
        return x;
    }

    private static int[] gerarOrdenacao(int tamanho) {
        AtomicInteger alcance = new AtomicInteger(tamanho);
        int[] valores = new int[tamanho];
        for(int i = 0; i < tamanho; i++) {
            valores[i] = i + 1;
        }

        int[] vetor = new int[tamanho];
        for(int i = 0; i < tamanho; i++) {
            vetor[i] = valAleatorio(alcance, valores);
        }
        return vetor;
    }

    public static File gerarGrafo(int verts){
        if (verts <= 1) {
            return null;
        }
        int[] ordenacaoParcial = gerarOrdenacao(verts);
        return null;
    }

    /*
    public static void main(String args[]) throws Exception
    {
        int tamanho = 10;
        int[] vetor = gerarOrdenacao(tamanho);

        System.out.print("[ ");
        for(int i = 0; i < tamanho; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println("]");
    */
}


