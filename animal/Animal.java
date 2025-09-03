package backend.aula6.animal;

public abstract class Animal {
	private String nome;
	private String sexo;
	private String raca;
	
	public Animal(String nome, String sexo, String raca) {
		this.nome = nome;
		this.sexo = sexo;
		this.raca = raca;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = nome;
	}
	
	public String getRaca() {
		return raca;
	}
	public void setRaca(String raca) {
		this.raca = raca;
	}
	
	
	public void dormir() {
		System.out.println(nome + " está dormindo");
	}
	public void caminhar() {
		System.out.println(nome + " está caminhando");
	}
	public void correr() {
		System.out.println(nome + " está correndo");
	}

	
	public abstract void emitirSom();
}
