/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prjlistadeexercicios;

/**
 *
 * @author Guilherme Maurey
 */
public class CalculadoraPrestacao {
    
    public double CalcPrest(double valor, double taxa, int tempo){
    
    // calculo da prestacao
    // primeiro vamos definir a fórumla que calcula o valor devido pelo atraso
    // ao colocar taxa / 100 o valor de taxa informado já é o valor %, sem precisar de entrada 0.5, para 5%, por exemplo
    
    double atraso = valor * (taxa / 100) * tempo;
    
    // depois colocamos a fórumla final
    
    double prestacao = valor + atraso;
    return prestacao;
    }
}
