/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import modelo.*;
import logica.*;


public class GestorCandidatos {
    private Candidato[] bdCandidatos;
    private int cantidadActual;

    public GestorCandidatos(int capacidadMaxima) {
        this.bdCandidatos = new Candidato[capacidadMaxima];
        this.cantidadActual = 0;
    }

    public boolean registrarCandidato(String nombres, String apellidos, String dni, PartidoPolitico partido) {
        if (partido == null) {
            System.out.println("Error: No se puede registrar un candidato sin un partido válido.");
            return false;
        }
        
        if (cantidadActual < bdCandidatos.length) {
            bdCandidatos[cantidadActual] = new Candidato(partido, nombres, apellidos, dni);
            cantidadActual++;
            return true;
        }
        return false;
    }
    
    public Candidato buscarCandidatoPorNombre(String nombreCandidato) {
    for (int i = 0; i < this.cantidadActual; i++) {
        if (this.bdCandidatos[i].getNombres().equals(nombreCandidato)) {
            return this.bdCandidatos[i]; 
        }
    }
    return null; 
}
    
    public boolean eliminarCandidato(String dni) {
        int indiceEncontrado = -1;

        for (int i = 0; i < cantidadActual; i++) {
            if (bdCandidatos[i].getDni().equals(dni)) {
                indiceEncontrado = i;
                break;
            }
        }

        if (indiceEncontrado == -1) {
            return false; 
        }

        for (int i = indiceEncontrado; i < cantidadActual - 1; i++) {
            bdCandidatos[i] = bdCandidatos[i + 1];
        }

        bdCandidatos[cantidadActual - 1] = null;
        cantidadActual--;

        return true;
    }
    
    public Candidato buscarPorDni(String dniBuscado) {
        for (int i = 0; i < cantidadActual; i++) {
            if (bdCandidatos[i].getDni().equals(dniBuscado)) {
                return bdCandidatos[i]; 
            }
        }
        return null; 
    }

    public Candidato[] getBdCandidatos() {
        return bdCandidatos;
    }

    public void setBdCandidatos(Candidato[] bdCandidatos) {
        this.bdCandidatos = bdCandidatos;
    }

    public int getCantidadActual() {
        return cantidadActual;
    }

    public void setCantidadActual(int cantidadActual) {
        this.cantidadActual = cantidadActual;
    }
    
    
    
    
}
