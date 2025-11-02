/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prjlistadeexercicios;

/**
 *
 * @author Guilherme Maurey
 */
public class ParOuImpar {
    
    public int ParesOuImpares(int n){  
    
        // núemro absoluto para negativos funcionarem;
        // se o resto é igual a 1, ele é ímpar;
        // se o resto é igual a 0, ele é par;
        
        if (Math.abs(n) % 2 == 1){
            return 1;
        } else {
            return 0;
        }        
}
}
