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
Classe Funcionario

Representa um funcionário de uma empresa.

Conceito aplicado:
- Encapsulamento
*/

public class Funcionario {
     private String Nome;

     
        
        public Funcionario(String Nome) {
        this.Nome = Nome;
      
    }
        
        public String getNome(){
            return Nome;
        }
         public void setNome(String Nome) {
        this.Nome = Nome;
    }
}
