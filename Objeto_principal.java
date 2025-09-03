package backend.aula6;

public class Objeto_principal {

	public static void main(String[] args) {
		
		Carro chevrolet = new Carro();
		chevrolet.ligar();
		chevrolet.acelerar();
		chevrolet.freiar();
		chevrolet.virar();
		
		System.out.println("\n------------------------------\n");
		
		Onibus marcopolo = new Onibus();
		marcopolo.acelerar();
		marcopolo.freiar();
		marcopolo.virar();
		marcopolo.ligar();
	}

}
