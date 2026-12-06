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
		try {
			fim = new Elo(chaveInserir, 0, null, new EloSuc());
			aux.prox = fim;
			n++;
		} catch (OutOfMemoryError e) { return false; }
		return true;
	}

	private boolean buscaEInsere(int chaveReq){
		Elo p;
		Elo ant = p;
		for (p = prim; p != null; ant = p, p = p.prox) {
			if (p.chave == chaveReq)
				return false;
		}
		ant.prox = new Elo(chaveReq, 0, null, new EloSuc());
		n++;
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
				int x = scan.nextInt();
				String simbolo = scan.next();
				if (simbolo.charAt(0) != '<') { throw new InputMismatchException(simbolo); }
				int y = scan.nextInt();

			// 				Essa parte toda provavelmente é redundante.
				if (vazia() == true) { // Se a lista estiver vazia, x e y são elementos novos.
					prim = new Elo(x, 0, null, null);
					n++;

					prim.prox = new Elo(y, 0, null, null);
					n++;
					prim.prox.contador++;

					prim.listaSuc = new EloSuc(prim.prox, null);
					fim = prim.prox;
					continue;
				}

				// Se o elemento não existir na lista, é inserido.
				buscaEInsere(x);
				buscaEInsere(y);

				// Retorna o item pedido
				Elo predecessor = recuperaElo(x);
				Elo successor = recuperaElo(y);


				// Com os elementos inseridos, atualizar suas referências (numero de antecessores, e seus successores.
				if ( predecessor != null ) {
					if (successor != null) {
						EloSuc aux = predecessor.listaSuc;
						predecessor.listaSuc = new EloSuc(successor, aux);

					}
				}

			}


		} catch (FileNotFoundException e) {
			throw new RuntimeException(e);
		}
	}

	/* Método para impressão do estado atual da estrutura de dados. */
	private void debug () {
		/* Preencher. */
	}

	/* Método respons�vel por executar o algoritmo. */
	public boolean executa () {
		/* Preencher. */

		return false;
	}
}
