/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_poo_01;

/**
 *
 * @author dudinha
 */


/*
Classe Forma

Superclasse para formas geométricas.

Conceito aplicado:
- Polimorfismo dinâmico

Cada forma implementa seu próprio cálculo de área.
*/


public abstract class Forma {

    public abstract double calcularArea();

    public abstract double calcularPerimetro();
}