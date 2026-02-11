package uninter;

import java.util.ArrayList;

public class Cofrinho {
	//Cria um Array do tipo 'objeto' a partir da classe Moeda
	private ArrayList<Moeda> listaMoedas = new ArrayList<Moeda>();
	
	//metodo que adiciona uma nova moeda no cofrinho
	public void adicionar(Moeda m) {
		listaMoedas.add(m);
	}
	
	//metodo que remove a moeda do cofrinho
	public void remover(Moeda m) {
		listaMoedas.remove(m);
	}
	
	//metodo que exibe todas as moedas presente no cofrinho
	public void listagemMoedas() {
		for(Moeda m : listaMoedas) {
			m.info();
		}
	}
	//metodo que percorre o array de Moedas e, por meio do metodo que converte os valores em real presente em cada classe, calcula o total dos valores das moedas presentes no cofrinho ja em real;
	public void totalConvertido() {
		double total;
		
		total = 0;
		for(Moeda m : listaMoedas) {
			total += m.converter();
		}
		System.out.printf("\nTotal no cofrinho convertido para real: R$ %.2f",total);
	}
}
