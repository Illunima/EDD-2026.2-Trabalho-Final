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

	private boolean vazia() {
		return prim == null;
	}

	private boolean busca(int chaveReq) {
		Elo p;
		for (p = prim; p != null; p = p.prox) {
			if (p.chave == chaveReq)
				return true;
		}
		return false;
	}

	private boolean remove(){
		return false;
	}

	private boolean insereInicio(int chaveInserir){
		if (vazia()) { // se a lista estiver vazia
			prim =  new Elo(chaveInserir, 0, null, null);
			fim = prim;
			return true;
		}

		if ( recuperaElo(chaveInserir) == null) { // se a chave não existe
			Elo aux = prim;
			prim = new Elo(chaveInserir, 0, null, null);
			prim.prox = aux;
			n++;
			return true;
		}

		Elo aux = prim;
		prim = recuperaElo(chaveInserir);
		prim.prox = aux;
		n++;
		return true;
	}

	private boolean insereFim(int chaveInserir) { // Atualizar numero de antecessores também
		if (vazia()) {
			fim = new Elo(chaveInserir, 0, null, null);
			prim = fim;
			return true;
		}

		if (recuperaElo(chaveInserir) == null) {
			Elo aux = fim;
			fim = new Elo(chaveInserir, 0, null, null);
			aux.prox = fim;
			n++;
			return true;
		}
	}

	private boolean busca(int chaveRec){

	}

	private boolean buscaSucessor(int id){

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

	private boolean removeSucessor(){

		return false;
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
		System.out.println("Debug");
		for (Elo atual = prim; atual != null; atual = atual.prox){ // Percorre a lista
			System.out.print(atual.chave + " Predecessores: " + atual.contador + ", sucessores: "); // Imprime
			if (atual.listaSuc == null) {
				System.out.println("NULL");
			}
			else {
				for (EloSuc sucessor = atual.listaSuc; sucessor != null; sucessor = sucessor.prox) { //Imprime a lista de sucessores
					//System.out.print(sucessor.id.chave + " -> ");
					if (sucessor != null) System.out.print(sucessor.id.chave + " -> ");
					if (sucessor.prox == null) {
						System.out.print("NULL \n");
					} // se o próximo elemento for NULL, imprimir no formato correto
					//if (sucessor != null) System.out.print(sucessor.id.chave + " -> ");
				}
			}
		}
	}

	/* Método respons�vel por executar o algoritmo. */
	public boolean executa () {
		/* Preencher. */
		//debug();

		/* busca elementos sem predecessores */
		Elo p = prim; prim = null; // Guarda a lista atual na variável p, o prim é zerado
		while( p != null ) { // enquanto existem elementos na lista p
			Elo q = p; // guardar o elemento p na variavel q
			p = q.prox; // p agora é o proximo elemento da sua lista
			if (q.contador == 0) { // se o contador do elo atual for -
				/* insere q na nova cadeia */
				q.prox = prim;
				prim = q;
			}
		}

		Elo r;
		for ( r =  prim; r != null; r = r.prox ) {
			System.out.println(r.chave);
			n--;
			for ( EloSuc s = r.listaSuc; s != null; s = s.prox ) {
				r.contador--;
				if (r.contador == 0) {
					insereFim(r.chave);
				}
				// remover elemento t da lista de sucessores de s
			}
			// remover r da lista
		}
		/*
		para cada elemento q da lista de elementos com zero predecessores
			imprimir a chave de q;
			decrementar o número de elementos da lista (n);
			para cada elemento t da lista de sucessores de q
				decrementar o contador do predecessor de t
				se o contador de t se tornar zero,
					insere este elemento no fim da lista de elementos com zero predecessores
				remover o elemento t da lista de sucessores de q
			remover o elemento q da lista de elementos com zero predecessores
		fim-para

		 */

		return false;
	}
}
