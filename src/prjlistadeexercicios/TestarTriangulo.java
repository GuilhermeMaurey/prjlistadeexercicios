/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prjlistadeexercicios;

/**
 *
 * @author Guilherme Maurey
 */
public class TestarTriangulo {
    
    // 1. condição para ser triângulo = soma de dois lados > terceiro lado(V ou F).
    // se F, retorna que não é triângulo.
    
    public static String TesteTriangulo(double A, double B, double C){
    boolean confirma = (A + B > C) && (A + C > B) && (B + C > A);
    
    if (!confirma){
    return "não formam um triângulo.";
    }
    
    // mas se for triângulo, vamos classificar de acordo com cada um: equilátero, isósceles ou escaleno.
    
    if (A == B && B == C){
    return "formam um triângulo Equilátero, ou seja, possui três lados iguais.";
    }
    
    else if (A == B || A == C || B == C) {
    return "formam um triângulo Isósceles, onde 2 lados são iguais.";
    }
    
    else {
    return "formam um triângulo Escaleno, no qual os lados são diferentes.";
    }
    
    };
}
