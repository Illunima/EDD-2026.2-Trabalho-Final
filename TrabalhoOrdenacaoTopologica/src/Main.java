public class Main
{
	public static void main(String args[])
	{
		OrdenacaoTopologica ord = new OrdenacaoTopologica();

		String nomeEntrada = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste1.txt";

		ord.realizaLeitura(nomeEntrada);

		if(!ord.executa())
			System.out.println("O conjunto não é parcialmente ordenado.");
		else
			System.out.println("O conjunto é parcialmente ordenado.");

		String nomeEntrada2 = "TrabalhoOrdenacaoTopologica/src/EntradasTestes/teste2.txt";
		ord.realizaLeitura(nomeEntrada2);
		if(!ord.executa())
			System.out.println("O conjunto não é parcialmente ordenado.");
		else
			System.out.println("O conjunto é parcialmente ordenado.");
	}
}
