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
Classe Pessoa

Representa uma pessoa com nome e idade.

Conceito aplicado:
- uso da palavra-chave this
- encapsulamento

Funcionalidade:
- aumentar idade com o método envelhecer()
*/

public class Pessoa {

    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void envelhecer(int anos) {
        this.idade += anos;
    }
}