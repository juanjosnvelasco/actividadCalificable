/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */
public class CiclistaVelocista extends Competidor {

    private String especialidad;

    public CiclistaVelocista() {
        super();
        this.especialidad = "Sprint";
    }

    public CiclistaVelocista(String nombre, int edad, String pais, int ranking, 
                             double estatura, double peso, String especialidad) {
        super(nombre, edad, pais, ranking, estatura, peso);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    // Sobrescritura usando super (requisito del taller)
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Velocista | Especialidad: " + especialidad;
    }
}