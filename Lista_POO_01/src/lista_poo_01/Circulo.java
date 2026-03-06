package lista_poo_01;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dudinha
 */

/*
Classe Circulo

Subclasse de Forma.

Implementa o cálculo da área de um círculo.
*/

public class Circulo extends Forma {

    private double raio;

    public Circulo(double raio){
        this.raio = raio;
    }

    @Override
    public double calcularArea(){
        return Math.PI * raio * raio;
    }

    public double calcularPerimetro(){
        return 2 * Math.PI * raio;
    }
}