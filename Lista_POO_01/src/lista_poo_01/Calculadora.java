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
Classe Calculadora

Demonstra o conceito de polimorfismo estático.

Conceito aplicado:
- Sobrecarga de métodos

Possui métodos somar com tipos diferentes
(int e double).
*/


public class Calculadora {

    public int somar(int a, int b) {
        return a + b;
    }

    public double somar(double a, double b) {
        return a + b;
    }
    
    // extensões

    public int subtrair(int a, int b){
        return a - b;
    }

    public double subtrair(double a, double b){
        return a - b;
    }

    public int multiplicar(int a, int b){
        return a * b;
    }

    public double multiplicar(double a, double b){
        return a * b;
    }

}
