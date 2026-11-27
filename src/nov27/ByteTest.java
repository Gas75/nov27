package nov27;

public class ByteTest {

	public static void main(String[] args) {
		byte b1 = 1, b2 = 2, b3; // dichiaro tre variabili byte, due le inizializzo
		// b3 = b1 + b2; operazione negata dal compilatore: la somma di due byte per Java è un int (32 bit non entrano in 8 bit)
		// soluzione 1
		b3 = (byte)(b1 + b2); // casting del tipo primitivo: (byte) converte il risultato della somma nel tipo desiderato
		// soluzione 2
		int b4 = b1 + b2; // assegnazione del risultato di tipo int a una variabile di tipo int
		
		System.out.println("b3 = " + b3 + ", b4 = " + b4);
	}

}