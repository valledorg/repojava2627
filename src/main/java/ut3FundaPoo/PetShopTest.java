package ut3FundaPoo;

public class PetShopTest {

	public static void main(String[] args) {
		
		PetShop tienda = new PetShop("PetShop", "Calle Mayor 1");
		Cliente cliente = new Cliente("Mario", "Calle Sol 5");
		Perro perro = new Perro("Junior", 5, "American Bully XL");
 
		cliente.comprarPerro(perro);
		tienda.agregarCliente(cliente);
 
		perro.hacerRuido();
		System.out.println(tienda);
	}
}
