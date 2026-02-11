package uninter;

public class Real extends Moeda{

	//metodo construtor da classe mae e abstrata Moeda, para ter acesso ao atributo valor;
	public Real(double valor) {
		super(valor);
	}
	
	//metodo construtor da classe mae e abstrata Moeda, para exibir informação da moeda
	@Override
	public void info() {
		System.out.printf("\nReal: R$ %.2f",valor);
	}
	
	//metodo construtor da classe mae e abstrata Moeda, para converter o valor da moeda em real
	//por não ser necessario a conversão nesta classe, ele só retornará o valor.
	@Override
	public double converter() {
		return valor;
	}
}
