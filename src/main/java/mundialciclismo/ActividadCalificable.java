/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mundialciclismo;

/**
 *
 * @author juanc
 */

import java.util.ArrayList;
import modelo.CiclistaFondo;
import modelo.CiclistaVelocista;
import modelo.Competidor;

public class ActividadCalificable {

    public static void main(String[] args) {
        
        ArrayList<Competidor> competidores = new ArrayList<>();

        
        competidores.add(new CiclistaVelocista("Kevin Quintero", 26, "Colombia", 12, 1.78, 72.5, "Keirin"));
        competidores.add(new CiclistaFondo("Egan Bernal", 29, "Colombia", 8, 1.75, 68.0, 92));
        competidores.add(new CiclistaVelocista("Martha Bayona", 28, "Colombia", 15, 1.65, 62.0, "Sprint"));
        competidores.add(new CiclistaFondo("Nairo Quintana", 36, "Colombia", 25, 1.67, 58.0, 95));

        System.out.println("=== MUNDIAL DE CICLISMO DE PISTA - VELÓDROMO ALCIDES NIETO PATIÑO ===\n");

        for (Competidor c : competidores) {
            System.out.println(c.toString());
            System.out.println("--------------------------------------------------");
        }

        System.out.println("\n=== ACTUALIZACIÓN DE RANKING (Evento Final) ===\n");
        
       
        Competidor primerCompetidor = competidores.get(0);
        primerCompetidor.actualizarRanking(135, true);

        System.out.println("Después de actualizar ranking del primer competidor:");
        System.out.println(primerCompetidor.toString());
    }
}