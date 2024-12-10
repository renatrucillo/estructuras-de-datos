package aed;

import java.util.ArrayList;

public class BestEffort {
    private InfoCiudades Infociudades;
    private InfoTraslados InfoTraslado; 
    private int cantidadTrasladosDespachados;
    private int gananciasTotales;

    public BestEffort(int cantCiudades, Traslado[] traslados) {      // O(|C| + |T|) checkeado
        this.Infociudades = new InfoCiudades(cantCiudades);          // O(C)
        this.InfoTraslado = new InfoTraslados(traslados);            // O(T. log(T)) <- mal 
    }

    public void registrarTraslados(Traslado[] traslados) {           // O(|T|log|T|))
        for (int i = 0; i < traslados.length; i++) {                 // O(|T|log|T|))
            InfoTraslado.agregar(traslados[i]);                      // O(log(|T|))
        }
    }

    public int[] despacharMasRedituables(int CantidadDeDespachados) {                   // O(n(log(|T|))) ⊆ O(n(log(|T| + log(|C|))))
        int cardinalDespachos;

        if (InfoTraslado.cardinalTraslados() < CantidadDeDespachados) {
            cardinalDespachos = InfoTraslado.cardinalTraslados();                                // O(1) si es mayor a la cantidad de los despachos, que sea igual al maximo para no index out of bounds
        } else {
            cardinalDespachos = CantidadDeDespachados;                                           // O(1) en caso de que sea menor, mantengo el valor
        }
                                                                                                 // CantidadDeDespachos = cardinalDespachos
        int[] res = new int[cardinalDespachos];

        for (int i = 0; i < cardinalDespachos; i++) {
            Traslado trasladoDespachado = InfoTraslado.trasladoMasRedituable();                                          // O(1)
            res[i] = trasladoDespachado.id();                                                                            // O(1)
            cantidadTrasladosDespachados++;                                                                              // O(1)
            gananciasTotales += trasladoDespachado.gananciaNeta();                                                       // O(1)
            Infociudades.sumarGanancia(trasladoDespachado.origen(), trasladoDespachado.gananciaNeta());                  // O(1)
            Infociudades.sumarPerdida(trasladoDespachado.destino(), trasladoDespachado.gananciaNeta());                  // O(1)
            InfoTraslado.despacharRedituable();                                                                          // O(log(|T|))
        }
        return res;
    }

    public int[] despacharMasAntiguos(int CantidadDeDespachos) {                       // O(n(log(|T|))) ⊆ O(n(log(|T| + log(|C|))))
        int cardinalDespachos;

        if (InfoTraslado.cardinalTraslados() < CantidadDeDespachos) {
            cardinalDespachos = InfoTraslado.cardinalTraslados();                                // O(1) si es mayor a la cantidad de los despachos, que sea igual al maximo para no index out of bounds
        } else {
            cardinalDespachos = CantidadDeDespachos;                                             // O(1)en caso de que sea menor, mantengo el valor
        }
                                                                                                 // CantidadDeDespachos = cardinalDespachos
        int[] res = new int[cardinalDespachos];

        for (int i = 0; i < cardinalDespachos; i++) {                                                         // O(n(log(|T|))) ⊆ O(n(log(|T| + log(|C|))))
            Traslado trasladoDespachado = InfoTraslado.trasladoMasAntiguo();                                  // O(1) 
            res[i] = trasladoDespachado.id();                                                                 // O(1)
            cantidadTrasladosDespachados++;                                                                   // O(1)
            gananciasTotales += trasladoDespachado.gananciaNeta();                                            // O(1)
            Infociudades.sumarGanancia(trasladoDespachado.origen(), trasladoDespachado.gananciaNeta());       // O(1)
            Infociudades.sumarPerdida(trasladoDespachado.destino(), trasladoDespachado.gananciaNeta());       // O(1)
            InfoTraslado.despacharMasAntiguo();                                                               // O(log(|T|))
        }
        return res;
    }

    public int ciudadConMayorSuperavit() {                         // O(1), ya que se trata de una operación básica
        return Infociudades.CiudadMayorSuperavit();
    }

    public ArrayList<Integer> ciudadesConMayorGanancia() {         // O(1), ya que se trata de una operación básica
        return Infociudades.ConMasGanancia();
    }

    public ArrayList<Integer> ciudadesConMayorPerdida() {          // O(1), ya que se trata de una operación básica
        return Infociudades.ConMasPerdida();
    }

    public int gananciaPromedioPorTraslado() {                     // O(1), ya que se trata de una operación básica
        return gananciasTotales / cantidadTrasladosDespachados;
    }

}
