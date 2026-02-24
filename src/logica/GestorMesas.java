/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import modelo.*;


public class GestorMesas {
    
    private MesaElectoral[] bdMesas;
    private int cantidadActual;

    public GestorMesas(int capacidadMaxima) {
        this.bdMesas = new MesaElectoral[capacidadMaxima];
        this.cantidadActual = 0;
    }
    

    public boolean registrarMesa(String idMesa, int capacidadMiembros) {
        if (buscarPorId(idMesa) != null) {
            return false; 
        }
        
        if (cantidadActual < bdMesas.length) {
            bdMesas[cantidadActual] = new MesaElectoral(idMesa, capacidadMiembros);
            cantidadActual++;
            return true;
        }
        return false;
    }
    
    public boolean eliminarMesa(String idMesa) {
        int indiceEncontrado = -1;

        for (int i = 0; i < cantidadActual; i++) {
            if (bdMesas[i].getIdMesa().equals(idMesa)) {
                indiceEncontrado = i;
                break;
            }
        }

        if (indiceEncontrado == -1) {
            return false; 
        }

        for (int i = indiceEncontrado; i < cantidadActual - 1; i++) {
            bdMesas[i] = bdMesas[i + 1];
        }

        bdMesas[cantidadActual - 1] = null;
        cantidadActual--;

        return true;
    }

    public MesaElectoral buscarPorId(String idMesa) {
        for (int i = 0; i < cantidadActual; i++) {
            if (bdMesas[i].getIdMesa().equals(idMesa)) {
                return bdMesas[i];
            }
        }
        return null;
    }
    
    public boolean agregarMiembroAMesa(String idMesa, MiembroDeMesa nuevoMiembro) {
        MesaElectoral mesa = buscarPorId(idMesa);
        if (mesa != null) {
            return mesa.agregarMiembro(nuevoMiembro); 
        }
        return false; 
    }

    public boolean eliminarMiembroDeMesa(String idMesa, String dni) {
        MesaElectoral mesa = buscarPorId(idMesa);
        if (mesa != null) {
            return mesa.eliminarMiembroPorDni(dni); 
        }
        return false;
    }

    public MesaElectoral[] getBdMesas() {
        return bdMesas;
    }

    public void setBdMesas(MesaElectoral[] bdMesas) {
        this.bdMesas = bdMesas;
    }

    public int getCantidadActual() {
        return cantidadActual;
    }

    public void setCantidadActual(int cantidadActual) {
        this.cantidadActual = cantidadActual;
    }
    
    
       
    
}
