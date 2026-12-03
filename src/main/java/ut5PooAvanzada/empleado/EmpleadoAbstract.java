package ut5PooAvanzada.empleado;

import java.util.UUID;

public abstract class EmpleadoAbstract {

	/*
	 * En java la clase java.util.UUID representa un identificador unico unviersal,
	 * que es un numero de 128 bits diseñado para tener probabilidad extremadamente
	 * baja de colision (de que haya dos iguales)
	 * 
	 */

	// 1. Atributo nombre
	private String nombre;
	// 2. Atributo apellido
	private String apellido;
	// 3. Atributo idEmpleado
	private String idEmpleado;
	// 4. Atributo salarioBase
	private double salarioBase;

	/*
	 * Una aclaración: aunque una clase abstracta no se puede instanciar
	 * directamente, se crea un constructor en la clase abstracta para inicializar
	 * los atributos comunes. Las clases abstractas a menudo contienen atributos que
	 * son comunes a todas sus subclases concretas.
	 */

	// 5. Constructor
	public EmpleadoAbstract(String nombre, String apellido, double salarioBase) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.idEmpleado = UUID.randomUUID().toString();
		this.salarioBase = salarioBase;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getIdEmpleado() {
		return idEmpleado;
	}

	// Metodo abstracto calcularSalario
	public abstract double calcularSalario();

	@Override
	public String toString() {
		return "EmpleadoAbstract [nombre=" + nombre + ", apellido=" + apellido + ", idEmpleado=" + idEmpleado
				+ ", salarioBase=" + salarioBase + "]";
	}

}
