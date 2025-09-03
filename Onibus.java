package backend.aula6;

public class Onibus extends Veiculos{
	
	@Override
	public void acelerar() {
		System.out.println("O ônibus está acelerando");
	}
	
	@Override
	public void freiar() {
		System.out.println("O ônibus está freiando");
	}
	
	@Override
	public void virar() {
		System.out.println("O ônibus está virando");
	}
	
	@Override
	public void ligar() {
		System.out.println("O ônibus está ligado");
	}

}
