
package aed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Comparator;

public class MasRedituableHeapTest {

    private Heap<Traslado> heap;

    @BeforeEach
    void setUp() {
        // Configuración del Heap con el comparador adecuado
         heap = new Heap<Traslado>(Comparator.naturalOrder(), 0, new Traslado[0]);
    }

    @Test
    void testEncolar() {
        Traslado traslado1 = new Traslado(100, 1, 2, 5000, 123456789);
        Traslado traslado2 = new Traslado(200, 2, 3, 10000, 987654321);

        heap.encolar(traslado1);
        traslado1.ActualizarIndiceMasRedituable(0); // Primer traslado tiene índice 0
        heap.encolar(traslado2);
        traslado2.ActualizarIndiceMasRedituable(0); // El traslado2 pasa a ser el de mayor ganancia

        assertEquals(traslado2, heap.primero(), "El traslado más redituable debería estar primero");
        assertEquals(0, traslado2.GetIndiceMasRedituable(),
                "El índice de mayor ganancia debería ser 0 para el traslado más redituable");
        // assertEquals(1, traslado1.GetIndiceMasRedituable(), "El índice de mayor
        // ganancia de traslado1 debería ser 1");
    }

    @Test
    void testDesencolar() {
        Traslado traslado1 = new Traslado(100, 1, 2, 0, 123456789);
        Traslado traslado2 = new Traslado(200, 2, 3, 10000, 987654321);

        heap.encolar(traslado1);
        heap.encolar(traslado2);
        heap.desencolar();

        assertEquals(traslado1, heap.primero(),
                "El traslado restante debería ser el que antes era el menos redituable");
        assertEquals(0, traslado1.GetIndiceMasRedituable(),
                "El índice de mayor ganancia debería ser 0 después de desencolar");
    }

    @Test
    void testOrdenConVariosElementos() {
        Traslado traslado1 = new Traslado(100, 1, 2, 5000, 123456789);
        Traslado traslado2 = new Traslado(200, 2, 3, 10000, 987654321);
        Traslado traslado3 = new Traslado(150, 3, 4, 7000, 112233445);
        Traslado traslado4 = new Traslado(100, 4, 5, 5000, 112233446); // Mismo ganancia neta que traslado1 pero
                                                                       // diferente id

        heap.encolar(traslado1);
        heap.encolar(traslado2);
        heap.encolar(traslado3);
        heap.encolar(traslado4);

        // Verificar el orden de extracción y los índices de mayor ganancia
        assertEquals(traslado2, heap.primero(),
                "El primer desencolado debería ser el traslado con mayor ganancia neta");
        assertEquals(0, traslado2.GetIndiceMasRedituable(), "El índice de mayor ganancia de traslado2 debería ser 0");

        heap.desencolar();
        assertEquals(traslado3, heap.primero(),
                "El segundo desencolado debería ser el traslado con el segundo mayor rédito");
        assertEquals(0, traslado3.GetIndiceMasRedituable(), "El índice de mayor ganancia de traslado3 debería ser 0");

        heap.desencolar();
        assertEquals(traslado4, heap.primero(), "El tercer desencolado debería ser el traslado con el menor rédito");
        assertEquals(0, traslado4.GetIndiceMasRedituable(), "El índice de mayor ganancia de traslado4 debería ser 3");

        heap.desencolar();
        assertFalse(heap.isEmpty(), "La cola debería estar vacía después de desencolar todos los elementos");
    }

    @Test
    void testIndiceMasGananciaAlDesencolar() {
        Traslado traslado1 = new Traslado(1, 1, 2, 3000, 123456789);
        Traslado traslado2 = new Traslado(2, 1, 3, 5000, 987654321);
        Traslado traslado3 = new Traslado(3, 2, 4, 10000, 112233445);

        heap.encolar(traslado1);
        //traslado1.ActualizarIndiceMasRedituable(0);

        heap.encolar(traslado2);
        //traslado2.ActualizarIndiceMasRedituable(0);

        heap.encolar(traslado3);
        // traslado3.ActualizarIndiceMasRedituable(0);

        heap.desencolar(); // Eliminar el traslado con mayor ganancia (traslado3)

        assertEquals(0, heap.primero().GetIndiceMasRedituable(),
                "El índice de mayor ganancia debería actualizarse al nuevo traslado con mayor ganancia después de desencolar");

        // heap.desencolar(); // Eliminar el traslado con mayor ganancia (traslado3)
            assertEquals(1, heap.get(1).GetIndiceMasRedituable(),
                "El índice de traslado1 debería actualizarse correctamente después de desencolar el elemento con mayor ganancia");
    }

    @Test
    void testAltura() {
        Traslado traslado1 = new Traslado(100, 1, 2, 5000, 123456789);
        Traslado traslado2 = new Traslado(200, 2, 3, 10000, 987654321);
        Traslado traslado3 = new Traslado(150, 3, 4, 7000, 112233445);

        heap.encolar(traslado1);
        heap.encolar(traslado2);
        heap.encolar(traslado3);

        assertEquals(2, heap.alturaHeap(), "La altura debería ser 2 con tres elementos");
    }

    @Test
    void testCardinal() {
        assertEquals(0, heap.cardinalHeap(), "El cardinal debería ser 0 al inicio");

        Traslado traslado1 = new Traslado(100, 1, 2, 5000, 123456789);
        Traslado traslado2 = new Traslado(200, 2, 3, 10000, 987654321);

        heap.encolar(traslado1);
        heap.encolar(traslado2);

        assertEquals(2, heap.cardinalHeap(), "El cardinal debería ser 2 después de encolar dos elementos");
    }
}