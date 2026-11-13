package ut3FundaPoo.adif;

public class Tren {
	
	private Locomotora locomotora;
	private Maquinista responsable;
	private int numVagones;
	
	Vagon vagon1;
	Vagon vagon2;
	Vagon vagon3;
	Vagon vagon4;
	Vagon vagon5;
	
	public Tren(Locomotora locomotora, Maquinista responsable) {
		super();
		this.locomotora = locomotora;
		this.responsable = responsable;
	}
	
	
	public void enganchaVagon(Vagon vagonAEnganchar) {
		
		if (numVagones >= 5) {
			
			System.out.println("El tren no admite mas vagones");
			
		} else {
			
			numVagones++;
			
			switch (numVagones) {
			
			case 1: 
				vagon1 = vagonAEnganchar;
				break;
			case 2: 
				vagon2 = vagonAEnganchar;
				break;
			case 3: 
				vagon3 = vagonAEnganchar;
				break;
			case 4: 
				vagon4 = vagonAEnganchar;
				break;
			case 5: 
				vagon5 = vagonAEnganchar;
				break;
			
			}
		}
	}
}
