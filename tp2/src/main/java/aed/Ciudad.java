package aed;

public class Ciudad {

    private int id;
    private int ganancia;
    private int perdida;
    private int indiceMasPerdida;
    private int indiceMasGanancia;

    public Ciudad(int id, int ganancia, int perdida, int redituabilidad) { // O(1), inicializa las variables
        this.id = id;
        this.ganancia = ganancia;
        this.perdida = perdida;
    }

    public void cambiarGanancia(int nuevoValor) { // O(1), asignación a una variable
        this.ganancia = nuevoValor;
    }

    public void cambiarPerdida(int nuevaPerdida) { // O(1), 
        this.perdida = nuevaPerdida;
    }

    public int id() {   // O(1)
        return this.id;
    }

    public int ganancia() { // O(1)
        return this.ganancia;
    }

    public int perdida() {  // O(1)
        return this.perdida;
    }

    public void actualizarIndiceMasGanancia(int i) {    // O(1)
        this.indiceMasGanancia = i;
    }

    public int GetIndiceMasGanancia(int i) {    // O(1)
        return indiceMasGanancia;
    }

    public void actualizarIndiceMasPerdida(int i) { // O(1)
        this.indiceMasPerdida = i;
    }
    public int GetIndiceMasPerdida(int i) { // O(1)
        return indiceMasPerdida;
    }       
    
}
