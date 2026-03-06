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
Classe Moto

Subclasse que herda de Veiculo.

Conceito aplicado:
- Herança
- Polimorfismo

Atributo específico:
- tipo de guidão
*/

public class Moto extends Veiculo {

    private String tipoGuidao;

    public Moto(String marca, String modelo, int ano, String tipoGuidao) {
        super(marca, modelo, ano);
        this.tipoGuidao = tipoGuidao;
    }

    public String getTipoGuidao() {
        return tipoGuidao;
    }

    public void setTipoGuidao(String tipoGuidao) {
        this.tipoGuidao = tipoGuidao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo de guidão: " + getTipoGuidao());
    }
}