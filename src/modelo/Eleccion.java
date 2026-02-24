/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import logica.*;

public abstract class Eleccion implements IProcesadorElectoral{
    protected String titulo;
    protected String fecha;
    protected ActaElectoral[] actasRegistradas; 
    protected int contadorActas;

    public Eleccion(String titulo,String fecha, int maxActas) {
        this.titulo = titulo;
        this.fecha = fecha;
        this.actasRegistradas = new ActaElectoral[maxActas];
        this.contadorActas = 0;
    }
    
    public boolean registrarActa(ActaElectoral nuevaActa) {
    if (this.contadorActas < this.actasRegistradas.length) {
        this.actasRegistradas[this.contadorActas] = nuevaActa;
        this.contadorActas++;
        return true;
    }
    return false;
}
    


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public ActaElectoral[] getActasRegistradas() {
        return actasRegistradas;
    }

    public void setActasRegistradas(ActaElectoral[] actasRegistradas) {
        this.actasRegistradas = actasRegistradas;
    }

    public int getContadorActas() {
        return contadorActas;
    }

    public void setContadorActas(int contadorActas) {
        this.contadorActas = contadorActas;
    }
    
    
    
}
