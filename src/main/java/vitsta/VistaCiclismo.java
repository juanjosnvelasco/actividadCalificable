/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vitsta;

/**
 *
 * @author juanc
 */
import java.util.Scanner;

public class VistaCiclismo {

    private Scanner scanner;

    public VistaCiclismo() {
        this.scanner = new Scanner(System.in);
    }

    public int mostrarMenu() {
        System.out.println("\n=== MENÚ MUNDIAL DE CICLISMO - CALI ===");
        System.out.println("1. Agregar competidor Velocista");
        System.out.println("2. Agregar competidor de Fondo");
        System.out.println("3. Mostrar todos los competidores");
        System.out.println("4. Actualizar ranking de un competidor");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
        return scanner.nextInt();
    }

    public String pedirNombre() {
        System.out.print("Ingrese nombre: ");
        scanner.nextLine(); // limpiar buffer
        return scanner.nextLine();
    }

    public int pedirEdad() {
        System.out.print("Ingrese edad: ");
        return scanner.nextInt();
    }

    public String pedirPais() {
        System.out.print("Ingrese país: ");
        scanner.nextLine(); // limpiar buffer
        return scanner.nextLine();
    }

    public int pedirRanking() {
        System.out.print("Ingrese ranking mundial actual: ");
        return scanner.nextInt();
    }

    public double pedirEstatura() {
        System.out.print("Ingrese estatura (metros): ");
        return scanner.nextDouble();
    }

    public double pedirPeso() {
        System.out.print("Ingrese peso (kg): ");
        return scanner.nextDouble();
    }

    public String pedirEspecialidad() {
        System.out.print("Ingrese especialidad (Keirin, Sprint, etc.): ");
        scanner.nextLine();
        return scanner.nextLine();
    }

    public int pedirResistencia() {
        System.out.print("Ingrese nivel de resistencia (1-100): ");
        return scanner.nextInt();
    }

    public int pedirIndiceCompetidor() {
        System.out.print("Ingrese el índice del competidor (empezando en 0): ");
        return scanner.nextInt();
    }

    public int pedirPuntosGanados() {
        System.out.print("Ingrese puntos ganados: ");
        return scanner.nextInt();
    }

    public boolean pedirEsEventoFinal() {
        System.out.print("¿Es evento final? (true/false): ");
        return scanner.nextBoolean();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
