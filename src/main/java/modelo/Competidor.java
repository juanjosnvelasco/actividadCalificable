/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */
public class Competidor {
    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;   
    private double peso;       

    
    public Competidor() {}

    
    public Competidor(String nombre, int edad, String pais, int rankingMundial, 
                      double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
    }

    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public int getRankingMundial() { return rankingMundial; }
    public void setRankingMundial(int rankingMundial) { this.rankingMundial = rankingMundial; }

    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    // Sobrecarga 1
    public void actualizarRanking(int puntosGanados) {
        this.rankingMundial = Math.max(1, this.rankingMundial - (puntosGanados / 10));
    }

    
    public void actualizarRanking(int puntosGanados, boolean esEventoFinal) {
        if (esEventoFinal) {
            for (int ronda = 0; ronda < 3; ronda++) {           
                if (puntosGanados > 50) {
                    this.rankingMundial -= 5;
                } else {
                    for (int i = 0; i < 2; i++) {             
                        this.rankingMundial -= 2;
                    }
                }
            }
            this.rankingMundial = Math.max(1, this.rankingMundial);
        } else {
            actualizarRanking(puntosGanados);
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Edad: " + edad + 
               " | País: " + pais + " | Ranking: #" + rankingMundial +
               " | Estatura: " + estatura + "m | Peso: " + peso + "kg";
    }
}