import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class OrdenacaoTopologica {
	private class Elo {
		/* Identificação do elemento. */
		public int chave;

		/* Número de predecessores. */
		public int contador;

		/* Aponta para o próximo elo da lista. */
		public Elo prox;

		/* Aponta para o primeiro elemento da lista de sucessores. */
		public EloSuc listaSuc;

		public Elo() {
			prox = null;
			contador = 0;
			listaSuc = null;
		}

		public Elo(int chave, int contador, Elo prox, EloSuc listaSuc) {
			this.chave = chave;
			this.contador = contador;
			this.prox = prox;
			this.listaSuc = listaSuc;
		}
	}

	private class EloSuc {
		/* Aponta para o elo que é sucessor. */
		public Elo id;

		/* Aponta para o próximo elemento. */
		public EloSuc prox;

		public EloSuc() {
			id = null;
			prox = null;
		}

		public EloSuc(Elo id, EloSuc prox) {
			this.id = id;
			this.prox = prox;
		}
	}

	/* Ponteiro (referência) para primeiro elemento da lista. */
	private Elo prim;

	// Referência para o ultimo elemento
	private Elo fim;

	/* Número de elementos na lista. */
	private int n;

	private boolean busca(int chaveReq) {
		Elo p;
		for (p = prim; p != null; p = p.prox) {
			if (p.chave == chaveReq)
				return true;
		}
		return false;
	}

	private boolean insereFim(int chaveInserir) { // Atualizar numero de antecessores também
		Elo aux = fim;
		fim = new Elo(chaveInserir, 0, null, new EloSuc());
		aux.prox = fim;
		n++;
		return true;
	}

	private boolean buscaEInsere(int chaveReq){
		if (vazia()) { insereFim(chaveReq); return true; }
		for ( Elo p = prim; p != null;  p = p.prox ) {
			if (p.chave == chaveReq)
				return false;
		}
		insereFim(chaveReq);
		return true;
	}

	private boolean insereSucessor(Elo predecessor, Elo sucessor) {
		EloSuc aux = predecessor.listaSuc;
		predecessor.listaSuc =  new EloSuc(sucessor, aux);
		sucessor.contador++;
		return true;
	}

	private Elo recuperaElo(int chave) {
		Elo aux = prim;
		while (chave != aux.chave) {
			aux = aux.prox;
			if (aux == null) break; // retorna aux = null
		}
		return aux;
	}

	public OrdenacaoTopologica() {
		prim = null;
		n = 0;
	}

	private boolean vazia() {
		return prim == null;
	}

	/* Método responsável pela leitura do arquivo de entrada. */
	public void realizaLeitura(String nomeEntrada) {
		File arquivoEntrada = new File(nomeEntrada);
		try {
			Scanner scan = new Scanner(arquivoEntrada);
			while (scan.hasNextLine()) {
				// Guarda o que é lido em variáveis
				int x = scan.nextInt(); // Predecessor
				String simbolo = scan.next(); // Símbolo de precede
				if (simbolo.charAt(0) != '<') { throw new InputMismatchException(simbolo); }
				int y = scan.nextInt(); // Sucessor

				// 				Essa parte toda provavelmente é redundante.
				/*if (vazia() == true) { // Se a lista estiver vazia, x e y são elementos novos.
					prim = new Elo(x, 0, null, null);
					n++;

					prim.prox = new Elo(y, 0, null, null);
					n++;
					prim.prox.contador++;

					prim.listaSuc = new EloSuc(prim.prox, null);
					fim = prim.prox;
					continue;
				}*/

				// Confere se o elemento existe na lista. Se não existe, é inserido.
				buscaEInsere(x);
				buscaEInsere(y);

				// Recupera o Elo na lista pedido
				Elo predecessor = recuperaElo(x);
				Elo sucessor = recuperaElo(y);

				// Atualizar os ponteiros: y é sucessor de x, atualizar a lista
				insereSucessor(predecessor, sucessor);
			}
		} catch (FileNotFoundException e) {
			throw new RuntimeException(e);
		}
	}

	/* Método para impressão do estado atual da estrutura de dados. */
	private void debug () {
		// Imprime a estrutura de dados atual.
		for (Elo atual = prim; atual != null; atual = atual.prox){ // Percorre a lista
			System.out.println(atual.chave + " Predecessores: " + atual.contador + ", sucessores: "); // Imprime
			for (EloSuc sucessor = atual.listaSuc; sucessor != null; sucessor = sucessor.prox){ //Imprime a lista de sucessores
				System.out.print(sucessor.id.chave + " ->");
				if (sucessor.prox == null) { System.out.print(" NULL"); } // se o próximo elemento for NULL, imprimir no formato correto
			}
		}
	}

	/* Método respons�vel por executar o algoritmo. */
	public boolean executa () {
		/* Preencher. */

		return false;
	}
}
