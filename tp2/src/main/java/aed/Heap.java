package aed;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Heap<T> {

    private ArrayList<T> heap;
    public Comparator<T> comparator;
    private int altura;
    private int cardinal;
    private int tipo;

    public Heap(Comparator<T> comparatorDado, int tipo, T[] elems) { // O(1), se inicializan las variables
        this.heap = new ArrayList<>(Arrays.asList(elems)); // Copia el arreglo desordenado
        this.comparator = comparatorDado;
        this.tipo = tipo;
        this.altura = 0;
        this.cardinal = elems.length;
        for (int i = 0; i < elems.length; i++) {
            update(heap.get(i), i);
        }
        heapify();
        calcularAltura();

    }

    private void heapify() { // o(n)
        for (int i = (cardinal / 2) - 1; i >= 0; i--) { // o(n)
            downHeap(i); // O(log n)
        }
    }

    public void downHeap(int i) { // O(log n)
        T value = heap.get(i); // O(1)

        while (i < cardinal / 2) { // Máximo (log n) iteraciones
            int hijoIzq = hijoIzq(i); // O(1)
            int hijoDer = hijoDer(i); // O(1)
            int largestIdx = hijoIzq;

            if (hijoDer < cardinal && comparator.compare(heap.get(hijoDer), heap.get(hijoIzq)) > 0) {
                largestIdx = hijoDer;
            }

            if (comparator.compare(value, heap.get(largestIdx)) >= 0) {
                break;
            }

            heap.set(i, heap.get(largestIdx)); // O(1)
            update(heap.get(i), i); // O(1)
            i = largestIdx; // O(1)
        }
        heap.set(i, value); // O(1)
        update(value, i); // O(1)
    }

    public int alturaHeap() { // O(1)
        return altura;
    }

    public T primero() { // O(1)
        return isEmpty() ? null : heap.get(0);
    }

    public void encolar(T value) { // O(log n), upHeap tiene costo logarítmico en el peor caso
        heap.add(value); // O(1)
        cardinal++;
        update(value, cardinal - 1); // O(1)
        upHeap(cardinal - 1); // O(log n)
        calcularAltura(); // O(1)
    }

    public void desencolar() { // O(log(N)), debido a la reorganización del heap
        if (isEmpty())
            return;
        cambiar(0, cardinal - 1); // O(1)
        heap.remove(cardinal - 1); // O(1)
        cardinal--;
        calcularAltura(); // O(1)
        if (cardinal > 0) {
            downHeap(0); // O(log(N))
        }
    }


// a partir de ahora cambio cosaas

    public void actualizarSuperHabit(T elem) {
    if (elem instanceof Ciudad) {
        Ciudad ciudad = (Ciudad) elem;
        int index = ciudad.GetIndiceMasSuperHabit();
        if (index >= 0 && index < cardinal) {
            downHeap(index); // Reorganizar hacia abajo si es necesario
            upHeap(index);   // Reorganizar hacia arriba si es necesario
            }
        }
    }

    public void calcularAltura() {
        this.altura = (int) Math.floor(Math.log(cardinal + 1) / Math.log(2));
    }

    public boolean isEmpty() { // O(1)
        return heap.isEmpty();
    }

    public T get(int i) { // O(1)
        return (i < 0 || i >= cardinal) ? null : heap.get(i);
    }

    public int cardinalHeap() { // O(1)
        return cardinal;
    }

    public void cambiar(int i, int j) { // O(1), aplica operaciones de lectura y escritura
        T temp = heap.get(i); // O(1)
        heap.set(i, heap.get(j)); // O(1)
        update(heap.get(i), j); // O(1)
        heap.set(j, temp); // O(1)
        update(heap.get(j), i); // O(1)
    }

    public void upHeap(int i) { // O(log(N)): cada iteracion compara y mueve el elemento hacia arriba, habiendo
                                // máximo (log n) niveles.
        while (i > 0 && comparator.compare(heap.get(i), heap.get(padre(i))) > 0) {
            cambiar(i, padre(i)); // O(1)
            update(heap.get(i), i); // O(1) Actualizar el índice del nodo movido
            update(heap.get(padre(i)), padre(i)); // O(1) Actualizar el índice del padre
            i = padre(i); // O(1)
        }
    }

    public int padre(int i) { // O(1)
        return (i - 1) / 2;
    }

    public int hijoIzq(int i) { // O(1)
        return (2 * i) + 1;
    }

    public int hijoDer(int i) { // O(1)
        return (2 * i) + 2;
    }

    public void update(T elem, int i) { // O(1)
        if (elem instanceof Traslado) {
            Traslado traslado = (Traslado) elem; // O(1)
            if (tipo == 1) {
                traslado.ActualizarIndiceMasAntiguo(i); // O(1)
            } else if (tipo == 2) {
                traslado.ActualizarIndiceMasRedituable(i); // O(1)
            }
        } else if (elem instanceof Ciudad) {
            Ciudad Ciudad = (Ciudad) elem; // O(1)
            if (tipo == 3) {
                Ciudad.ActualizarIndiceMasSuperHabit(i); // O(1)
            }
        }
    }
}