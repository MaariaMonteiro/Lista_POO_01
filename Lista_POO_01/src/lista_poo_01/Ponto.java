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
Classe Ponto

Representa um ponto no plano cartesiano.

Funcionalidades:
- calcular distância entre dois pontos
- calcular coeficiente angular
- verificar se três pontos são colineares

Conceitos aplicados:
- métodos de instância
- método estático
*/

public class Ponto {

    // atributos que guardam a posição do ponto no plano cartesiano
    double x;
    double y;

    // construtor que recebe as coordenadas do ponto
    public Ponto(double x, double y){
        this.x = x; // this.x se refere ao atributo da classe
        this.y = y;
    }

    // método que calcula a distância entre dois pontos
    public double distancia(Ponto outro){

        // diferença entre as coordenadas
        double dx = outro.x - this.x;
        double dy = outro.y - this.y;

        // fórmula da distância entre dois pontos
        return Math.sqrt(dx*dx + dy*dy);
    }

    // método que calcula o coeficiente angular (inclinação da reta)
    public double coeficienteAngular(Ponto outro){

        // fórmula do coeficiente angular
        return (outro.y - this.y) / (outro.x - this.x);
    }

    // método estático que verifica se três pontos estão na mesma linha
    public static boolean saoColineares(Ponto p1, Ponto p2, Ponto p3){

        // cálculo usando determinante (área do triângulo)
        double area = p1.x*(p2.y-p3.y) + p2.x*(p3.y-p1.y) + p3.x*(p1.y-p2.y);

        // se a área for 0, os pontos estão alinhados
        return area == 0;
    }

}