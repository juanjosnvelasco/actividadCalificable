/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */
public class CiclistaFondo extends Competidor {

    private int resistencia; 

    public CiclistaFondo() {
        super();
        this.resistencia = 85;
    }

    public CiclistaFondo(String nombre, int edad, String pais, int ranking, 
                         double estatura, double peso, int resistencia) {
        super(nombre, edad, pais, ranking, estatura, peso);
        this.resistencia = resistencia;
    }

    public int getResistencia() { return resistencia; }
    public void setResistencia(int resistencia) { this.resistencia = resistencia; }

    // Sobrescritura usando super
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Fondo | Resistencia: " + resistencia + "/100";
    }
}
