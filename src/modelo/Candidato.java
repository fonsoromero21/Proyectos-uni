/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Candidato extends Persona {
    protected PartidoPolitico partido;

    public Candidato(PartidoPolitico partido, String nombres, String apellidos, String dni) {
        super(nombres, apellidos, dni);
        this.partido = partido;
    }

    public PartidoPolitico getPartido() {
        return partido;
    }

    public void setPartido(PartidoPolitico partido) {
        this.partido = partido;
    }
    
    

    @Override
    public String toString() {
        return "Candidato{" + "partido=" + partido + '}';
    }
    
    
    

   
    

}
    
    
    
    
    

    

