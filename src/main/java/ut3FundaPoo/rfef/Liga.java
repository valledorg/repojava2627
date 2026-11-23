package ut3FundaPoo.rfef;

import java.util.Random;

public class Liga {

	private EquipoFutbol equipo1;
	private EquipoFutbol equipo2;
	private EquipoFutbol equipo3;
	private EquipoFutbol equipo4;

	public Liga(EquipoFutbol equipo1, EquipoFutbol equipo2, EquipoFutbol equipo3, EquipoFutbol equipo4) {
		super();
		this.equipo1 = equipo1;
		this.equipo2 = equipo2;
		this.equipo3 = equipo3;
		this.equipo4 = equipo4;
	}

	public EquipoFutbol getEquipo1() {
		return equipo1;
	}

	public void setEquipo1(EquipoFutbol equipo1) {
		this.equipo1 = equipo1;
	}

	public EquipoFutbol getEquipo2() {
		return equipo2;
	}

	public void setEquipo2(EquipoFutbol equipo2) {
		this.equipo2 = equipo2;
	}

	public EquipoFutbol getEquipo3() {
		return equipo3;
	}

	public void setEquipo3(EquipoFutbol equipo3) {
		this.equipo3 = equipo3;
	}

	public EquipoFutbol getEquipo4() {
		return equipo4;
	}

	public void setEquipo4(EquipoFutbol equipo4) {
		this.equipo4 = equipo4;
	}

	@Override
	public String toString() {
		return "Liga [equipo1=" + equipo1 + ", equipo2=" + equipo2 + ", equipo3=" + equipo3 + ", equipo4=" + equipo4
				+ "]";
	}

	public void simularPartido(EquipoFutbol equipoLocal, EquipoFutbol equipoVisitante) {
		Random random = new Random();
		int golesEquipo1 = random.nextInt(5); // Goles aleatorios entre 0 y 4
		int golesEquipo2 = random.nextInt(5);

		System.out.println(equipoLocal.getNombreEquipo() + " " + golesEquipo1 + " - " + golesEquipo2 + " "
				+ equipoVisitante.getNombreEquipo());

		if (golesEquipo1 > golesEquipo2) {
			equipoLocal.setPuntos(equipoLocal.getPuntos() + 3);
		} else if (golesEquipo1 < golesEquipo2) {
			equipoVisitante.setPuntos(equipoVisitante.getPuntos() + 3);
		} else {
			equipoLocal.setPuntos(equipoLocal.getPuntos() + 1);
			equipoVisitante.setPuntos(equipoVisitante.getPuntos() + 1);
		}
	}

	public void listarPuntos() {
		System.out.println(this.equipo1.getNombreEquipo() + " tiene: " + equipo1.getPuntos() + " puntos");
		System.out.println(this.equipo2.getNombreEquipo() + " tiene: " + equipo2.getPuntos() + " puntos");
		System.out.println(this.equipo3.getNombreEquipo() + " tiene: " + equipo3.getPuntos() + " puntos");
		System.out.println(this.equipo4.getNombreEquipo() + " tiene: " + equipo4.getPuntos() + " puntos");
	}
}
