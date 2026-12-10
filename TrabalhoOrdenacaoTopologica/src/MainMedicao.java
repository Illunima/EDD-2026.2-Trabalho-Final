import java.io.File;
import java.util.Scanner;

public class MainMedicao
{
	public static void main(String args[])
	{
		//OrdenacaoTopologica ordenacao = new OrdenacaoTopologica();
		//Grafo4 grafo = new Grafo4();
		//grafo.gerarGrafo(10); // 10 Vértices
		//String arquivoGrafo = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste1.txt";
		Scanner entrada = new Scanner(System.in);
		long t0, t1, tempoProcessamento;
		System.out.println("Insira a quantidade de vértices desejada: ");
		int tamanho = entrada.nextInt();

		// Gerar grafos de determinados tamanhos: 10, 20, 30, 40, 50 | 100, 200, 500, 1.000, 5.000 | 10.000, 20.000, 30.000, 50.000 e 100.000.

		//			Grafos de 10 Vértices			//
		t0 = System.currentTimeMillis();
		System.out.println("Grafo de " + tamanho + " vértices:");
		for (int i = 0; i < 10; i++) { // roda o método três vezes
			OrdenacaoTopologica ordenacao = new OrdenacaoTopologica();
			GrafoADC grafo = new GrafoADC();
			File arquivoGrafo = grafo.gerarGrafo(tamanho);
			String pathGrafo = arquivoGrafo.toString();
			ordenacao.realizaLeitura(pathGrafo);
			ordenacao.executa();
		}
		t1 = System.currentTimeMillis();

		tempoProcessamento = (t1 - t0) / 10;
		System.out.println(tamanho + "V - Tempo de processamento: " + tempoProcessamento + " milisegundos");

		/*
		//			Grafos de 20 Vértices 			///
		t0 = System.currentTimeMillis();

		System.out.println("Grafo de 20 vértices:");
		for (int i = 0; i < 10; i++) { // roda o método três vezes
			OrdenacaoTopologica ordenacao = new OrdenacaoTopologica();
			Grafo4 grafo = new Grafo4();
			grafo.gerarGrafo(10);
			String arquivoGrafo = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste1.txt";
			ordenacao.realizaLeitura(arquivoGrafo);
			ordenacao.executa();
		}

		t1 = System.currentTimeMillis();

		tempoProcessamento = (t1 - t0) / 10;
		System.out.println("20V - Tempo de processamento: " + tempoProcessamento);

		//			Grafos de 30 Vértices			//
		t0 = System.currentTimeMillis();
		System.out.println("Grafo de 10 vértices:");
		for (int i = 0; i < 10; i++) { // roda o método três vezes
			OrdenacaoTopologica ordenacao = new OrdenacaoTopologica();
			Grafo4 grafo = new Grafo4();
			grafo.gerarGrafo(10);
			String arquivoGrafo = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste1.txt";
			ordenacao.realizaLeitura(arquivoGrafo);
			ordenacao.executa();
		}
		t1 = System.currentTimeMillis();

		tempoProcessamento = (t1 - t0) / 10;
		System.out.println("30V - Tempo de processamento: " + tempoProcessamento);

		//			Grafos de 40 Vértices			//
		t0 = System.currentTimeMillis();
		System.out.println("Grafo de 10 vértices:");
		for (int i = 0; i < 10; i++) { // roda o método três vezes
			OrdenacaoTopologica ordenacao = new OrdenacaoTopologica();
			Grafo4 grafo = new Grafo4();
			grafo.gerarGrafo(10);
			String arquivoGrafo = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste1.txt";
			ordenacao.realizaLeitura(arquivoGrafo);
			ordenacao.executa();
		}
		t1 = System.currentTimeMillis();

		tempoProcessamento = (t1 - t0) / 10;
		System.out.println("40V - Tempo de processamento: " + tempoProcessamento);

		//			Grafos de 50 Vértices			//
		t0 = System.currentTimeMillis();
		System.out.println("Grafo de 10 vértices:");
		for (int i = 0; i < 10; i++) { // roda o método três vezes
			OrdenacaoTopologica ordenacao = new OrdenacaoTopologica();
			Grafo4 grafo = new Grafo4();
			grafo.gerarGrafo(10);
			String arquivoGrafo = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste1.txt";
			ordenacao.realizaLeitura(arquivoGrafo);
			ordenacao.executa();
		}
		t1 = System.currentTimeMillis();

		tempoProcessamento = (t1 - t0) / 10;
		System.out.println("50V - Tempo de processamento: " + tempoProcessamento);

		//int tamanho = 1000000;

		//Medicao medicao = new Medicao(tamanho);

		//long t0 = System.currentTimeMillis();

		//for(int i = 0; i < 100; i++)
		//	medicao.linear();

		//long t1 = System.currentTimeMillis();

		//long tempoProcessamento = (t1 - t0) / 100;

		//System.out.println("Tempo linear: " + tempoProcessamento);

		//t0 = System.currentTimeMillis();

		//medicao.quadratico();

		//t1 = System.currentTimeMillis();

		//tempoProcessamento = (t1 - t0) / 100;

		//System.out.println("Tempo quadratico: " + tempoProcessamento);

		//t0 = System.currentTimeMillis();

		//medicao.cubico();

		//t1 = System.currentTimeMillis();

		//tempoProcessamento = (t1 - t0) / 100;

		//System.out.println("Tempo cubico: " + tempoProcessamento);

		*/
	}
}