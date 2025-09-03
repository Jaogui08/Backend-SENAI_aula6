package backend.aula6.animal;

public class Tigre extends Animal{

	public Tigre(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}
	
	@Override
	public void emitirSom() {
		System.out.println(getNome() + " está rugindo");
	}
}
