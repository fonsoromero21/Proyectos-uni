/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class DetalleVoto {
    
    private Candidato candidato;
    private int cantidadVotos;
    private int votosPreferenciales; 

    public DetalleVoto(Candidato candidato, int cantidadVotos, int votosPreferenciales) {
        this.candidato = candidato;
        this.cantidadVotos = cantidadVotos;
        this.votosPreferenciales = votosPreferenciales;
    }
    

    public Candidato getCandidato() {
        return candidato;
    }

    public void setCandidato(Candidato candidato) {
        this.candidato = candidato;
    }

    public int getCantidadVotos() {
        return cantidadVotos;
    }

    public void setCantidadVotos(int cantidadVotos) {
        this.cantidadVotos = cantidadVotos;
    }

    public int getVotosPreferenciales() {
        return votosPreferenciales;
    }

    public void setVotosPreferenciales(int votosPreferenciales) {
        this.votosPreferenciales = votosPreferenciales;
    }
    
    
    
    
}
