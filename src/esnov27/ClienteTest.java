package esnov27;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		// inizializzazione campi dell'istanza
		
		mioCliente.IDcliente = 999; // assegno l'ID al cliente
		mioCliente.nuovo = false; // dichiaro che il cliente è un cliente già esistente, quindi nuovo è false
		mioCliente.totAcquisti = 95.47 + 87.93 + 102.38; // verifico l'importo totale dei suoi acquisti
		
		// metodo di stampa della scheda cliente
		mioCliente.displayInfoCliente();

	}

}
