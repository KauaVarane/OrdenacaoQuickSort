package Controller;

import OrdenaVet.OrdenacaoController;

public class OrdenaController {

	public OrdenaController() {
		super ();
	}
	public void operacao (int[]vetor, int inicio, int fim) {
		OrdenacaoController ordem = new OrdenacaoController();
		int[] resultado = ordem.QuickSort(vetor, inicio, fim);
		for ( int valor : resultado ) {
			System.out.print(valor + " ");
		}
	}
}
