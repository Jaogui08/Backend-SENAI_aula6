package backend.aula6.animal;

public class Objeto_principal {

	public static void main(String[] args) {
		Lobo lobo = new Lobo("Lobo", "Macho", "Canis Lupus");
		Leao leao = new Leao("Leão", "Macho", "Panthera Leo");
		Tigre tigre = new Tigre("Tigre", "Fêmea", "Panthera Tigris");
		Cachorro cachorro = new Cachorro("Cachorro", "Macho", "Canis Lupus Familiaris");
		Gato gato = new Gato("Gato", "Fêmea", "Felis Catus");
		
		System.out.println("----------LOBO----------");
		System.out.println(lobo.getNome());
		System.out.println(lobo.getSexo());
		lobo.emitirSom();
		
		System.out.println("\n----------LEÃO----------");
		System.out.println(leao.getNome());
		leao.correr();
		leao.emitirSom();
		
		System.out.println("\n----------TIGRE----------");
		System.out.println(tigre.getNome());
		System.out.println(tigre.getRaca());
		tigre.dormir();
		
		System.out.println("\n----------CACHORRO----------");
		System.out.println(cachorro.getNome());
		System.out.println(cachorro.getSexo());
		cachorro.caminhar();
		cachorro.dormir();
		
		System.out.println("\n----------GATO----------");
		System.out.println(gato.getNome());
		gato.correr();
		gato.emitirSom();

	}

}
