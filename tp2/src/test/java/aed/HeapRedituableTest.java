package aed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Comparator;

public class HeapRedituableTest {

    private Heap<Traslado> heap;
    private Traslado[] listaTraslados;

    @BeforeEach
    public void setUp() {
        // Definición de los traslados
        listaTraslados = new Traslado[] {
                new Traslado(1, 0, 1, 100, 10),
                new Traslado(2, 0, 1, 400, 20),
                new Traslado(3, 3, 4, 500, 50),
                new Traslado(4, 4, 3, 500, 11),
                new Traslado(5, 1, 0, 1000, 40),
                new Traslado(6, 1, 0, 1000, 41),
                new Traslado(7, 6, 3, 2000, 42)
        };

        // Definición del comparador
        Comparator<Traslado> comparador = Comparator.comparingInt(Traslado::gananciaNeta)
                .thenComparingInt(t -> t.id());

        // Inicializar el heap con el comparador
        heap = new Heap<>(comparador, 2, listaTraslados);
    }

    @Test
    public void testEncolarYDesencolar() {
        // Test encolar
        Traslado nuevoTraslado = new Traslado(8, 5, 2, 3000, 30);
        heap.encolar(nuevoTraslado);
        Traslado segundo = heap.get(1);

        assertEquals(8, heap.cardinalHeap());
        assertEquals(nuevoTraslado, heap.primero());

        heap.desencolar();

        assertEquals(7, heap.cardinalHeap());
        assertEquals(segundo, heap.primero());
    }

    @Test
    public void testAlturaHeap() {
        // Verificamos la altura del heap
        assertEquals(3, heap.alturaHeap()); // Opción correcta según el número de elementos y estructura del heap
    }

    @Test
    public void testHeapify() {
        // Probamos que el heap esté correctamente ordenado
        Traslado maxGanancia = new Traslado(8, 0, 1, 3000, 25);
        heap.encolar(maxGanancia);
        Traslado tercero = heap.get(2);

        // El maximo debe ser el que tiene la mayor ganancia neta
        assertEquals(maxGanancia, heap.primero());
        heap.desencolar();
        heap.desencolar();
        assertEquals(tercero, heap.primero());

        Traslado primerAgregado = new Traslado(9, 0, 1, 6000, 25);
        Traslado segundoAgregado = new Traslado(10, 0, 1, 1, 25);

        heap.encolar(primerAgregado);
        heap.encolar(segundoAgregado);

        assertEquals(primerAgregado, heap.primero());
        assertEquals(segundoAgregado, heap.get(heap.cardinalHeap() - 1));

    }

    @Test
    public void caca() {
        Traslado primero = heap.primero();
        Traslado segundo = heap.get(1);
        Traslado tercero = heap.get(2);
        Traslado cuart = heap.get(3);
        Traslado quint = heap.get(4);
        Traslado sex = heap.get(5);

        assertEquals(0, primero.GetIndiceMasRedituable());
        assertEquals(1, segundo.GetIndiceMasRedituable());
        assertEquals(2, tercero.GetIndiceMasRedituable());
        assertEquals(3, cuart.GetIndiceMasRedituable());
        assertEquals(4, quint.GetIndiceMasRedituable());
        assertEquals(5, sex.GetIndiceMasRedituable());


    }

    @Test
    public void testEsVacio() {
        // Verificamos si el heap está vacío después de desencolar todo
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();

        assertTrue(heap.isEmpty());
    }
}
