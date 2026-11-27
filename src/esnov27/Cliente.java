package esnov27;

public class Cliente {
	public int IDcliente; // variabile numerica intera, tipo pertinente int
	public boolean nuovo = true; // variabile tipo boolean, indica che nuovo potrà valere true (vero) o false (falso)
	public double totAcquisti; // variabile numerica decimale, tipo pertinente double (double sta per decimale)
	
	public void displayInfoCliente() {
		System.out.println("ID cliente: " + IDcliente);
		System.out.println("Cliente Nuovo: " + nuovo);
		System.out.println("Totale Acquisti: " + totAcquisti + "€");
	}
}
