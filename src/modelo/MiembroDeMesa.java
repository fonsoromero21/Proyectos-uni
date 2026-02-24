/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Sebas
 */
public class MiembroDeMesa extends Persona {
    private TipoCargo cargo;
    
    public MiembroDeMesa(String nombres, String apellidos, String dni, TipoCargo cargo) {
        super(nombres, apellidos, dni);
        this.cargo = cargo;
    }
    
    

    public TipoCargo getCargo() {
        return cargo;
    }

    public void setCargo(TipoCargo cargo) {
        this.cargo = cargo;
    }
    
    
    
    
    
}
