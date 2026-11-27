package nov27;

public class IncrementoDecremento {

	public static void main(String[] args) {
		int i = 15, a = i++, b = i, c = ++i, d = i; // tutte variabili int, separate da virgola
		System.out.println("a = " + a); // i è post incrementato, viene prima copiato il suo valore in a
		System.out.println("b = " + b); // b stampa i dopo l'incremento
		System.out.println("c = " + c); // i è in pre incremento, viene prima incrementato e poi copiato in c
		System.out.println("d = " + d); // d ristampa i dopo l'incremento già avvenuto
		
		int j = 7, e = j--, f = j, g = --j, h = j;
		System.out.println("e = " + e); // j è in post decremento, viene prima copiato il suo valore in e
		System.out.println("f = " + f); // f stampa i dopo il decremento
		System.out.println("g = " + g); // i è in pre decremento, viene prima decrementato e poi copiato in g
		System.out.println("h = " + h); // h ristampa j dopo il decremento già avvenuto
	}

}
