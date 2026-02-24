/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class PartidoPolitico {
    
    private String nombre;
    private String sigla;
    private String logoPath; 
    private String representanteLegal;

    public PartidoPolitico(String nombre, String sigla, String logoPath, String representanteLegal) {
        this.nombre = nombre;
        this.sigla = sigla;
        this.logoPath = logoPath;
        this.representanteLegal = representanteLegal;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getLogoPath() {
        return logoPath;
    }

    public void setLogoPath(String logoPath) {
        this.logoPath = logoPath;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    @Override
    public String toString() {
        return nombre + " (" + sigla + ")";
    }
}
    
