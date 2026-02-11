package uninter;

import java.util.Objects;

//define a classe como abstrata
abstract class Moeda {
	//cria um atributo para armazenar o valor da moeda
	double valor;

	//metodo construtor para receber este valor
	public Moeda(double valor) {
		this.valor = valor;
	}
	//metodos abstratos para serem sob-escrito nas classes filhas
	public abstract void info();
	public abstract double converter();

	//metodo padrao java
	@Override
	public int hashCode() {
		return Objects.hash(valor);
	}

	//metodo padrao java para comparação, utilizamos para auxilio no metodo 'remover'
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Moeda other = (Moeda) obj;
		return Double.doubleToLongBits(valor) == Double.doubleToLongBits(other.valor);
	}	
	
}
