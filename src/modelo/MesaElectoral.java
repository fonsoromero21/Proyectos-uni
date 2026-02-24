/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class MesaElectoral {
    
    private String idMesa;
    private MiembroDeMesa[] miembros; 
    private int contadorMiembros; 

    public MesaElectoral(String idMesa, int capacidadMax) {
        this.idMesa = idMesa;
        this.miembros = new MiembroDeMesa[capacidadMax]; 
        this.contadorMiembros = 0;
    }


    public boolean agregarMiembro(MiembroDeMesa nuevoMiembro) {
        if (this.contadorMiembros >= this.miembros.length) {
            return false; 
        }

        for (int i = 0; i < this.contadorMiembros; i++) {
            
            if (this.miembros[i].getDni().equals(nuevoMiembro.getDni())) {
                return false; 
            }
            
            if (nuevoMiembro.getCargo() == TipoCargo.PRESIDENTE && this.miembros[i].getCargo() == TipoCargo.PRESIDENTE) {
                return false; 
            }
            
            if (nuevoMiembro.getCargo() == TipoCargo.SECRETARIO && this.miembros[i].getCargo() == TipoCargo.SECRETARIO) {
                return false; 
            }
        }

        this.miembros[this.contadorMiembros] = nuevoMiembro;
        this.contadorMiembros++;
        return true;
    }

public boolean eliminarMiembroPorDni(String dniBuscado) {
    for (int i = 0; i < this.contadorMiembros; i++) {
        if (this.miembros[i].getDni().equals(dniBuscado)) {
            for (int j = i; j < this.contadorMiembros - 1; j++) {
                this.miembros[j] = this.miembros[j + 1];
            }
            
            this.miembros[this.contadorMiembros- 1] = null;
            this.contadorMiembros--; 
        }
    }
    return false;
}


    public String getIdMesa() {
        return idMesa;
    }

    public void setIdMesa(String idMesa) {
        this.idMesa = idMesa;
    }

    public MiembroDeMesa[] getMiembros() {
        return miembros;
    }

    public void setMiembros(MiembroDeMesa[] miembros) {
        this.miembros = miembros;
    }

    public int getContadorMiembros() {
        return contadorMiembros;
    }

    public void setContadorMiembros(int contadorMiembros) {
        this.contadorMiembros = contadorMiembros;
    }
    
    
}
    

