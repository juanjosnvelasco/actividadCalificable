/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import modelo.Competidor;
import modelo.CiclistaVelocista;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompetidorTest {

    private Competidor competidor;
    private CiclistaVelocista velocista;

    @BeforeEach
    public void setUp() {
        competidor = new Competidor("Test Competidor", 25, "Colombia", 20, 1.75, 70.0);
        velocista = new CiclistaVelocista("Kevin Quintero", 26, "Colombia", 12, 1.78, 72.5, "Keirin");
    }

    @Test
    public void testActualizarRanking() {
        int rankingAntes = competidor.getRankingMundial();
        competidor.actualizarRanking(100);
        assertTrue(competidor.getRankingMundial() <= rankingAntes, "El ranking debe mejorar");
    }

    @Test
    public void testActualizarRankingEventoFinal() {
        int rankingAntes = competidor.getRankingMundial();
        competidor.actualizarRanking(150, true);  
        assertTrue(competidor.getRankingMundial() < rankingAntes);
    }

    @Test
    public void testToStringVelocista() {
        String texto = velocista.toString();
        assertTrue(texto.contains("Velocista"), "Debe contener la palabra Velocista");
    }
}