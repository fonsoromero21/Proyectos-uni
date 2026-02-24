/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Referendum extends Eleccion {
    
    private int totalVotosSi;
    private int totalVotosNo;
    private int totalVotosBlancos;
    private int totalVotosNulos;
    private int totalSi;
    private int totalNo;

    public Referendum(String titulo, String fecha, int maxActas) {
        super(titulo, fecha, maxActas);
        this.totalVotosSi = 0;
        this.totalVotosNo = 0;
        this.totalVotosBlancos = 0;
        this.totalVotosNulos = 0;
    }

    @Override
    public void realizarConteoAutomático() {
        this.totalSi = 0;
        this.totalNo = 0;

        for (int i = 0; i < super.getContadorActas(); i++) {
            ActaElectoral acta = actasRegistradas[i];
            
            this.totalSi += acta.getResultados()[0].getCantidadVotos();
            
            this.totalNo += acta.getResultados()[1].getCantidadVotos();
        }
    }

    @Override
    public String generarReporteResultados() {
        if (super.getContadorActas() == 0) {
            return "No hay actas registradas para el Referéndum aún.";
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("=========================================\n");
        reporte.append("   RESULTADOS OFICIALES: REFERÉNDUM      \n");
        reporte.append("=========================================\n");
        reporte.append("Consulta: ").append(super.getTitulo()).append("\n"); 
        reporte.append("Actas Procesadas: ").append(super.getContadorActas()).append("\n\n");

        reporte.append("Opción SÍ: ").append(this.totalSi).append(" votos\n");
        reporte.append("Opción NO: ").append(this.totalNo).append(" votos\n");

        reporte.append("\n=========================================\n");
        
        String decision = "EMPATE TÉCNICO";
        if (this.totalSi > this.totalNo) decision = "SÍ (Aprobado)";
        else if (this.totalNo > this.totalSi) decision = "NO (Rechazado)";
        
        reporte.append("🏆 DECISIÓN MAYORITARIA: ").append(decision).append("\n");
        reporte.append("=========================================\n");

        return reporte.toString();
    }
}