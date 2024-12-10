package aed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Arrays;

public class InfoCiudadesTest {

    private InfoCiudades infoCiudades;

    @BeforeEach
    public void setUp() {
        infoCiudades = new InfoCiudades(5);
    }

    @Test
    public void testCiudadesConMasGananciaYMasPerdida() {
        // Inicialmente todas las ciudades tienen ganancia y pérdida 0
        assertEquals(Arrays.asList(0, 1, 2, 3, 4), infoCiudades.ConMasGanancia());
        assertEquals(Arrays.asList(0, 1, 2, 3, 4), infoCiudades.ConMasPerdida());
        
        // Modifica la ganancia y pérdida de varias ciudades y verifica el estado
        infoCiudades.sumarGanancia(0, 60);
        assertEquals(Arrays.asList(0), infoCiudades.ConMasGanancia());
        
        infoCiudades.sumarPerdida(1, 30);
        assertEquals(Arrays.asList(1), infoCiudades.ConMasPerdida());
        
        // Más cambios y verificaciones
        infoCiudades.sumarGanancia(2, 70);  // empate en ganancia
        assertEquals(Arrays.asList(2), infoCiudades.ConMasGanancia());

        infoCiudades.sumarGanancia(0, 10);  // empate en ganancia
        assertEquals(Arrays.asList(2, 0), infoCiudades.ConMasGanancia());
        
        infoCiudades.sumarPerdida(3, 50);  // empate en pérdida
        infoCiudades.sumarPerdida(1, 20);  // empate en pérdida
        assertEquals(Arrays.asList(3,1), infoCiudades.ConMasPerdida());

        assertEquals(Arrays.asList(3, 1), infoCiudades.ConMasPerdida());
    }

    @Test
    public void testCiudadConMayorSuperavit() {
        // Inicialmente, todas tienen superávit 0
        assertEquals(0, infoCiudades.CiudadMayorSuperavit());

        // Cambia ganancias y pérdidas y verifica el superávit
        infoCiudades.sumarGanancia(2, 100);
        infoCiudades.sumarPerdida(2, 20);
        assertEquals(2, infoCiudades.CiudadMayorSuperavit());

        infoCiudades.sumarGanancia(3, 80);
        infoCiudades.sumarPerdida(3, 10);
        assertEquals(2, infoCiudades.CiudadMayorSuperavit());  // La ciudad 2 sigue teniendo mayor superávit

        infoCiudades.sumarGanancia(3, 20);  // Ahora la ciudad 3 debería tener mayor superávit
        assertEquals(3, infoCiudades.CiudadMayorSuperavit());
    }
}
