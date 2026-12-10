package ut4Poo;

/*
 * =====================================================================
 *  CHULETA UT4 - POO EN JAVA  (un solo archivo, compila tal cual)
 *  Eclipse: pega este archivo en src/ (si tu proyecto usa package,
 *  añade arriba la línea "package tu.paquete;").
 *  Ejecuta con: Run As > Java Application  (tiene main al final)
 * =====================================================================
 *
 *  INDICE
 *  1. Clase abstracta + herencia + super + @Override
 *  2. Validaciones con IllegalArgumentException (setters)
 *  3. Enum (interno y externo)
 *  4. equals / hashCode / toString
 *  5. Polimorfismo e instanceof
 *  6. Constructores encadenados this(...) y constantes
 *  7. Protected / private / static / final
 *  8. Interfaces
 *  9. Excepciones: try / catch / throws / propia
 * 10. Listas, bucles, Random, Math
 * 11. Maven: dependencias (JFreeChart, Jasypt)
 * 12. Errores típicos y checklist de examen
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// =====================================================================
// 3. ENUM EXTERNO (archivo propio en un examen real: Marca.java)
// =====================================================================
enum Marca {
	BOSCH, SAMSUNG, LG
}

// =====================================================================
// 1 + 2 + 3 + 4. CLASE ABSTRACTA (modelo: Vehiculo / Profesor / Climatizador)
// =====================================================================
abstract class Vehiculo {

	// 3. ENUM INTERNO -> se usa como Vehiculo.Categorias.LUJO
	public enum Categorias {
		ECONOMICO, COMPACTO, FAMILIAR, LUJO, DEPORTIVO
	}

	// Atributos PRIVATE (encapsulación): solo se tocan con getters/setters
	private String matricula;
	private int anioFabricacion;
	private float precioAlquiler;
	protected Categorias categoria; // protected: los hijos lo ven directamente

	// CONSTRUCTOR: llama a los SETTERS para reutilizar validaciones
	public Vehiculo(String matricula, int anioFabricacion, Categorias categoria) {
		super(); // opcional, llama a Object
		setMatricula(matricula);
		this.anioFabricacion = anioFabricacion;
		this.categoria = categoria;
	}

	// 2. VALIDACIÓN en el setter
	public void setMatricula(String matricula) {
		// isEmpty(): ""        isBlank(): "" y también "   "
		if (matricula == null || matricula.isBlank()) {
			throw new IllegalArgumentException("La matrícula no puede ser nula ni vacía");
		}
		this.matricula = matricula;
	}

	public String getMatricula() {
		return matricula;
	}

	public float getPrecioAlquiler() {
		return precioAlquiler;
	}

	public void setPrecioAlquiler(float precioAlquiler) {
		this.precioAlquiler = precioAlquiler;
	}

	// MÉTODO ABSTRACTO: sin cuerpo, los hijos están OBLIGADOS a implementarlo
	public abstract void importeAlquiler(float tarifaDiaria, int dias);

	// MÉTODO CONCRETO: los hijos lo heredan tal cual (o lo sobrescriben)
	public void mostrar() {
		System.out.println(this); // llama a toString()
	}

	// 4. equals SEGURO (compara por precio, como en el ejercicio)
	@Override
	public boolean equals(Object objeto) {
		if (this == objeto)
			return true; // mismo objeto
		if (!(objeto instanceof Vehiculo))
			return false; // null o de otro tipo
		Vehiculo otro = (Vehiculo) objeto; // cast ya seguro
		return this.getPrecioAlquiler() == otro.getPrecioAlquiler();
	}

	// Si sobrescribes equals, sobrescribe hashCode con los MISMOS campos
	@Override
	public int hashCode() {
		return Float.hashCode(precioAlquiler);
	}

	// 4. toString: lo que sale con System.out.println(objeto)
	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", anioFabricacion=" + anioFabricacion + ", precioAlquiler="
				+ precioAlquiler + ", categoria=" + categoria + "]";
	}
}

// =====================================================================
// 1. HIJOS: extends + super(...) PRIMERA LÍNEA + @Override
// =====================================================================
class VehiculoTurismo extends Vehiculo {

	private int numPlazas;

	public VehiculoTurismo(String matricula, int anio, Categorias categoria, int numPlazas) {
		super(matricula, anio, categoria); // SIEMPRE primera línea
		this.numPlazas = numPlazas;
	}

	@Override
	public void importeAlquiler(float tarifaDiaria, int dias) {
		setPrecioAlquiler(tarifaDiaria * dias + 5 * numPlazas); // private del padre -> setter
	}
}

class VehiculoFurgoneta extends Vehiculo {

	private float cargaMaximaKg;

	public VehiculoFurgoneta(String matricula, int anio, Categorias categoria, float cargaMaximaKg) {
		super(matricula, anio, categoria);
		this.cargaMaximaKg = cargaMaximaKg;
	}

	@Override
	public void importeAlquiler(float tarifaDiaria, int dias) {
		// Cuidado: 0.02 es double -> hay que castear a float
		setPrecioAlquiler((float) (tarifaDiaria * dias + 0.02 * cargaMaximaKg));
	}

	// Sobrescribir toString llamando al del padre
	@Override
	public String toString() {
		return super.toString() + " [cargaMaximaKg=" + cargaMaximaKg + "]";
	}
}

// =====================================================================
// 6. CONSTRUCTORES ENCADENADOS this(...) + CONSTANTES (modelo: Electrodomestico)
// =====================================================================
class Electro {

	// static final = constante (MAYÚSCULAS). protected: la ven los hijos
	protected static final String MODELO_BASE = "7200";
	protected static final double PRECIO_BASE = 400;
	protected static final double POTENCIA_BASE = 2300;

	private Marca marca;
	private String modelo;
	private double precio;
	protected double potencia; // protected: el hijo lo usa directamente
	protected int horas;

	// Constructor por defecto -> delega en el completo
	public Electro() {
		this(Marca.BOSCH, MODELO_BASE, PRECIO_BASE, POTENCIA_BASE, 1);
	}

	// Constructor parcial -> delega en el completo
	public Electro(Marca marca, String modelo, double precio) {
		this(marca, modelo, precio, POTENCIA_BASE, 1);
	}

	// Constructor completo (el que hace el trabajo)
	public Electro(Marca marca, String modelo, double precio, double potencia, int horas) {
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.potencia = potencia;
		this.horas = horas;
	}

	public double consumoAnual() {
		return (potencia / 1000.0) * horas * 365 * 0.40397;
	}

	@Override
	public String toString() {
		return "Electro [marca=" + marca + ", modelo=" + modelo + ", precio=" + precio + ", consumo=" + consumoAnual()
				+ "]";
	}
}

class Tele extends Electro {

	private int pulgadas;

	public Tele(Marca marca, String modelo, double precio, double potencia, int horas, int pulgadas) {
		super(marca, modelo, precio, potencia, horas);
		this.pulgadas = pulgadas;
	}

	@Override
	public double consumoAnual() {
		double consumo = super.consumoAnual(); // reutiliza el cálculo del padre
		if (pulgadas > 50) {
			consumo += 30; // tasa adicional
		}
		return consumo;
	}
}

// =====================================================================
// 8. INTERFAZ: solo "contrato". Una clase puede implementar VARIAS,
//    pero solo extender UNA clase.
// =====================================================================
interface Volador {
	void volar(); // implícitamente public abstract
}

interface Nadador {
	void nadar();
}

class Pato implements Volador, Nadador {
	@Override
	public void volar() {
		System.out.println("El pato vuela");
	}

	@Override
	public void nadar() {
		System.out.println("El pato nada");
	}
}

// =====================================================================
// 9. EXCEPCIÓN PROPIA
// =====================================================================
class SaldoInsuficienteException extends Exception { // checked: obliga a try/catch o throws
	public SaldoInsuficienteException(String mensaje) {
		super(mensaje);
	}
}

// =====================================================================
// CLASE PRINCIPAL CON EJEMPLOS EJECUTABLES
// =====================================================================
public class Chuleta {

	// 9. throws: avisa de que el método puede lanzar una checked exception
	static void retirar(double saldo, double cantidad) throws SaldoInsuficienteException {
		if (cantidad > saldo) {
			throw new SaldoInsuficienteException("Saldo insuficiente");
		}
	}

	public static void main(String[] args) {

		// ---------- 1. Crear objetos y usar métodos abstractos ----------
		VehiculoTurismo t = new VehiculoTurismo("1234ABC", 2020, Vehiculo.Categorias.FAMILIAR, 5);
		VehiculoFurgoneta f = new VehiculoFurgoneta("5678XYZ", 2019, Vehiculo.Categorias.COMPACTO, 1000f);
		t.importeAlquiler(30f, 3); // 30*3 + 5*5 = 115
		f.importeAlquiler(40f, 2); // 40*2 + 0.02*1000 = 100
		System.out.println(t);
		System.out.println(f);

		// ---------- 5. POLIMORFISMO: variable del padre, objeto del hijo ----------
		List<Vehiculo> flota = new ArrayList<>();
		flota.add(t);
		flota.add(f);
		// new Vehiculo(...) -> ERROR: es abstracta, no se puede instanciar

		for (Vehiculo v : flota) { // for-each
			v.importeAlquiler(25f, 4); // se ejecuta la versión del hijo real
			if (v instanceof VehiculoTurismo) { // instanceof: ¿qué tipo es realmente?
				System.out.println("Es turismo");
			} else if (v instanceof VehiculoFurgoneta) {
				System.out.println("Es furgoneta");
			}
		}

		// Cast a hijo para usar métodos propios del hijo
		Vehiculo v0 = flota.get(0);
		if (v0 instanceof VehiculoTurismo) {
			VehiculoTurismo turismo = (VehiculoTurismo) v0;
			System.out.println("Cast OK: " + turismo.getMatricula());
		}

		// ---------- 4. equals vs == ----------
		System.out.println("t.equals(f): " + t.equals(f)); // compara por precio
		String a = new String("hola"), b = new String("hola");
		System.out.println("a == b: " + (a == b)); // false (referencias)
		System.out.println("a.equals(b): " + a.equals(b)); // true (contenido)

		// ---------- 2. Excepción de validación ----------
		try {
			new VehiculoTurismo("", 2020, Vehiculo.Categorias.LUJO, 4); // matrícula vacía
		} catch (IllegalArgumentException e) { // unchecked: no obliga a capturar
			System.out.println("Error controlado: " + e.getMessage());
		}

		// ---------- 3. ENUM: valores, comparación, switch ----------
		Vehiculo.Categorias c = Vehiculo.Categorias.LUJO;
		System.out.println(c + " | posición " + c.ordinal()); // LUJO | posición 3
		for (Vehiculo.Categorias cat : Vehiculo.Categorias.values()) { // recorrer enum
			System.out.print(cat + " ");
		}
		System.out.println();
		Marca m = Marca.valueOf("LG"); // de String a enum
		switch (m) {
		case BOSCH:
			System.out.println("Bosch");
			break; // sin break "cae" al siguiente case
		case LG:
			System.out.println("LG");
			break;
		default:
			System.out.println("Otra");
		}
		System.out.println(c == Vehiculo.Categorias.LUJO); // en enums se puede comparar con ==

		// ---------- 6. Herencia con super.metodo() ----------
		Tele tele = new Tele(Marca.LG, "LH89", 600, 220, 4, 65);
		System.out.println(tele);

		// ---------- 8. Interfaces ----------
		Pato pato = new Pato();
		pato.volar();
		pato.nadar();
		Volador vol = pato; // se puede referenciar por la interfaz
		vol.volar();

		// ---------- 9. try / catch / finally con checked ----------
		try {
			retirar(100, 500);
		} catch (SaldoInsuficienteException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			System.out.println("finally: se ejecuta SIEMPRE");
		}

		// Varias excepciones en un catch
		try {
			int[] arr = new int[2];
			arr[5] = 1;
		} catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
			System.out.println("Capturado: " + e);
		}

		// ---------- 10. Random, Math, bucles ----------
		Random random = new Random();
		int n = random.nextInt(3); // 0, 1 o 2
		System.out.println("Aleatorio 0-2: " + n);
		System.out.println(Math.PI + " " + Math.pow(2, 3) + " " + Math.sqrt(16) + " " + Math.abs(-4));
		System.out.println((int) 3.9 + " " + (double) 5 / 2 + " " + 5 / 2); // 3 2.5 2 (división entera)

		for (int i = 1; i <= 3; i++)
			System.out.print(i + " ");
		System.out.println();

		int k = 0;
		while (k < 3) { // while
			k++;
		}
		do { // do-while: se ejecuta al menos 1 vez
			k--;
		} while (k > 0);

		// Strings útiles
		String s = "Hola Mundo";
		System.out.println(s.length() + " " + s.toUpperCase() + " " + s.substring(0, 4) + " " + s.contains("Mun")
				+ " " + s.charAt(0) + " " + s.equalsIgnoreCase("hola mundo"));

		// ArrayList útil: add, get, size, remove, contains, isEmpty
		List<String> nombres = new ArrayList<>();
		nombres.add("Ana");
		nombres.add("Luis");
		nombres.remove("Ana");
		System.out.println(nombres.size() + " " + nombres.get(0) + " " + nombres.contains("Luis"));
	}
}

/*
 * =====================================================================
 * 7. MODIFICADORES DE ACCESO
 * =====================================================================
 *  private    -> solo la propia clase
 *  (nada)     -> mismo paquete
 *  protected  -> mismo paquete + clases hijas
 *  public     -> todos
 *
 *  static     -> pertenece a la clase, no al objeto (Math.PI, main)
 *  final      -> variable: constante | método: no se sobrescribe | clase: no se hereda
 *  abstract   -> clase: no instanciable | método: sin cuerpo, obligatorio en hijos
 *
 * =====================================================================
 * 11. MAVEN: pom.xml (dentro de <dependencies>)
 * =====================================================================
 *  JFreeChart:
 *    <dependency>
 *      <groupId>org.jfree</groupId>
 *      <artifactId>jfreechart</artifactId>
 *      <version>1.5.6</version>
 *    </dependency>
 *
 *  Jasypt:
 *    <dependency>
 *      <groupId>org.jasypt</groupId>
 *      <artifactId>jasypt</artifactId>
 *      <version>1.9.3</version>
 *    </dependency>
 *
 *  Si el import sale en rojo: guarda el pom.xml y
 *  clic derecho proyecto > Maven > Update Project (Alt+F5).
 *
 *  JFreeChart (gráfico de líneas/barras a PNG):
 *    DefaultCategoryDataset ds = new DefaultCategoryDataset();
 *    ds.addValue(coste, "serie", "categoria");
 *    JFreeChart g = ChartFactory.createLineChart("Título", "Eje X", "Eje Y",
 *            ds, PlotOrientation.VERTICAL, true, true, false);   // createBarChart igual
 *    ChartUtils.saveChartAsPNG(new File("grafico.png"), g, 900, 550);
 *
 *  Jasypt (contraseñas):
 *    BasicPasswordEncryptor enc = new BasicPasswordEncryptor();
 *    String hash = enc.encryptPassword("clave");        // cambia cada vez
 *    boolean ok  = enc.checkPassword("clave", hash);    // así se verifica
 *
 * =====================================================================
 * 12. ERRORES TÍPICOS Y CHECKLIST
 * =====================================================================
 *  [ ] package = el que pide el enunciado (carpeta = package)
 *  [ ] Nombres de clases/atributos/métodos EXACTOS al enunciado
 *  [ ] super(...) es la primera línea del constructor del hijo
 *  [ ] Todos los métodos abstractos implementados con @Override
 *  [ ] Atributos private + getters/setters
 *  [ ] Validaciones: < 0 o <= 0 ? isEmpty o isBlank ? (leer bien)
 *  [ ] Mensaje de la excepción tal cual lo pide el enunciado
 *  [ ] equals con instanceof (sin ClassCastException) + hashCode
 *  [ ] toString con TODOS los atributos pedidos
 *  [ ] Strings se comparan con equals, nunca con ==
 *  [ ] float vs double: 0.02 * x es double -> (float) delante
 *  [ ] 5 / 2 = 2 (enteros); usa 5 / 2.0 para decimales
 *  [ ] import de lo que uses: java.util.List, java.util.ArrayList...
 *  [ ] Guarda (Ctrl+S) y mira la pestaña Problems antes de entregar
 *
 *  ATAJOS ECLIPSE
 *  Ctrl+Shift+O  -> organizar imports
 *  Ctrl+Shift+F  -> formatear código
 *  Ctrl+Space    -> autocompletar
 *  Ctrl+1        -> sugerencia de arreglo (quick fix)
 *  Alt+Shift+S   -> menú Source: generar constructor, getters/setters,
 *                   toString(), equals() y hashCode()
 *  Ctrl+Shift+/  -> comentar bloque     Ctrl+/ -> comentar línea
 *  syso + Ctrl+Space -> System.out.println();   main + Ctrl+Space -> main()
 */
