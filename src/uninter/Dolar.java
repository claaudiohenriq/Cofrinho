package uninter;

public class Dolar extends Moeda{

	//metodo construtor da classe mae e abstrata Moeda, para ter acesso ao atributo valor;
	public Dolar(double valor) {
		super(valor);
	}
	
	//metodo construtor da classe mae e abstrata Moeda, para exibir informação da moeda
	@Override
	public void info() {
		System.out.printf("\nDolar: $ %.2f",valor);
	}
	
	//metodo construtor da classe mae e abstrata Moeda, para converter o valor da moeda em real
	@Override
	public double converter() {
		return valor * 5.33;
	}
	
}
