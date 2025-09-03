package backend.aula6.animal;

public class Gato extends Animal{

	public Gato(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}
	
	@Override
	public void emitirSom() {
		System.out.println(getNome() + " está miando");
	}
}
