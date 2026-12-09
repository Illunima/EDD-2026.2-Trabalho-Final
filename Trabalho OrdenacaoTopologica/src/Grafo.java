import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Grafo{
	public int vertices;  //Guarda a informação da quantidade de vertices
	public int arestas; //O mesmo para as arestas
	public int limite = 20; //limite de tamanho do grafo aleatório
	
	public int maxArestas = vertices *(vertices - 1);
	
	Random aleatorio = new Random();
	
	public List<List<Integer>> listaAdjacencia;
	
	public Grafo() {
		this.vertices = aleatorio.nextInt(limite) + 1;
		this.arestas = aleatorio.nextInt(maxArestas) + 1;
		
		listaAdjacencia = new ArrayList<>(vertices);
		for(int i = 0; i < vertices; i++) {
			listaAdjacencia.add(new ArrayList<>());
		}
		for(int i = 0; i < arestas; i++) {
			int v = aleatorio.nextInt(vertices);
			int w = aleatorio.nextInt(vertices);
			
			if((v == w)|| listaAdjacencia.get(v).contains(w)) {
				i = i - 1;
				continue;
			}
			adicionaAresta(v, w);
		}
		
	}
	
	public void adicionaAresta(int v, int w) {
		listaAdjacencia.get(v).add(w);
	}
	
}






/*A ideia dessa classe é conseguir gerar grafos
 * no tamanho desejado aleatóriamente, mantendo
 * as propriedades requisitadas.
 * 
 * Montar grafos de 10, 20, 30, 40, 50, 100, 
 * 200, 500, 1.000, 5.000, 10.000, 20.000, 
 * 30.000, 50.000 e 100.000 vertices.
 * 
 * Todos os grafos devem ser direcionados e
 * aciclicos. Ter multiplos caminhos, inicios
 * e finais possiveis.
 * */
