package prog02;

public class Juan {

	public static void main(String[] args) {		
		Pessoa umCara = new Pessoa("João",99);
		Pessoa outroCara = new Pessoa("Maria",15);
		
		System.out.println(umCara);
		System.out.println(outroCara);
		
		Pessoa x = umCara;
		x.setNome("João da Silva");
		System.out.println(x);
		
		Object y = outroCara;
		System.out.println(y);
		
		x = new Pessoa();
		System.out.println("vazio: " + x);
	}

}
