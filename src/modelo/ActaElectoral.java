/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.time.LocalDateTime;


public class ActaElectoral {



    private String numeroActa; 
    private String tituloDocumento;
    private LocalDateTime fechaHora; 
    private String lugar;
    private String observaciones;
    private boolean firmas;
    private boolean selloOficial;


    private MesaElectoral mesa; 

    private int totalVotantesRegistrados;
    private int totalVotantesEfectivos;
    private int votosBlanco;
    private int votosNulos;


    private DetalleVoto[] resultados;
    private int contadorResultados;


    public ActaElectoral(String numeroActa, String tituloDocumento, LocalDateTime fechaHora, 
                         String lugar, MesaElectoral mesa, int maxCandidatos, 
                         int registrados, int efectivos) {
        this.numeroActa = numeroActa;
        this.tituloDocumento = tituloDocumento;
        this.fechaHora = fechaHora;
        this.lugar = lugar;
        this.mesa = mesa;
        this.totalVotantesRegistrados = registrados;
        this.totalVotantesEfectivos = efectivos;
        
        this.resultados = new DetalleVoto[maxCandidatos];
        this.contadorResultados = 0;
    }


    
    public boolean validarCuadreVotos() {
    int sumaVotosCandidatos = 0;

    for (int i = 0; i < contadorResultados; i++) {

        sumaVotosCandidatos += resultados[i].getCantidadVotos(); 
    }

    int totalCalculado = sumaVotosCandidatos + votosBlanco + votosNulos;


    return totalCalculado == totalVotantesEfectivos;
}
    public boolean agregarResultado(DetalleVoto nuevoDetalle) {

        if (this.contadorResultados < this.resultados.length) {
            
            this.resultados[this.contadorResultados] = nuevoDetalle;
            this.contadorResultados++;
            return true;
            
        } else {
            System.out.println("Error Crítico: Se excedió el límite de candidatos en el acta " + this.numeroActa);
            return false; 
        }
    }
    
   

    public String getNumeroActa() {
        return numeroActa;
    }

    public void setNumeroActa(String numeroActa) {
        this.numeroActa = numeroActa;
    }

    public String getTituloDocumento() {
        return tituloDocumento;
    }

    public void setTituloDocumento(String tituloDocumento) {
        this.tituloDocumento = tituloDocumento;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isFirmas() {
        return firmas;
    }

    public void setFirmas(boolean firmas) {
        this.firmas = firmas;
    }

    public boolean isSelloOficial() {
        return selloOficial;
    }

    public void setSelloOficial(boolean selloOficial) {
        this.selloOficial = selloOficial;
    }

    public MesaElectoral getMesa() {
        return mesa;
    }

    public void setMesa(MesaElectoral mesa) {
        this.mesa = mesa;
    }

    public int getTotalVotantesRegistrados() {
        return totalVotantesRegistrados;
    }

    public void setTotalVotantesRegistrados(int totalVotantesRegistrados) {
        this.totalVotantesRegistrados = totalVotantesRegistrados;
    }

    public int getTotalVotantesEfectivos() {
        return totalVotantesEfectivos;
    }

    public void setTotalVotantesEfectivos(int totalVotantesEfectivos) {
        this.totalVotantesEfectivos = totalVotantesEfectivos;
    }

    public int getVotosBlanco() {
        return votosBlanco;
    }

    public void setVotosBlanco(int votosBlanco) {
        this.votosBlanco = votosBlanco;
    }

    public int getVotosNulos() {
        return votosNulos;
    }

    public void setVotosNulos(int votosNulos) {
        this.votosNulos = votosNulos;
    }

    public DetalleVoto[] getResultados() {
        return resultados;
    }

    public void setResultados(DetalleVoto[] resultados) {
        this.resultados = resultados;
    }

    public int getContadorResultados() {
        return contadorResultados;
    }

    public void setContadorResultados(int contadorResultados) {
        this.contadorResultados = contadorResultados;
    }
    
    
}
    

