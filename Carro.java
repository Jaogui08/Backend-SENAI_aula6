package backend.aula6;

public class Carro extends Veiculos{
	
	@Override
	public void acelerar() {
		System.out.println("O carro está acelerando");
	}
	
	@Override
	public void freiar() {
		System.out.println("O carro está freiando");
	}
	
	@Override
	public void virar() {
		System.out.println("O carro está virando");
	}
	
	@Override
	public void ligar() {
		System.out.println("O carro está ligado");
	}

}
