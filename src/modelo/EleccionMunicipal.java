/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import logica.*;


public class EleccionMunicipal extends Eleccion{
    private ResultadoTotal[] rankingFinal;
    private int contadorRanking;

    public EleccionMunicipal(String titulo, String fecha, int maxActas, int maxCandidatos) {
        super(titulo, fecha, maxActas); 
        this.rankingFinal = new ResultadoTotal[maxCandidatos]; 
        this.contadorRanking = 0;
    }
    
    private void acumularVotosParaCandidato(Candidato c, int normales, int preferenciales) {
        
        for (int i = 0; i < contadorRanking; i++) {
           
            if (rankingFinal[i].getCandidato().getDni().equals(c.getDni())) {

   rankingFinal[i].agregarVotos(normales, preferenciales);
 
                return; 
            }
        }
        if (contadorRanking < rankingFinal.length) {
            
            ResultadoTotal nuevoRegistro = new ResultadoTotal(c);
            nuevoRegistro.agregarVotos(normales, preferenciales); 

            rankingFinal[contadorRanking] = nuevoRegistro;
            contadorRanking++;
            
        } else {
            System.out.println("Error Crítico: Límite de candidatos excedido en el conteo.");
        }
    }

    
    
    public String generarReporteDetalladoPorMesas() {
        if (this.contadorActas == 0) {
            return "No hay actas registradas para detallar.";
        }

        // 1. Calcular las sumatorias globales
        int totalGlobalRegistrados = 0;
        int totalGlobalEfectivos = 0;
        int totalGlobalNulos = 0;
        int totalGlobalBlancos = 0;

        for (int i = 0; i < this.contadorActas; i++) {
            ActaElectoral acta = this.actasRegistradas[i];
            totalGlobalRegistrados += acta.getTotalVotantesRegistrados();
            totalGlobalEfectivos += acta.getTotalVotantesEfectivos();
            totalGlobalNulos += acta.getVotosNulos();
            totalGlobalBlancos += acta.getVotosBlanco();
        }

        // 2. Armar el reporte
        StringBuilder reporte = new StringBuilder();
        reporte.append("=========================================\n");
        reporte.append("   REPORTE DETALLADO POR MESA ELECTORAL  \n");
        reporte.append("=========================================\n\n");

        // --- CONSOLIDADO GENERAL ---
        reporte.append("--- CONSOLIDADO GENERAL DE MESAS ---\n");
        reporte.append("Total Mesas Procesadas: ").append(this.contadorActas).append("\n");
        reporte.append("Total Votantes Registrados: ").append(totalGlobalRegistrados).append("\n");
        reporte.append("Total Votos Emitidos (Efectivos): ").append(totalGlobalEfectivos).append("\n");
        reporte.append("Total Votos Nulos: ").append(totalGlobalNulos).append("\n");
        reporte.append("Total Votos en Blanco: ").append(totalGlobalBlancos).append("\n");
        reporte.append("-----------------------------------------\n\n");

        // --- DETALLE INDIVIDUAL POR MESA ---
        for (int i = 0; i < this.contadorActas; i++) {
            ActaElectoral acta = this.actasRegistradas[i]; 
            
            reporte.append(">>> MESA N°: ").append(acta.getMesa().getIdMesa()).append(" <<<\n");
            reporte.append("Votantes Registrados: ").append(acta.getTotalVotantesRegistrados()).append("\n");
            reporte.append("Votos Emitidos (Efectivos): ").append(acta.getTotalVotantesEfectivos()).append("\n");
            reporte.append("Votos Nulos: ").append(acta.getVotosNulos())
                   .append(" | Votos en Blanco: ").append(acta.getVotosBlanco()).append("\n");
            
            reporte.append("--- Resultados por Candidato ---\n");
            
            for (int j = 0; j < acta.getContadorResultados(); j++) {
                DetalleVoto detalle = acta.getResultados()[j];
                
                reporte.append("  • ").append(detalle.getCandidato().getApellidos())
                       .append(": ").append(detalle.getCantidadVotos()).append(" votos directos");
                
                reporte.append(" (Votos Preferenciales: ").append(detalle.getVotosPreferenciales()).append(")\n");
            }
            reporte.append("-----------------------------------------\n\n");
        }

        return reporte.toString();
    }
    
    @Override
    public void realizarConteoAutomático() {
        System.out.println("Procesando Elección Municipal: " + this.titulo);
        this.rankingFinal = new ResultadoTotal[this.rankingFinal.length];
        this.contadorRanking = 0;

        for (int i = 0; i < this.contadorActas; i++) {
            ActaElectoral acta = this.actasRegistradas[i];
            
            for (int j = 0; j < acta.getContadorResultados(); j++) {
                DetalleVoto detalle = acta.getResultados()[j];
                acumularVotosParaCandidato(detalle.getCandidato(), detalle.getCantidadVotos(), detalle.getVotosPreferenciales()); 
            }
        }
    }
    
    @Override
    public String generarReporteResultados() {
        if (this.contadorRanking == 0) {
            return "No hay actas registradas ni votos procesados aún.";
        }

        for (int i = 0; i < this.contadorRanking - 1; i++) {
            for (int j = 0; j < this.contadorRanking - 1 - i; j++) {
                if (this.rankingFinal[j].getTotalVotos() < this.rankingFinal[j + 1].getTotalVotos()) {
                    ResultadoTotal temporal = this.rankingFinal[j];
                    this.rankingFinal[j] = this.rankingFinal[j + 1];
                    this.rankingFinal[j + 1] = temporal;
                }
            }
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("=========================================\n");
        reporte.append("      RESULTADOS OFICIALES ONPE          \n");
        reporte.append("=========================================\n");
        reporte.append("Elección: ").append(this.titulo).append("\n");
        reporte.append("Actas Procesadas: ").append(this.contadorActas).append("\n\n");
        reporte.append("--- RANKING FINAL DE CANDIDATOS ---\n");

        for (int i = 0; i < this.contadorRanking; i++) {
            Candidato c = this.rankingFinal[i].getCandidato();
            int votosTotales = this.rankingFinal[i].getTotalVotos();
            
            reporte.append(i + 1).append(". ")
                   .append(c.getNombres()).append(" ").append(c.getApellidos())
                   .append(" ---> ").append(votosTotales).append(" votos\n");
        }

        reporte.append("\n=========================================\n");
        reporte.append("🏆 GANADOR VIRTUAL: ")
               .append(this.rankingFinal[0].getCandidato().getApellidos().toUpperCase())
               .append("\n=========================================\n");

        return reporte.toString();
    }

    public ResultadoTotal[] getRankingFinal() {
        return rankingFinal;
    }

    public void setRankingFinal(ResultadoTotal[] rankingFinal) {
        this.rankingFinal = rankingFinal;
    }

    public int getContadorRanking() {
        return contadorRanking;
    }

    public void setContadorRanking(int contadorRanking) {
        this.contadorRanking = contadorRanking;
    }
    
    

    
}
