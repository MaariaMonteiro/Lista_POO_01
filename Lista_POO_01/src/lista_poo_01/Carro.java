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
Classe Carro

Subclasse que herda de Veiculo.

Conceito aplicado:
- Herança
- Polimorfismo (sobrescrita do método exibirDados)

Atributo específico:
- número de portas
*/

public class Carro extends Veiculo {

    private int portas;

    public Carro(String marca, String modelo, int ano, int portas) {
        super(marca, modelo, ano);
        this.portas = portas;
    }

    public int getPortas() {
        return portas;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Portas: " + getPortas());
    }
}