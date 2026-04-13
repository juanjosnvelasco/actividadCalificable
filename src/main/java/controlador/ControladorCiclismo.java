/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author juanc
 */
import java.util.ArrayList;
import modelo.CiclistaFondo;
import modelo.CiclistaVelocista;
import modelo.Competidor;
import vista.VistaCiclismo;

public class ControladorCiclismo {

    private ArrayList<Competidor> competidores;
    private VistaCiclismo vista;

    public ControladorCiclismo() {
        this.competidores = new ArrayList<>();
        this.vista = new VistaCiclismo();
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1:
                    agregarVelocista();
                    break;
                case 2:
                    agregarFondo();
                    break;
                case 3:
                    mostrarCompetidores();
                    break;
                case 4:
                    actualizarRanking();
                    break;
                case 5:
                    vista.mostrarMensaje("¡Gracias por usar el sistema del Mundial de Ciclismo!");
                    break;
                default:
                    vista.mostrarMensaje("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 5);
    }

    private void agregarVelocista() {
        String nombre = vista.pedirNombre();
        int edad = vista.pedirEdad();
        String pais = vista.pedirPais();
        int ranking = vista.pedirRanking();
        double estatura = vista.pedirEstatura();
        double peso = vista.pedirPeso();
        String especialidad = vista.pedirEspecialidad();

        CiclistaVelocista velocista = new CiclistaVelocista(nombre, edad, pais, ranking, estatura, peso, especialidad);
        competidores.add(velocista);
        vista.mostrarMensaje("✅ Velocista agregado exitosamente.");
    }

    private void agregarFondo() {
        String nombre = vista.pedirNombre();
        int edad = vista.pedirEdad();
        String pais = vista.pedirPais();
        int ranking = vista.pedirRanking();
        double estatura = vista.pedirEstatura();
        double peso = vista.pedirPeso();
        int resistencia = vista.pedirResistencia();

        CiclistaFondo fondo = new CiclistaFondo(nombre, edad, pais, ranking, estatura, peso, resistencia);
        competidores.add(fondo);
        vista.mostrarMensaje("✅ Ciclista de Fondo agregado exitosamente.");
    }

    private void mostrarCompetidores() {
        if (competidores.isEmpty()) {
            vista.mostrarMensaje("No hay competidores registrados aún.");
            return;
        }

        vista.mostrarMensaje("\n=== LISTA DE COMPETIDORES ===");
        for (int i = 0; i < competidores.size(); i++) {
            System.out.println("[" + i + "] " + competidores.get(i).toString());
        }
    }

    private void actualizarRanking() {
        if (competidores.isEmpty()) {
            vista.mostrarMensaje("No hay competidores para actualizar.");
            return;
        }

        mostrarCompetidores();
        int indice = vista.pedirIndiceCompetidor();
        
        if (indice < 0 || indice >= competidores.size()) {
            vista.mostrarMensaje("Índice inválido.");
            return;
        }

        int puntos = vista.pedirPuntosGanados();
        boolean esFinal = vista.pedirEsEventoFinal();

        competidores.get(indice).actualizarRanking(puntos, esFinal);
        vista.mostrarMensaje("✅ Ranking actualizado correctamente.");
    }
}