/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import modelo.*;


public class GestorAutenticacion {
    
    private Operador[] operadoresAutorizados;
    private int cantidadOperadores;

    private Operador operadorActual;     

    public GestorAutenticacion(int maxOperadores) {
        this.operadoresAutorizados = new Operador[maxOperadores];
        this.cantidadOperadores = 0;
        this.operadorActual = null; // 
        

        registrarOperador(new Operador("Admin", "Root", "00000000", "admin", "admin123"));
    }

    public boolean registrarOperador(Operador nuevoOperador) {
        if (cantidadOperadores < operadoresAutorizados.length) {
            operadoresAutorizados[cantidadOperadores] = nuevoOperador;
            cantidadOperadores++;
            return true;
        }
        return false;
    }


    public boolean iniciarSesion(String username, String password) {


        for (int i = 0; i < cantidadOperadores; i++) {
            Operador op = operadoresAutorizados[i];

            if (op.getUsername().equals(username) && op.getPassword().equals(password)) {
                this.operadorActual = op; 
                return true;
            }
        }
        return false; 
    }
    public void cerrarSesion() {
        this.operadorActual = null;
    }

    public Operador getOperadorActual() {
        return operadorActual;
    }
 
}
