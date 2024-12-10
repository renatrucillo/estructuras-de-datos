package aed;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestNuestros {

    int cantCiudades;
    Traslado[] listaTraslados;
    ArrayList<Integer> actual;
    BestEffort sistema;
    InfoCiudades InfoCiudades;
    InfoTraslados InfoTraslados;

    @BeforeEach
    void init() {
        cantCiudades = 7;
        listaTraslados = new Traslado[] {
            new Traslado(1, 0, 1, 100, 10),
            new Traslado(2, 0, 1, 400, 20),
            new Traslado(3, 3, 4, 500, 50),
            new Traslado(4, 4, 3, 500, 11),
            new Traslado(5, 1, 0, 1000, 40),
            new Traslado(6, 1, 0, 1000, 41),
            new Traslado(7, 6, 3, 2000, 42)
        };
        sistema = new BestEffort(cantCiudades, listaTraslados);
        InfoCiudades = new InfoCiudades(cantCiudades);
        InfoTraslados = new InfoTraslados(listaTraslados);
    }

    void assertSetEquals(ArrayList<Integer> s1, ArrayList<Integer> s2) {
        assertEquals(s1.size(), s2.size());
        for (int e1 : s1) {
            boolean encontrado = false;
            for (int e2 : s2) {
                if (e1 == e2) encontrado = true;
            }
            assertTrue(encontrado, "No se encontró el elemento " + e1 + " en el arreglo " + s2.toString());
        }
    }

    // Test para BestEffort

    @Test
    void testDespacharAntiguosExcedeCantidadDisponible() {
        int[] despachados = sistema.despacharMasAntiguos(10);
        assertArrayEquals(new int[] {1, 4, 2, 5, 6, 7, 3}, despachados, "Los traslados más antiguos no se despacharon en el orden esperado.");
    }

    @Test
    void testCalculoGananciaPromedioTraslados() {
        sistema.despacharMasRedituables(3);
        assertEquals(1333, sistema.gananciaPromedioPorTraslado(), "La ganancia promedio por traslado no es la esperada.");
    }

    // Tests para InfoCiudades
    @Test
    void testActualizacionHeapSuperavitPorGanancia() {
        InfoCiudades.sumarGanancia(2, 1000);
        assertEquals(2, InfoCiudades.CiudadMayorSuperavit(), "La ciudad con mayor superávit no fue actualizada correctamente.");
    }

    @Test
    void testActualizarListaCiudadesConMayorGanancia() {
        InfoCiudades.sumarGanancia(0, 500);
        InfoCiudades.sumarGanancia(1, 500);
        ArrayList<Integer> esperado = new ArrayList<>(Arrays.asList(0, 1));
        assertSetEquals(esperado, InfoCiudades.ConMasGanancia());
    }

    // Tests para InfoTraslados
    @Test
    void testDespacharAntiguoReduceCantidad() {
        int cantAntes = InfoTraslados.cardinalTraslados();
        InfoTraslados.despacharMasAntiguo();
        assertEquals(cantAntes - 1, InfoTraslados.cardinalTraslados(), "La cantidad de traslados no se decrementó correctamente al despachar el más antiguo.");
    }

    @Test
    void testDespacharRedituableReduceCantidad() {
        int cantAntes = InfoTraslados.cardinalTraslados();
        InfoTraslados.despacharRedituable();
        assertEquals(cantAntes - 1, InfoTraslados.cardinalTraslados(), "La cantidad de traslados no se decrementó correctamente al despachar el más redituable.");
    }

    @Test
    void testDespachosImpactanGananciaPromedio() {
        sistema.despacharMasRedituables(2);
        assertEquals(1500, sistema.gananciaPromedioPorTraslado(), "La ganancia promedio no se calculó correctamente.");
        sistema.despacharMasRedituables(1);
        assertEquals(1333, sistema.gananciaPromedioPorTraslado(), "La ganancia promedio no se actualizó correctamente después del despacho.");
    }

    @Test
    void testDespachoConGananciaNetaIgualParaCiudades() {
        Traslado[] traslados = {
            new Traslado(1, 0, 1, 300 ,10),
            new Traslado(2, 1, 0, 300, 11)
        };
        BestEffort sistema = new BestEffort(2, traslados);
        sistema.despacharMasRedituables(2);
        ArrayList<Integer> ciudadesMayorGanancia = sistema.ciudadesConMayorGanancia();
        assertTrue(ciudadesMayorGanancia.contains(0) && ciudadesMayorGanancia.contains(1),
            "Error: Las ciudades con mayor ganancia deberían ser [0, 1]");
        ArrayList<Integer> ciudadesMayorPerdida = sistema.ciudadesConMayorPerdida();
        assertTrue(ciudadesMayorPerdida.contains(0) && ciudadesMayorPerdida.contains(1),
            "Error: Las ciudades con mayor pérdida deberían ser [0, 1]");
        int ciudadMayorSuperavit = sistema.ciudadConMayorSuperavit();
        assertEquals(1, ciudadMayorSuperavit, "Error: se espera ciudad 0 pues se desempata por mayor id");
    }

    @Test
    void testDespacharMasRedituablesPriorizaId() {
        Traslado[] traslados = {
            new Traslado(1, 0, 1, 300, 10),
            new Traslado(2, 1, 0, 300, 11)
        };
        BestEffort sistema = new BestEffort(2, traslados);
        int[] despachados = sistema.despacharMasRedituables(1);
        assertEquals(2, despachados[0], "Error: Se esperaba que el traslado con id 2 fuera el primero en ser despachado.");
    }

    @Test
    void testTodasCiudadesEnMayorGananciaYPerdidaSinDespachos() {
        Traslado[] traslados = {
            new Traslado(1, 0, 1, 500, 1),
            new Traslado(2, 2, 3, 300, 2),
            new Traslado(3, 1, 2, 400, 3),
            new Traslado(4, 3, 0, 200, 4)
        };
        BestEffort sistema = new BestEffort(4, traslados);
        ArrayList<Integer> ciudadesGanancia = sistema.ciudadesConMayorGanancia();
        ArrayList<Integer> ciudadesPerdida = sistema.ciudadesConMayorPerdida();
        assertEquals(4, ciudadesGanancia.size(), "La lista de mayor ganancia debió contener todas las ciudades.");
        assertEquals(4, ciudadesPerdida.size(), "La lista de mayor pérdida debió contener todas las ciudades.");
    }

    @Test
    void testDespachosImpactanSuperavitGananciaYPerdida() {
        Traslado[] traslados = {
            new Traslado(1, 0, 1, 500, 1),
            new Traslado(2, 2, 3, 300, 2),
            new Traslado(3, 1, 2, 400, 3),
            new Traslado(4, 3, 0, 200, 4)
        };
        BestEffort sistema = new BestEffort(4, traslados);
        sistema.despacharMasRedituables(2);
        assertEquals(0, sistema.ciudadConMayorSuperavit(), "Error en ciudad con mayor superávit.");
        assertTrue(sistema.ciudadesConMayorGanancia().contains(0), "Error en ciudades con mayor ganancia.");
        assertTrue(sistema.ciudadesConMayorPerdida().contains(1), "Error en ciudades con mayor pérdida.");
    }

    @Test
    void testAgregarYDespacharTrasladosEnOrdenRentabilidad() {
        Traslado[] traslados = {
            new Traslado(1, 0, 1, 300, 1),
            new Traslado(2, 1, 2, 500, 2),
            new Traslado(3, 2, 0, 100, 3)
        };
        InfoTraslados Info = new InfoTraslados(traslados);
        Traslado trasladoMasRedituable = Info.trasladoMasRedituable();
        assertEquals(2, trasladoMasRedituable.id(), "El traslado más rentable debería ser el con id 2.");
        Info.despacharRedituable();
        trasladoMasRedituable = Info.trasladoMasRedituable();
        assertEquals(1, trasladoMasRedituable.id(), "El traslado más rentable ahora debería ser el con id 1.");
    }

}