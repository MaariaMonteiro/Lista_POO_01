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
Classe Departamento

Representa um departamento da empresa.

Conceito aplicado:
- Agregação

Um departamento pode ter vários funcionários,
mas os funcionários podem existir independentemente
do departamento.
*/


import java.util.ArrayList;

public class Departamento {

    private String nome;
    private ArrayList<Funcionario> funcionarios;

    public Departamento(String nome) {
        this.nome = nome;
        funcionarios = new ArrayList<>();
    }

    public void adicionarFuncionario(Funcionario f) {
        funcionarios.add(f);
    }

    // método opcional (extensão)
    public void removerFuncionario(Funcionario f) {
        funcionarios.remove(f);
    }

    public void listarFuncionarios() {
        System.out.println("Departamento: " + nome);

        for (Funcionario f : funcionarios) {
            System.out.println(f.getNome());
        }
    }
}