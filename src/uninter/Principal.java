package uninter;

import java.util.Scanner;


public class Principal {
	
	public static void main(String[] args) {
		Cofrinho c1 = new Cofrinho();
		Moeda m = null;
		Scanner tec = new Scanner(System.in);
		int op, op2;
		double valor;
		
		//chamando a função que exibe o menu, para evitar repetição do código e auxiliar para futuras mudanças, e recebendo após, a opção escolhida 
		menu();
		op = tec.nextInt();
		//ciclo de repetição para verificar a opção que define que o usuario deseja encerrar o programa
		while(op!=0){
			op2 = 0;
			switch(op) {
			case 1:
				//verificando se a opção do menu secundario sera valida
				while(op2<=0 || op2 > 3) {
					menuSec();
					op2 = tec.nextInt();
				}
				System.out.println("\nDigite o valor: ");
				valor = tec.nextDouble();
				switch(op2) {
				case 1:
					// por meio do polimorfismo, utilizando o atributo criado anteriormente da classe mãe e instanciando um objeto das classes filhas desejada.
					m = new Real(valor);
					break;
				case 2:
					m = new Dolar(valor);
					break;
				case 3:
					m = new Euro(valor);
					break;
				}
				c1.adicionar(m);
				break;
			case 2:
				//verificando se a opção do menu secundario sera valida
				while(op2<=0 || op2 > 3) {
					menuSec();
					op2 = tec.nextInt();
				}
				System.out.println("\nDigite o valor: ");
				valor = tec.nextDouble();
				switch(op2) {
				case 1:
					//semelhante a opção anterior, instanciamos com um 'novo objeto' para que a função realize a comparação e exclua o objeto solicitado.
					m = new Real(valor);
					break;
				case 2:
					m = new Dolar(valor);
					break;
				case 3:
					m = new Euro(valor);
					break;
				}
				//chamando o metodo presente na classe cofrinho, para remover a moeda
				c1.remover(m);
				break;
			case 3:
				//chamando o metodo presente na classe cofrinho, para listar todas as moedas presente no cofrinho
				c1.listagemMoedas();
				break;
			case 4:
				//chamando o metodo presente na classe cofrinho, para contabilizar todas as moedas presente no cofrinho e convertendo em Real.
				c1.totalConvertido();
				break;
			//Caso o usuario escolha uma opção invalida, exibe a mensagem e volta novamente ao menu
			default:
				System.out.println("Opção Invalida, tente novamente!");
				break;
			}
			menu();
			op = tec.nextInt();
		}
		//sai do ciclo de repetição após o usuario escolher a opção 0 e encerra o programa.
		System.out.println("Programa encerrado!");
	}
	
	//metodo que exibe o menu
	public static void menu() {
		System.out.println("\nCOFRINHO:"
				+ "\n1 - Adicionar Moeda"
				+ "\n2 - Remover Moeda"
				+ "\n3 - Listar Moedas"
				+ "\n4 - Calcular total convertido para Real"
				+ "\n0- Encerrar");
		
	}
	//metodo que exibe o menu secundario
	public static void menuSec() {
		System.out.println("\nEscolha Moeda:"
				+ "\n1 - Real"
				+ "\n2 - Dolar"
				+ "\n3 - Euro");
	}
}
