/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prjlistadeexercicios;

/**
 *
 * @author Guilherme Maurey
 */
public class CharOuLet {
    
    /**
     *
     * @param w
     * @return
     */
    public String CharsOuLets(char w){
    
        // usa String para ter um retorno em String
        // se for um dígito(isDigit) vai retornar Carcter
        // se não for um dígito, será obrigatoriamente uma letra
        
        if (Character.isDigit(w)){
            return "Caracter";
    } else {
            return "Letra";
}
    }
}