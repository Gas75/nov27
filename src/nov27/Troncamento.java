package nov27;

public class Troncamento {

	public static void main(String[] args) {
		int num1 = 70;
		int num2 = 80;
		// la somma dei due int in questione sfora il range dei byte...
		byte b3 = (byte)(num1 + num2);
		System.out.println(b3);
		// xxxxxxxx xxxxxxxx xxxxxxxx xxxxxxxx (memoria dedicata agli int, 32 bit)
		//							  xxxxxxxx (memoria dedicata ai byte, 8 bit)
		// xxxxxxxx xxxxxxxx xxxxxxxx 		   (informazioni di memoria perse nell'operazione di casting (byte))
	}

}