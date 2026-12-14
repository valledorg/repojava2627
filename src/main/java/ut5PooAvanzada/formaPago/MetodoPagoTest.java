
package ut5PooAvanzada.formaPago;

public class MetodoPagoTest {
	public static void main(String[] args) {
		// Crear instancias de las subclases concretas
		TarjetaCredito tarjeta = new TarjetaCredito("TC001", "1234567890123456", "Juan Perez", "123", "12/25");
		TransferenciaBancaria transferencia = new TransferenciaBancaria("TB002", "ES12345678901234567890",
				"ES98765432109876543210", "Banco Ejemplo");

		// Probar el procesamiento de pagos
		System.out.println("--- Procesando Pagos ---");
		tarjeta.procesarPago(50.75);
		transferencia.procesarPago(120.50);
		System.out.println();

		// Probar la generación de recibos
		System.out.println("--- Generando Recibos ---");
		System.out.println(tarjeta.generarRecibo());
		System.out.println("\n" + transferencia.generarRecibo());
		System.out.println();

		// Probar el reembolso de pagos
		System.out.println("--- Reembolsando Pagos ---");
		tarjeta.reembolsarPago(25.00);
		transferencia.reembolsarPago(60.25);
		System.out.println();

		// Ejemplo de polimorfismo (tratando las subclases como la superclase abstracta)
		System.out.println("--- Polimorfismo ---");
		TarjetaCredito pago1 = new TarjetaCredito("TC003", "9876543210987654", "Maria Lopez", "456", "03/26");
		TransferenciaBancaria pago2 = new TransferenciaBancaria("TB004", "US12345678901234567890",
				"GB98765432109876543210", "Otro Banco");

		pago1.procesarPago(75.99);
		System.out.println(pago1.generarRecibo());

		pago2.reembolsarPago(30.50);
		System.out.println(pago2.generarRecibo());
	}
}
