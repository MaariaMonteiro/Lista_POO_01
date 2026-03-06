/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_poo_01;

/**
 *
 * @author dudinha
 */
public class Produto {

    // 🔒 Encapsulamento (atributos privados)
    private String nome;
    private double preco;
    private int quantidade;

    // 🟢 Construtor padrão (sem parâmetros)
    public Produto() {
    }

    // 🟢 Construtor completo (com parâmetros)
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        setPreco(preco); // usando setter para validar
        this.quantidade = quantidade;
    }

    // 🔹 Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // 🔹 Setters (com validação simples)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço não pode ser negativo!");
        }
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Quantidade não pode ser negativa!");
        }
    }

    // 🟢 Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco());
        System.out.println("Quantidade: " + getQuantidade());
    }
}