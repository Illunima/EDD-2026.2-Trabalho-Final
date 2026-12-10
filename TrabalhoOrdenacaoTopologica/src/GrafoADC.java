import java.io.File;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.Math;
public class GrafoADC {

    static Random rng = new Random();

    private static int valAleatorio(AtomicInteger alcance, int[] valores) {
        int pos = rng.nextInt(alcance.get());
        int x = valores[pos];
        valores[pos] = valores[alcance.decrementAndGet()];
        return x;
    }

    private static int valAleatorio(int alcance, int off, int[] valores) {
        int pos = rng.nextInt(alcance) + off;
        int x = valores[pos];
        return x;
    }

    private static int[] gerarOrdenacao(int tamanho) {
        AtomicInteger alcance = new AtomicInteger(tamanho);
        int[] valores = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            valores[i] = i + 1;
        }
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = valAleatorio(alcance, valores);
        }
        return vetor;
    }

    public static File gerarGrafo(int verts) {
        if (verts <= 1) {
            return null;
        }
        String pathName = System.getProperty("user.dir")
                + "\\TrabalhoOrdenacaoTopologica\\src\\EntradasTestes\\TesteAleatorio.txt"; //path name relativo


        File teste = new File(pathName);
        try {
            teste.createNewFile();
        } catch (IOException e) {
            System.out.println("Não foi possivel criar o arquivo de teste");
        }

        try (PrintWriter grafo = new PrintWriter(pathName)) {
            int inicios = 1 + rng.nextInt(1 + verts / 10);
            int fins = 1 + rng.nextInt(1 + verts / 10);
            //System.out.println(inicios + " " + fins);
            int[] ordenacao = gerarOrdenacao(verts);

            boolean[][] adjacencia = new boolean[verts][verts];

            for (int i = 0; i < verts; i++) {

                int x, y; //Servem como predecessores e sucessores
                if (i < inicios) {
                    x = ordenacao[i];
                    y = valAleatorio(verts - inicios, inicios, ordenacao);
                    grafo.println(x + " < " + y);
                    adjacencia[x - 1][y - 1] = true;
                } else if (i + fins >= verts) {
                    x = valAleatorio(verts - fins, 0, ordenacao);
                    y = ordenacao[i];
                    grafo.println(x + " < " + y);
                    adjacencia[x - 1][y - 1] = true;
                } else {
                    boolean antecessor = false;
                    boolean sucessor = false;
                    for (int j = 0; j < verts; j++) {
                        if (i == j) {
                            continue;
                        }
                        antecessor = antecessor || adjacencia[ordenacao[j] - 1][ordenacao[i] - 1];
                        sucessor = sucessor || adjacencia[ordenacao[i] - 1][ordenacao[j] - 1];

                        if (antecessor && sucessor) break;
                    }
                    if (!antecessor) {
                        x = valAleatorio(i, 0, ordenacao);
                        y = ordenacao[i];
                        grafo.println(x + " < " + y);
                        adjacencia[x - 1][y - 1] = true;
                    }
                    if (!sucessor) {
                        x = ordenacao[i];
                        y = valAleatorio(verts - i - 1, i + 1, ordenacao);
                        grafo.println(x + " < " + y);
                        adjacencia[x - 1][y - 1] = true;
                    }
                }
            }

            double densidade = 0.2 + (Math.random() / 2);
            //System.out.println(densidade);
            for (int i = 0; i < verts; i++) {
                for (int j = i + 1; j < verts; j++) {
                    int x = ordenacao[i], y = ordenacao[j];
                    if ((i < inicios && j < inicios) || (i + fins >= verts && j + fins >= verts)) {
                        continue;
                    }
                    if (adjacencia[x - 1][y - 1] == false && rng.nextDouble() < densidade) {
                        grafo.println(x + " < " + y);
                        //System.out.println(x + " < " + y);
                        adjacencia[x - 1][y - 1] = true;
                    }
                }
            }
            grafo.close();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de teste nao encontrado");
        }

        return teste;
    }
}

