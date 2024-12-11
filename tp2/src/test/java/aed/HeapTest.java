package aed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Comparator;

public class HeapTest {

    public Heap<Integer> heap;

    @BeforeEach
    public void setUp() {
        Integer[] elems = new Integer[] { 1, 3, 5, 7, 9 };
        heap = new Heap<>(Comparator.naturalOrder(), 0, elems);
    }

    @Test
    public void testInsertarYPrimero() {
        heap.encolar(10);
        heap.encolar(20);
        heap.encolar(5);
        assertEquals(20, heap.primero(), "El elemento máximo debería ser 20");
    }

    @Test
    public void testAltura() {
        assertEquals(9, heap.primero(), "El elemento máximo debería ser 20");
        assertEquals(2, heap.alturaHeap(), "La altura debería ser 1 después de insertar 3 elementos");

        heap.encolar(40);
        heap.encolar(50);

        assertEquals(3, heap.alturaHeap(), "La altura debería ser 1 después de insertar 3 elementos");

        heap.encolar(70);
        heap.encolar(60);

        assertEquals(3, heap.alturaHeap(), "La altura debería ser 1 después de insertar 3 elementos");

    }

    @Test
    public void testEncolarYCardinal() {
        heap.encolar(15);
        assertEquals(6, heap.cardinalHeap(), "El cardinal debería ser 1 después de encolar un elemento");
        heap.encolar(25);
        heap.encolar(30);
        assertEquals(8, heap.cardinalHeap(), "El cardinal debería ser 3 después de encolar tres elementos");
    }

    @Test
    public void testDesencolar() {
        heap.encolar(15);
        assertEquals(15, heap.get(0), "El elemento máximo debería ser 15 al desencolar");
        heap.encolar(30);
        assertEquals(30, heap.get(0), "El elemento máximo debería ser 30 al desencolar");
        heap.encolar(20);
        heap.desencolar();
        assertEquals(20, heap.get(0), "El elemento máximo debería ser 20 al desencolar");
        assertEquals(7, heap.cardinalHeap(), "El cardinal debería ser 2 después de desencolar un elemento");

        assertEquals(20, heap.get(0), "El elemento máximo ahora debería ser 20");
    }

    @Test
    public void testDesencolarHastaVacio() {
        heap.encolar(10);
        heap.encolar(20);

        heap.desencolar();
        heap.desencolar();

        assertFalse(heap.isEmpty(), "El heap debería estar vacío después de desencolar todos los elementos");

        heap.desencolar(); // desencolo los que tenia agregado desde el inicio
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();

        assertTrue(heap.isEmpty());
    }

    @Test
    public void testSwap() {
        heap.encolar(10);
        heap.encolar(20);

        assertEquals(9,heap.get(6));

        //    20
        //  7     10
        //1   3  5   9      

        heap.cambiar(0, 1);

        
        //      7
        //   20     10
        // 1   3  5   9     


        assertEquals(7, heap.primero(), "Después de intercambiar, el primer elemento debería ser 7");
        assertEquals(20, heap.get(1), "Después de intercambiar, el segundo elemento debería ser 20");
    }

    @Test
    public void testHeapifyDown() {
        heap.encolar(30);
        heap.encolar(20);
        heap.encolar(25);
        heap.encolar(10);

        heap.downHeap(0);

        assertEquals(30, heap.primero(), "El elemento máximo debería ser 30 después de heapifyDown");
    }

    @Test
    public void testCalcularAltura() {
        heap.encolar(50);
        heap.encolar(30);
        heap.encolar(20);
        heap.encolar(10);

        assertEquals(3, heap.alturaHeap(), "La altura del heap debería ser 3 después de insertar 4 elementos");

        heap.encolar(54);
        heap.encolar(23);

        assertEquals(3, heap.alturaHeap(), "La altura del heap debería ser 3 después de insertar 2 elementos más");

    }

    @Test
    public void testHeapConGranCantidadDeElementos() {
        for (int i = 1; i <= 1000; i++) {
            heap.encolar(i);
        }
        assertEquals(1000, heap.primero(), "El elemento máximo debería ser 1000 después de insertar 1000 elementos");
        assertEquals(1005, heap.cardinalHeap(), "El cardinal debería ser 1000 después de insertar 1000 elementos");
    }

    @Test
    public void testEstabilidadTrasMultiplesOperaciones() {
        heap.encolar(10);
        heap.encolar(30);
        heap.encolar(20);
        heap.desencolar();
        heap.encolar(40);
        heap.encolar(25);
        assertEquals(40, heap.primero(), "El elemento máximo debería ser 40 tras varias operaciones");
        assertEquals(9, heap.cardinalHeap(), "El cardinal debería ser 4 tras varias operaciones");
    }

    @Test
    public void testHeapConValoresNegativos() {
        heap.desencolar(); // desenc
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();
        heap.desencolar();

        heap.encolar(-10);
        heap.encolar(-20);
        heap.encolar(-5);
        assertEquals(-5, heap.primero(), "El elemento máximo debería ser -5");
    }

    @Test
    public void testCardinalYAlturaTrasEliminaciones() {
        heap.encolar(50);
        heap.encolar(30);
        heap.encolar(20);
        heap.encolar(10);
        heap.desencolar();
        assertEquals(8, heap.cardinalHeap(), "El cardinal debería ser 3 después de desencolar un elemento");
        assertEquals(3, heap.alturaHeap(), "La altura debería ser 2 después de desencolar un elemento");
    }

}