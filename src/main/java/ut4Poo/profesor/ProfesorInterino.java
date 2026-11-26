package ut4Poo.profesor;

import java.util.Calendar;

public class ProfesorInterino extends Profesor {

	private Calendar fechaInicioInterinidad;

	public ProfesorInterino(String dniProfesor, String nombre, String apellidos, int edad, Asignaturas modulo,
			Calendar fechaInicioInterinidad) {
		super(dniProfesor, nombre, apellidos, edad, modulo);
		this.fechaInicioInterinidad = fechaInicioInterinidad;
	}

	@Override
	public void importeNomina(float sueldoBase, float complementos) {
		nomina = sueldoBase + complementos - 100;
	}
}