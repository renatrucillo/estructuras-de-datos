package aed;

import java.util.Comparator;

public class InfoTraslados {

    private Heap<Traslado> HeapAntiguo;             // inicializamos un MinHeap para almacenar Traslados por antiguedad
    private Heap<Traslado> HeapRedituable;          // inicializamos un MaxHeap para almacenar Traslados por su ganancia

    private int gananciaTotal;                      // ganancia acumulada de los traslados despachados
    private int cardinalTraslados;                  // numero de traslados

    // Comparators para los heaps
    private Comparator<Traslado> ComparableMasRedituable;           // compara los traslados por gananciaNeta (decrecientemente) y desempata por ID, lo usamos para HeapRedituable
    private Comparator<Traslado> ComparableMasAntiguo;              // compara los traslados por timestamp (crecientemente), lo usamos para HeapRedituable


    public InfoTraslados(Traslado[] traslados) {                                                  // O(|T|log(|T|))
        this.gananciaTotal = 0;                                                                   // O(1), sistema comienza con ganacia total 0
        this.ComparableMasRedituable = Comparator                                                 
                .comparingInt(Traslado::gananciaNeta)                                             // O(1)
                .thenComparingInt(t -> t.id());                                                   // O(1)

        this.ComparableMasAntiguo = Comparator.comparingInt(Traslado::timestamp).reversed();      // O(1)
        this.HeapAntiguo = new Heap<>(ComparableMasAntiguo, 1, traslados);                        // O(log |T|), se inicializa el Heap
        this.HeapRedituable = new Heap<>(ComparableMasRedituable, 2, traslados);  // O(log |T|)
        this.cardinalTraslados = traslados.length;
    }

    public void agregar(Traslado traslado) {                                            // O(log(|T|))
        HeapRedituable.encolar(traslado);                                               // O(log(|T|))
        HeapAntiguo.encolar(traslado);                                                  // O(log|T|)
        cardinalTraslados += 1;                                                         // O(1)
    }

    public void despacharRedituable() {                                                 // O(log(|T|))
        Traslado despachado = HeapRedituable.primero();                                 // O(1)
        gananciaTotal = gananciaTotal + despachado.gananciaNeta();                      // O(1)
        HeapAntiguo.cambiar(despachado.GetIndiceMasAntiguo(), 0);                     // O(1)             
        HeapAntiguo.desencolar();                                                       // O(log(|T|))
        HeapRedituable.desencolar();                                                    // O(log(|T|))
        cardinalTraslados --;
    }

    public void despacharMasAntiguo() {                                                 // O(log(|T|))
        Traslado despachado = HeapAntiguo.primero();                                    // O(1)
        gananciaTotal = gananciaTotal + despachado.gananciaNeta();                      // O(1)
        int actual = despachado.GetIndiceMasRedituable();                               // O(1)
        HeapRedituable.cambiar(actual, 0);                                            // O(1)
        HeapRedituable.desencolar();                                                    // O(log(|T|))       
        HeapAntiguo.desencolar();                                                       // O(log(|T|))
        cardinalTraslados --;
    }

    // private void despachar(Heap<Traslado> heapPrimario, Heap<Traslado> heapSecundario, boolean esRedituable) { // O(log(|T|))
    //     Traslado despachado = heapPrimario.primero();                                   // O(1)
    //     gananciaTotal = gananciaTotal + despachado.gananciaNeta();                      // O(1)
    //     int indiceAActualizar;
    //     if (esRedituable) {
    //         // Si queremos despachar el más redituable
    //         indiceAActualizar = despachado.GetIndiceMasRedituable();                   // O(1)
    //     } else {
    //         // Si queremos despachar el más antiguo
    //         indiceAActualizar = despachado.GetIndiceMasAntiguo();                      // O(1)
    //     }
    //     heapSecundario.cambiar(indiceAActualizar, 0);                                  // O(1)
    //     heapSecundario.desencolar();                                                   // O(log(|T|))
    //     heapPrimario.desencolar();                                                     // O(log(|T|))

    //     cardinalTraslados--;
    // }

    // public void despacharRedituable() {
    //     despachar(HeapRedituable, HeapAntiguo, true);
    // }
    
    // public void despacharMasAntiguo() {
    //     despachar(HeapAntiguo, HeapRedituable, false);
    // }

    public Traslado trasladoMasRedituable() {                                           // O(1), acceso al 1er elemento del heap
        return HeapRedituable.primero();                        
    }

    public Traslado trasladoMasAntiguo() {                                              // O(1), acceso al 1er elemento del heap
        return HeapAntiguo.primero();
    }

    public int cardinalTraslados() {                                                    // O(1), acceso a  la variable                                                            
        return this.cardinalTraslados;
    }

}
