/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import modelo.*;


public class GestorPartidos {
    
    private PartidoPolitico[] bdPartidos;
    private int cantidadActual;

    public GestorPartidos(int capacidadMaxima) {
        this.bdPartidos = new PartidoPolitico[capacidadMaxima];
        this.cantidadActual = 0;
    }

    public boolean registrarPartido(PartidoPolitico nuevoPartido) {
        if (cantidadActual < bdPartidos.length) {
            bdPartidos[cantidadActual] = nuevoPartido;
            cantidadActual++;
            return true;
        }
        return false; 
    }


    public PartidoPolitico buscarPorSigla(String siglaBuscada) {
        for (int i = 0; i < cantidadActual; i++) {
            if (bdPartidos[i].getSigla().equalsIgnoreCase(siglaBuscada)) {
                return bdPartidos[i];
            }
        }
        return null; 
    }


    public boolean modificarRepresentante(String sigla, String nuevoRepresentante) {
        PartidoPolitico partido = buscarPorSigla(sigla);
        if (partido != null) {
            partido.setRepresentanteLegal(nuevoRepresentante);
            return true;
        }
        return false;
    }
    
    
    
    


    public boolean eliminarPartido(String sigla) {
        int posicionEncontrada = -1;
        for (int i = 0; i < cantidadActual; i++) {
            if (bdPartidos[i].getSigla().equalsIgnoreCase(sigla)) {
                posicionEncontrada = i;
                break; 
            }
        }
        if (posicionEncontrada == -1) {
            return false; 
        }
        for (int i = posicionEncontrada; i < cantidadActual - 1; i++) {
            bdPartidos[i] = bdPartidos[i + 1];
        }
        bdPartidos[cantidadActual - 1] = null; 
        cantidadActual--;

        return true;
    }

    public PartidoPolitico[] getBdPartidos() {
        return bdPartidos;
    }

    public void setBdPartidos(PartidoPolitico[] bdPartidos) {
        this.bdPartidos = bdPartidos;
    }

    public int getCantidadActual() {
        return cantidadActual;
    }

    public void setCantidadActual(int cantidadActual) {
        this.cantidadActual = cantidadActual;
    }
    
    
    }


    


