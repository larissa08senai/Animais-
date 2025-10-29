package animal;

public class ObjetoAnimal {
	public static void main(String[] args) {
		Lobo bicho00 = new Lobo("Thor" , "M" , "Qualquer");
	    bicho00.emitirSom();
	    
	    Leao bicho01 = new Leao ("Simba" , "M" , "Qualquer");
	    bicho01.emitirSom();
	    
	    Tigre bicho02 = new Tigre ("Tigresa" , "F" , "Qualquer");
	    bicho02.emitirSom();
	    
	    Cachorro bicho03 = new Cachorro ("Clinford" , "M" , "Qualquer");
	    bicho03.emitirSom();
	    
	    Gato bicho04 = new Gato("Banguela" , "M" , "Preto");
	    bicho04.emitirSom();
	}

}
