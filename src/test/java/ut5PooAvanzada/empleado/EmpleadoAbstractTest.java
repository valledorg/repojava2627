package ut5PooAvanzada.empleado;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import ut5PooAvanzada.empleado.EmpleadoAbstract;
import ut5PooAvanzada.empleado.EmpleadoGerente;
import ut5PooAvanzada.empleado.EmpleadoVendedor;

class EmpleadoAbstractTest {

    @Test
    void testCalcularSalarioGerente() {

        EmpleadoGerente gerente =
                new EmpleadoGerente(
                        "Ana",
                        "García",
                        2000,
                        500);

        assertEquals(
                2500,
                gerente.calcularSalario(),
                0.01);
    }

    @Test
    void testCalcularSalarioVendedorSinVentas() {

        EmpleadoVendedor vendedor =
                new EmpleadoVendedor(
                        "Juan",
                        "Pérez",
                        1500,
                        0.05);

        assertEquals(
                1500,
                vendedor.calcularSalario(),
                0.01);
    }

    @Test
    void testCalcularSalarioVendedorConVentas() {

        EmpleadoVendedor vendedor =
                new EmpleadoVendedor(
                        "Juan",
                        "Pérez",
                        1500,
                        0.05);

        vendedor.registrarVenta(10000);

        assertEquals(
                2000,
                vendedor.calcularSalario(),
                0.01);
    }

    @Test
    void testRegistrarVenta() {

        EmpleadoVendedor vendedor =
                new EmpleadoVendedor(
                        "Juan",
                        "Pérez",
                        1500,
                        0.05);

        vendedor.registrarVenta(3000);
        vendedor.registrarVenta(2000);

        assertEquals(
                5000,
                vendedor.getVentasRealizadas(),
                0.01);
    }

    @Test
    void testPolimorfismo() {

        EmpleadoAbstract gerente =
                new EmpleadoGerente(
                        "Ana",
                        "García",
                        2000,
                        500);

        EmpleadoAbstract vendedor =
                new EmpleadoVendedor(
                        "Juan",
                        "Pérez",
                        1500,
                        0.05);

        assertEquals(
                2500,
                gerente.calcularSalario(),
                0.01);

        assertEquals(
                1500,
                vendedor.calcularSalario(),
                0.01);
    }

    @Test
    void testToStringGerente() {

        EmpleadoGerente gerente =
                new EmpleadoGerente(
                        "Ana",
                        "García",
                        2000,
                        500);

        String texto = gerente.toString();

        assertTrue(texto.contains("Gerente"));
    }

    @Test
    void testToStringVendedor() {

        EmpleadoVendedor vendedor =
                new EmpleadoVendedor(
                        "Juan",
                        "Pérez",
                        1500,
                        0.05);

        String texto = vendedor.toString();

        assertTrue(texto.contains("Vendedor"));
    }

    @Test
    void testIdEmpleadoGenerado() {

        EmpleadoGerente gerente =
                new EmpleadoGerente(
                        "Ana",
                        "García",
                        2000,
                        500);

        assertNotNull(gerente.getIdEmpleado());
        assertFalse(gerente.getIdEmpleado().isEmpty());
    }
}