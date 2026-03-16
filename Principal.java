package View;

import Controller.OrdenaController;

public class Principal {

	public static void main(String[] args) {
		OrdenaController ordenar = new OrdenaController();
		int[] vetor = { 74, 20, 74, 87, 81, 16, 25, 99, 44, 58 };
//		int[] vetor = { 44, 43, 42, 41, 40, 39, 38 };
//		int[] vetor = { 31, 32, 33, 34, 99, 98, 97, 96};
		int inicio = 0;
		int fim = vetor.length - 1 ;
		ordenar.operacao(vetor, inicio, fim);
	}

}
