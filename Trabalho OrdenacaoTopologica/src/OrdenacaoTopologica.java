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

	private boolean busca(int chaveReq){
		if (vazia()) { return false; }
		for ( Elo p = prim; p != null;  p = p.prox ) {
			if (p.chave == chaveReq)
				return true;
		}
		return false;
	}
	private boolean remove(Elo remover){

		return false;
	}

	public boolean remove(int chaveRem) {
		Elo p;
		Elo ant = null; /* Refer�ncia para anterior. */

		for(p = prim; ((p != null) && (p.chave != chaveRem)); p = p.prox)
			ant = p;

		/* Se p � null, ent�o n�o encontrou elemento. */
		if (p == null)
			return false;

		if (n == 1){
			prim = null;
			fim = null;
		}
		else if (p == prim) {
			prim = prim.prox; /* Remove elemento do in�cio. */
		}
		else if (p == fim) {
			fim = ant;
			ant.prox = null;
		}
		else {
			ant.prox = p.prox;/* Remove elemento do meio. */
		}
		n--;

		/* Remove a �ltima refer�ncia para o elo a ser removido. Dessa forma,
		 * o Garbage Collector ir� liberar essa mem�ria. */
		p = null;

		return true;
	}

	public boolean removeSucessor(Elo inicio, int chaveRem)
	{
		EloSuc p;
		EloSuc ant = null; /* Refer�ncia para anterior. */

		for(p = inicio.listaSuc; ((p != null) && (p.id.chave != chaveRem)); p = p.prox)
			ant = p;

		/* Se p � null, ent�o n�o encontrou elemento. */
		if (p == null)
			return false;

		if (p == inicio.listaSuc) {
			/* Remove elemento do in�cio. */
			inicio.listaSuc = (p.prox != null) ? p.prox : null;
		}
		else {
			ant.prox = p.prox;/* Remove elemento do meio. */
		}

		/* Remove a �ltima refer�ncia para o elo a ser removido. Dessa forma,
		 * o Garbage Collector ir� liberar essa mem�ria. */
		p = null;

		return true;
	}

	private boolean insereInicio(Elo x){ // para o executa
		if (vazia()) { // se a lista estiver vazia
			prim = x;
			prim.prox = null;
			fim = prim;
			return true;
		}

		//x.prox = prim;
		//prim = x;

		Elo aux = prim;
		prim = x;
		prim.prox = aux;
		return true;
	}

	private boolean insereFim(int chaveInserir) { // Atualizar numero de antecessores também
		if (vazia()) {
			fim = new Elo(chaveInserir, 0, null, null);
			prim = fim;
			n++;
			return true;
		}

		Elo aux = fim;
		fim = new Elo(chaveInserir, 0, null, null);
		aux.prox = fim;
		n++;
		return true;

		//return false;
	}

	private boolean insereFim(Elo eloInserir) { // Atualizar numero de antecessores também
		if (vazia()) {
			fim = eloInserir;
			prim = fim;
			fim.prox = null;
			n++;
			return true;
		}


		Elo aux = fim;
		fim = eloInserir;
		aux.prox = fim;
		fim.prox = null;
		n++;
		return true;

		//return false;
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
				//if (!busca(x)){ insereFim(x); }
				//if (!busca(y)){ insereInicio(x); }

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
		debug();

		System.out.println();

		//			Procura os elos iniciais do grafo
		Elo listaAdj = prim; // Guarda a lista atual na variável
		prim = null; fim = null; // O prim e o fim são zerados, a estrutura é esvaziada

		//			Busca elementos sem predecessores
		while( listaAdj != null ) { // enquanto existem elementos na lista, nós a percorremos
			Elo listaAux = listaAdj; // Elemento sendo visto atualmente é guardado nesta variável
			listaAdj = listaAux.prox; // A variável agora é o próximo elemento de sua lista.
			//listaAux = listaAux.prox;

			if (listaAux.contador == 0) { // se o contador do elo atual for 0, ele é inserido
				// 		insere q na nova cadeia, no início.
				insereInicio(listaAux);
			}
		}

		/*
		busca elementos sem predecessores
		p = prim; prim = NULL;
		WHILE p # NULL DO
		q = p;
		p = q->prox;
		IF q->contador == 0 THEN
		// insere q na nova cadeia
		q->prox = prim;
		prim = q;
		END END
		*/

 			for (Elo semPredecessor = prim; semPredecessor != null; semPredecessor = semPredecessor.prox ) { // percorre a lista dos elos sem predecessores
			System.out.print(semPredecessor.chave + " ");
			// n--;
			for ( EloSuc s = semPredecessor.listaSuc; s != null ; s = s.prox ) { // percorre a lista de sucessores do elo sem predecessor
				s.id.contador--; // decrementa os seus contadores

				if (s.id.contador == 0) { // se o contador da lista de sucessores é igual a 0, adicionar na lista de não sucessores
					insereFim( s.id );
					// remover elemento t da lista de sucessores de s
					removeSucessor( semPredecessor, s.id.chave );
				}
				if (s.id == null) { break; }
			}
			// remover r da lista
			remove( semPredecessor.chave );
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
		System.out.println();
		return vazia();
	}
}

