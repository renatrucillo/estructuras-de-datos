package aed;

public class Traslado implements Comparable<Traslado> {

    int id;
    int origen;
    int destino;
    int gananciaNeta;
    int timestamp;
    int indiceMasGanancia;
    int indiceMasAntiguo;

    public Traslado(int id, int origen, int destino, int gananciaNeta, int timestamp) {  // O(1), asigna valores a las variables
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.gananciaNeta = gananciaNeta;
        this.timestamp = timestamp;
    }

    public int get() { // O(1)
        return this.gananciaNeta;
    }

    @Override
    public int compareTo(Traslado otro) {                                               // O(1), comparación de 2 enteros
        return Integer.compare(this.gananciaNeta, otro.gananciaNeta);
    }

    @Override
    public boolean equals(Object obj) {                                                 // O(1), comparaciones con complejidad constante
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Traslado traslado = (Traslado) obj;
        return id == traslado.id &&
                origen == traslado.origen &&
                destino == traslado.destino &&
                gananciaNeta == traslado.gananciaNeta &&
                timestamp == traslado.timestamp;
    }

    // Acceder a los valores del Traslado en todo momento: todos O(1), devuelven variables internas

    public int id() {
        return this.id;
    }

    public int origen() {
        return this.origen;
    }

    public int destino() {
        return this.destino;
    }

    public int gananciaNeta() {
        return this.gananciaNeta;
    }

    public int timestamp() {
        return this.timestamp;
    }

    public int GetIndiceMasAntiguo() {
        return this.indiceMasAntiguo;
    }

    public void ActualizarIndiceMasAntiguo(int i) {
        this.indiceMasAntiguo = i;
    }

    public int GetIndiceMasRedituable() {
        return this.indiceMasGanancia;
    }

    public void ActualizarIndiceMasRedituable(int i) {
        this.indiceMasGanancia = i;
    }

}
