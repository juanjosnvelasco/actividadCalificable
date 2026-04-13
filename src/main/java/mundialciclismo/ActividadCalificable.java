/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mundialciclismo;

/**
 *
 * @author juanc
 */
import controlador.ControladorCiclismo;

public class ActividadCalificable {

    public static void main(String[] args) {
        
        System.out.println("=== SISTEMA DE CONTROL DEL MUNDIAL DE CICLISMO DE PISTA - CALI ===");
        System.out.println("Velódromo Alcides Nieto Patiño\n");
        
        ControladorCiclismo controlador = new ControladorCiclismo();
        controlador.iniciar();
    }
}