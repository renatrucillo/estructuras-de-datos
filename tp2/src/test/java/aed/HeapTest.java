package aed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Comparator;

public class HeapTest {

    public Heap<Integer> heap;

    @BeforeEach
    public void setUp() {
        Integer[] elems = new Integer[] { 1, 3, 5, 7, 9 }; // Use an array instead of ArrayList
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
        assertEquals(0, heap.alturaHeap(), "La altura de un heap vacío debería ser 0");
        heap.encolar(10);
        heap.encolar(20);
        heap.encolar(5);

        assertEquals(2, heap.alturaHeap(), "La altura debería ser 1 después de insertar 3 elementos");
    }

    @Test
    public void testEncolarYCardinal() {
        heap.encolar(15);
        assertEquals(1, heap.cardinalHeap(), "El cardinal debería ser 1 después de encolar un elemento");
        heap.encolar(25);
        heap.encolar(30);
        assertEquals(3, heap.cardinalHeap(), "El cardinal debería ser 3 después de encolar tres elementos");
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
        assertEquals(2, heap.cardinalHeap(), "El cardinal debería ser 2 después de desencolar un elemento");

        assertEquals(20, heap.get(0), "El elemento máximo ahora debería ser 20");
    }

    @Test
    public void testDesencolarHastaVacio() {
        heap.encolar(10);
        heap.encolar(20);

        heap.desencolar();
        heap.desencolar();

        assertTrue(heap.isEmpty(), "El heap debería estar vacío después de desencolar todos los elementos");
    }

    @Test
    public void testSwap() {
        heap.encolar(10);
        heap.encolar(20);
        heap.cambiar(0, 1);
        assertEquals(10, heap.primero(), "Después de intercambiar, el primer elemento debería ser 10");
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
        assertEquals(2, heap.alturaHeap(), "La altura del heap debería ser 2 después de insertar 4 elementos");
    }

    @Test
    public void testHeapConGranCantidadDeElementos() {
        for (int i = 1; i <= 1000; i++) {
            heap.encolar(i);
        }
        assertEquals(1000, heap.primero(), "El elemento máximo debería ser 1000 después de insertar 1000 elementos");
        assertEquals(1000, heap.cardinalHeap(), "El cardinal debería ser 1000 después de insertar 1000 elementos");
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
        assertEquals(4, heap.cardinalHeap(), "El cardinal debería ser 4 tras varias operaciones");
    }

    @Test
    public void testHeapConValoresNegativos() {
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
        assertEquals(3, heap.cardinalHeap(), "El cardinal debería ser 3 después de desencolar un elemento");
        assertEquals(2, heap.alturaHeap(), "La altura debería ser 2 después de desencolar un elemento");
    }

}