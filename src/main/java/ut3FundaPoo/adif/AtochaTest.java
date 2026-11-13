package ut3FundaPoo.adif;

public class AtochaTest {

	public static void main(String[] args) {
		
		// Creamos un maquinista
		
		Maquinista mario = new Maquinista("Mario", "35686126Q", 1000, "3");
		
		
		// Creamos un mecanico
		
		Mecanico jorge = new Mecanico("Jorge", "608210400", "Automocion");
		
		// Creamos un jefe de estacion
		
		
		JefeEstacion juan = new JefeEstacion("Juan", "74829012P", "12/03/2026");
		
		// Creamos una locomotora
		
		Locomotora locomotora = new Locomotora("1234-KLM", 115, 2021, jorge);
		
		// Creamos un tren
		
		Tren tren = new Tren(locomotora, mario);
				
		// Creamos vagones
		
		Vagon v1 = new Vagon(1, 5000, 1200, "Madera");
		Vagon v2 = new Vagon(2, 8000, 4500, "Carbón");
		Vagon v3 = new Vagon(3, 6000, 0, "Hierro");
		Vagon v4 = new Vagon(4, 4000, 500, "Arena");
		Vagon v5 = new Vagon(5, 7000, 3000, "Cobre");
		
		
		// Enganchamos vagones
		
		tren.enganchaVagon(v1);
		tren.enganchaVagon(v2);
		tren.enganchaVagon(v3);
		tren.enganchaVagon(v4);
		tren.enganchaVagon(v5);
		
		
	}

}
