package ut3FundaPoo;

public class Comandos {

	public static void main(String[] args) {

		System.out.println("=== CHULETA DE ATAJOS DE ECLIPSE (WINDOWS / LINUX) ===");

		// 1. AUTOCOMPLETADO Y PLANTILLAS (Escribe la palabra + Ctrl + Espacio)
		// sysout + Ctrl + Espacio -> System.out.println();
		// main + Ctrl + Espacio -> public static void main(String[] args)
		// for + Ctrl + Espacio -> Bucle for tradicional con índice
		// foreach + Ctrl + Espacio -> Bucle for-each para recorrer listas/arrays
		// while + Ctrl + Espacio -> Bucle while
		// if / ifelse + Ctrl + Espacio -> Condicionales
		// try + Ctrl + Espacio -> Bloque try-catch

		// 2. GENERACIÓN DE CÓDIGO POO (Menú Source)
		// Alt + Shift + S -> Abre el menú de generación automática:
		// * Generate Getters and Setters...
		// * Generate Constructor using Fields...
		// * Generate toString()...
		// * Generate hashCode() and equals()...

		// 3. CORRECCIÓN DE ERRORES E IMPORTS
		// Ctrl + 1 -> Quick Fix (Soluciones rápidas a líneas en rojo/amarillo)
		// Ctrl + Shift + O -> Organizar Imports (añade los que faltan y borra los que
		// sobran)

		// 4. EDICIÓN Y LIMPIEZA RÁPIDA
		// Ctrl + Shift + F -> Formatear y tabular todo el código automáticamente
		// Ctrl + D -> Borrar la línea actual completa
		// Ctrl + Alt + Flecha Arriba/Abajo -> Duplicar línea actual
		// Alt + Flecha Arriba/Abajo -> Mover línea o bloque seleccionado
		// Ctrl + / (o Ctrl + 7) -> Comentar / Descomentar selección
		// Alt + Shift + R -> Renombrar variable, método o clase en todo el proyecto

		// 5. EJECUCIÓN Y DEPURACIÓN (DEBUG)
		// Ctrl + F11 -> Ejecutar programa (Run)
		// F11 -> Ejecutar en modo Debug
		// F6 -> Avanzar a la siguiente línea en modo Debug (Step Over)
		// F8 -> Continuar ejecución hasta el siguiente Breakpoint (Resume)

		// 6. NAVEGACIÓN
		// Ctrl + Clic encima de un método/clase -> Te lleva a su definición
		// Ctrl + F -> Buscar y reemplazar texto en el archivo actual
		// Ctrl + H -> Buscar texto en todo el proyecto

		System.out.println("¡Lista cargada! Pulsa Ctrl + Shift + F para probar el autoformato.");
	}
}
