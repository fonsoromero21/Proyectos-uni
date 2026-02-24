/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class ResultadoTotal {
    private Candidato candidato;
    private int votosNormales;
    private int votosPreferenciales;

    public ResultadoTotal(Candidato candidato) {
        this.candidato = candidato;
        this.votosNormales = 0;
        this.votosPreferenciales = 0;
    }

    public void agregarVotos(int normales, int preferenciales) {
        this.votosNormales += normales;
        this.votosPreferenciales += preferenciales;
    }
    
    public Candidato getCandidato() {
        return this.candidato;
    }

    public int getTotalVotos() {
        return this.votosNormales + this.votosPreferenciales;
    }

    public int getVotosNormales() {
        return this.votosNormales;
    }

    public int getVotosPreferenciales() {
        return this.votosPreferenciales;
    }

    
    
}
