/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prjlistadeexercicios;

/**
 *
 * @author Guilherme Maurey
 */
public class DeltaBhaskara {
    
    // calculando as raizes e verificando se o coeficiente é igual a zero.
    
    public String CalcRaizes (double a, double b, double c) {
    if (a == 0){
    return "Não é uma equação.";
    }
    
    // calculando delta
    // Delta = b^2 - 4ac
    
    double delta = (b * b) - (4 * a *c);
    
    // Delta não pode ser negativo
    
    if (delta < 0){
    return "Delta não pode ser negativo.";
    }
    
    // Raiz de Delta
    
    double raizDelta = Math.sqrt(delta);
    
    // Fórmula de Bhaskara: x = (-b +- raiz(delta)) / (2a)
        
    double fBhaskara = (-b + raizDelta) / (2 * a);
    
    // if Delta = 0, só há uma raiz
    
    if (delta == 0){
    return String.format("Existe apenas uma raiz: " + fBhaskara);    
    }
    else {
    double fBhaskara2 = (-b - raizDelta) / (2 * a);
         
    return String.format("Raízes: " + fBhaskara + fBhaskara2);
    }
    
    }
}
