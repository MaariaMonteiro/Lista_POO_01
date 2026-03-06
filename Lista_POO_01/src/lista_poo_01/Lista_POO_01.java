/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lista_poo_01;

/**
 *
 * @author dudinha
 */


// Testando as classes criadas e demonstrando os conceitos de POO

public class Lista_POO_01 {

    public static void main(String[] args) {

        // =====================================================
        // TESTE 1 - HERANÇA E POLIMORFISMO (VEICULO, CARRO, MOTO)
        // =====================================================
        /*
        Veiculo[] veiculos = new Veiculo[3];

        veiculos[0] = new Carro("Toyota", "Corolla", 2022, 4);
        veiculos[1] = new Moto("Honda", "CG160", 2021, "Esportivo");
        veiculos[2] = new Carro("Ford", "Ka", 2020, 4);

        for (Veiculo v : veiculos) {
            v.exibirDados();
            System.out.println("----------------");
        }
        */


        // =====================================================
        // TESTE 2 - AGREGAÇÃO (DEPARTAMENTO E FUNCIONÁRIO)
        // =====================================================
        /*
        Funcionario f1 = new Funcionario("Ana");
        Funcionario f2 = new Funcionario("Carlos");
        Funcionario f3 = new Funcionario("Maria");

        Departamento d1 = new Departamento("TI");

        d1.adicionarFuncionario(f1);
        d1.adicionarFuncionario(f2);
        d1.adicionarFuncionario(f3);

        d1.listarFuncionarios();
        */


        // =====================================================
        // TESTE 3 - ASSOCIAÇÃO (ALUNO E CURSO)
        // =====================================================
        /*
        Curso c1 = new Curso("Análise e Desenvolvimento de Sistemas");

        Aluno a1 = new Aluno("Maria", c1);

        System.out.println("Aluno: " + a1.getNome());
        System.out.println("Curso: " + a1.getCurso().getNome());
        */


        // =====================================================
        // TESTE 4 - CLASSE PESSOA E USO DO THIS
        // =====================================================
        /*
        Pessoa p1 = new Pessoa("Carlos", 20);

        System.out.println("Nome: " + p1.getNome());
        System.out.println("Idade: " + p1.getIdade());

        p1.envelhecer(5);

        System.out.println("Nova idade: " + p1.getIdade());
        */


        // =====================================================
        // TESTE 5 - POLIMORFISMO ESTÁTICO (CALCULADORA)
        // =====================================================
        /*
        Calculadora calc = new Calculadora();

        System.out.println("Soma int: " + calc.somar(5, 3));
        System.out.println("Soma double: " + calc.somar(2.5, 3.5));

        System.out.println("Subtração: " + calc.subtrair(10, 4));
        System.out.println("Multiplicação: " + calc.multiplicar(6, 2));
        */


        // =====================================================
        // TESTE 6 - POLIMORFISMO DINÂMICO (FORMAS)
        // =====================================================
        /*
        Forma[] formas = new Forma[2];

        formas[0] = new Circulo(5);
        formas[1] = new Retangulo(4,6);

        for(Forma f : formas){
            System.out.println("Área: " + f.calcularArea());
            System.out.println("Perímetro: " + f.calcularPerimetro());
        }
        */


        // =====================================================
        // TESTE 7 - CLASSE PONTO (DESAFIO)
        // =====================================================
        /*
        Ponto p1 = new Ponto(1,2);
        Ponto p2 = new Ponto(4,6);
        Ponto p3 = new Ponto(7,10);

        System.out.println("Distância: " + p1.distancia(p2));
        System.out.println("Coeficiente angular: " + p1.coeficienteAngular(p2));

        if(Ponto.saoColineares(p1,p2,p3)){
            System.out.println("São colineares");
        }else{
            System.out.println("Não são colineares");
        }
        */

    }
}

