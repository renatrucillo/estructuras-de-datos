package aed;

import java.util.ArrayList;

public class InfoCiudades {

    private Ciudad[] ciudades;
    private ArrayList<Integer> masPerdida;
    private ArrayList<Integer> masGanancia;
    private int mayorSuperavit;


    public InfoCiudades(int cantCiudades) {                                                 // O(C), recorre cantCiudades para inicializar cada ciudad.
        this.masPerdida = new ArrayList<Integer>();                                         // O(1)
        this.masGanancia = new ArrayList<Integer>();                                        // O(1)
        this.ciudades = new Ciudad[cantCiudades];                                           // O(1)
        this.mayorSuperavit = 0;                                                            // O(1)

        for (int i = 0; i < cantCiudades; i++) {
            Ciudad ciudad = new Ciudad(i, 0, 0, 0);         // O(1) creo la ciudad con el index, y cero en todo
            masGanancia.add(i);                                                             // O(1) como tienen todos cero en todo, agrego todos a masGanancia y a masPerdida
            masPerdida.add(i);                                                              // O(1)
            ciudades[i] = ciudad;                                                           // O(1) lista de ciudades
        }
    }

    public void sumarGanancia(int ciudad, int valor) {                             // O(1), actualizamos la ganancia y comprobamos si se modifica la lista de mayor ganancia
        int mayorGananciaActual = 0;
        if (!masGanancia.isEmpty()) {
            mayorGananciaActual = ciudades[masGanancia.get(0)].ganancia();   // O(1)
        } 
        ciudades[ciudad].cambiarGanancia(ciudades[ciudad].ganancia() + valor);     // O(1)
        actualizarCiudadesMayorGanancia(ciudad, mayorGananciaActual);              // O(1)
        actualizarMayorSuperavit(ciudad);                                          // O(1)
    }

    public void sumarPerdida(int ciudad, int valor) {                                      // O(1)
        int mayorPerdidaActual = 0;                                                        // O(1)
        if (!masPerdida.isEmpty()) {
            mayorPerdidaActual = ciudades[masPerdida.get(0)].perdida();              // O(1)
        }
        ciudades[ciudad].cambiarPerdida(ciudades[ciudad].perdida() + valor);               // O(1)
        actualizarCiudadesMayorPerdida(ciudad, mayorPerdidaActual);                                     // O(1)
        actualizarMayorSuperavit(ciudad);                                                  // O(1)
    }

    private void actualizarCiudadesMayorGanancia(int ciudad, int mayorGanancia) {  // O(1)
        ArrayList<Integer> masGananciaActual = this.masGanancia;
        if (masGananciaActual.isEmpty()) {      
            masGananciaActual.add(ciudad);                                         // O(1) si está vacia, se agrega la ciudad entregada
        } else {
            if (ciudades[ciudad].ganancia() > mayorGanancia) {                     // si la ganancia es mayor al max anterior:
                masGananciaActual.clear();                                         // limpio la lista
                masGananciaActual.add(ciudad);                                     // agrego el nuevo max, O(1)
            } else if (ciudades[ciudad].ganancia() == mayorGanancia) {
                masGananciaActual.add(ciudad);                                     // si son iguales lo agrego y hay empate, O(1)
            }
        }
        this.masGanancia = masGananciaActual;
    }

    private void actualizarCiudadesMayorPerdida(int ciudad, int mayorPerdida) {                         // O(1), ya que reinicia la lista de mayorPerdidaActual en caso de haber un nuevo valor máximo de pérdida 
        ArrayList<Integer> masPerdidaActual = this.masPerdida;
        if (masPerdidaActual.isEmpty()) {                                                  // O(1)
            masPerdidaActual.add(ciudad);                                                  // O(1) amortizado
        } else {
            if (ciudades[ciudad].perdida() > mayorPerdida) {                               // O(1) -> max[O(1), O(1)] = O(1)
                masPerdidaActual.clear();                                                  // O(1)
                masPerdidaActual.add(ciudad);                                              // O(1) amortizado
            } else if (ciudades[ciudad].perdida() == mayorPerdida) {                       // O(1)
                masPerdidaActual.add(ciudad);                                              // O(1) amortizado
            }
        }
        this.masPerdida = masPerdidaActual;
    }

    // private void actualizarListaMayorValor(ArrayList<Integer> listaActual, int ciudad, int valorActual, int nuevoValor, boolean esGanancia) { // O(1)
    //     if (listaActual.isEmpty()) {                                                  // O(1)
    //         listaActual.add(ciudad);                                                 // O(1)
    //     } else {
    //         int valorComparado = esGanancia ? ciudades[ciudad].ganancia() : ciudades[ciudad].perdida(); // O(1)

    //         if (valorComparado > nuevoValor) {                                       // O(1)
    //             listaActual.clear();                                                 // O(1)
    //             listaActual.add(ciudad);                                             // O(1)
    //         } else if (valorComparado == nuevoValor) {                               // O(1)
    //             listaActual.add(ciudad);                                             // O(1)
    //         }
    //     }
    // }

    // private void actualizarCiudadesMayorGanancia(int ciudad, int mayorGanancia) {
    //     actualizarListaMayorValor(this.masGanancia, ciudad, mayorGanancia, ciudades[ciudad].ganancia(), true);
    // }

    // private void actualizarCiudadesMayorPerdida(int ciudad, int mayorPerdida) {
    //     actualizarListaMayorValor(this.masPerdida, ciudad, mayorPerdida, ciudades[ciudad].perdida(), false);
    // }



    private void actualizarMayorSuperavit(int ciudad) {                                                          // O(1), todas sus operaciones son de complejidad O(1)
        int superavitCiudadActual = ciudades[ciudad].ganancia() - ciudades[ciudad].perdida();                    // O(1)
        int superavitCiudadMayor = ciudades[mayorSuperavit].ganancia() - ciudades[mayorSuperavit].perdida();     // O(1)

        if (superavitCiudadActual > superavitCiudadMayor || 
            (superavitCiudadActual == superavitCiudadMayor && ciudad < mayorSuperavit)) {                        // O(1)
            this.mayorSuperavit = ciudad;                                                                        // O(1)
        }
    }

    public int CiudadMayorSuperavit() {     // O(1)
        return this.mayorSuperavit;
    }

    public ArrayList<Integer> ConMasGanancia() {    // O(1)
        return this.masGanancia;
    }

    public ArrayList<Integer> ConMasPerdida() {     // O(1)
        return this.masPerdida;
    }

}
