/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prjlistadeexercicios;

import java.util.Scanner;

/**
 * @author Guilherme Maurey
 */
public class Prjlistadeexercicios {

    /**
     * @param args the command line arguments
     */
    public void main(String[] args) {
       //exercicio1 SomaDeDoisNumeros();
       //exercicio2 NumeroAoCubo();
       //exercicio3 NumeroParOuImpar();
       //exercicio4 CaracterOuLetra();
       //exercicio5 PrestacaoAtrasada();
       //exercicio6 PotenciaNumero();
       //exercicio7 TesteDoTriangulo();
       //exercicio8 Bhaskara(); 
    }
    
    public static void SomaDeDoisNumeros(){
        
        //entrada
        // 1. definir valores
        
    double a = 0.0;
    double b = 0.0;
    
        // 2. leitura dos valores
        
    Scanner scanner = new Scanner(System.in);
    System.out.print(" Informe o primeiro número: ");
    a = scanner.nextDouble();
    System.out.print(" Informe o segundo número: ");
    b = scanner.nextDouble();
        
        //processamento
        // 3. operação
        
    double soma = a + b;
    
        //saída
        // 4. impressão do resultado
        
        System.out.println("O resultado da soma é" + soma);
    }
    
    public static void NumeroAoCubo(){
    
        //entrada
        // 1. definir valores
    
    Double n = 0.0;

        // 2. leitura dos valores
        
    Scanner scanner = new Scanner(System.in);
    System.out.print("Informe o número que deseja elevar ao cubo: ");
    n = scanner.nextDouble(); 
    
        // 3. operação
        
    Double aoCubo = Math.pow(n, 3);
    
        //saída
        // 4. impressão do resultado
        
        System.out.println("O número" + n + "elevado ao cubo é = " + aoCubo);
}
    
    public void NumeroParOuImpar(){

        // criar a classe ParOuImpar com método de verificação
        // criar o objeto confirmar para acessar essa classe

        ParOuImpar confirmar = new ParOuImpar();
        
        // definir valores habilitando entrada do usuário
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número inteiro: ");
        int n = scanner.nextInt();
        
        /* criar o objeto result, chamando o método ParesOuImpares,
           que será acessado na classe ParOuImpar pelo objeto confirmar
        */
        
        int result = confirmar.ParesOuImpares(n);
        
        // usar um if/else para imprimir o resultado com uma das alternativas
        
        System.out.println("-----------------------------");
        
        if (result == 1) {
        System.out.println("O número " + n + " é ÍMPAR.");
            } else {
        System.out.println("O número " + n + " é PAR.");
            }
        
        /* 
        dica interessante: poderia excluir a linha 78 e acessar a classe diretamente.
        a linha 91 ficaria: int result = ParOuImpar.ParesOuImpares(n);
        */
    }
    
    public void CaracterOuLetra(){
    
        // criar a classe CharOuLet com método de verificação
        // criar o objeto confirmar para invocar o método
        CharOuLet confirmar = new CharOuLet();
        
        // entrada do usuário - char é usado de forma diferente
        // vamos criar uma string e depois chamar o primeiro char dessa string
        // proprio NetBeans sugeriu usar Next() pois se usar NextString precisa de parâmetro
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Informe um caractere: ");
        String w = scanner.next();
        
        // criar o objeto chamando o primeiro caractere do que foi digitado em "w"
        // se não fizer isso vai dar erro, pois não converte String em Char
        char v = w.charAt(0);
        
        
         // criar o objeto entrada chamando o método de confirmação (em String!)
        String entrada = confirmar.CharsOuLets(v);
        
        
        // imprimir o resultado com uma das alternativas
        System.out.println("-----------------------------");
        
        
        System.out.println("O caractere " + w + " é um(a) " + entrada);
        
    };
    
    public void PrestacaoAtrasada(){
    
        // obtendo o valor da prestação, a taxa de juros e os meses de atraso
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Informe o valor da prestação em R$: ");
        double valor = scanner.nextDouble();
        
        System.out.println("Informe a taxa de juros a ser aplicada mensalmente usando: ");
        double taxa = scanner.nextDouble();
        
        System.out.println("Informe há quantos meses está atrasada: ");
        int tempo = scanner.nextInt();
        
        
        // chamando a classe CalculadoraPrestacao
        CalculadoraPrestacao calc = new CalculadoraPrestacao();
        
        
        // chamando o método através da classe
        double prestacaoatualizada = calc.CalcPrest(valor, taxa, tempo);
        
        
        // imprimindo os resultados 
        
        System.out.println("---------------------------------------");
        System.out.println("O valor atual da prestação é de: R$" + prestacaoatualizada );
        
    };
    
    public static void PotenciaNumero(){
    
        // 1. definir valores
        
        double a = 0.0;
        double b = 0.0;
        
        // 2. leitura dos valores
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe um número: ");
        a = scanner.nextFloat();
        
        System.out.println("Informe a potência desejada: ");
        b = scanner.nextFloat();
        
        // 3. operação
        
        double resultado = Potencia.potenciaN(a, b);
        
        // 4. imprimindo o resultado

        System.out.println("O número " + a + "elevado à potência " + b + " é igual a: " + resultado);
    };
    
    public static void TesteDoTriangulo(){
        
    // 1. definir valores
        
        double A = 0.0;
        double B = 0.0;
        double C = 0.0;
        
        // 2. leitura dos valores
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro lado: ");
        A = scanner.nextFloat();
        
        System.out.println("Informe o segundo lado: ");
        B = scanner.nextFloat();
        
        System.out.println("Informe o terceiro lado: ");
        C = scanner.nextFloat();
        
        // 3. operação
        
        String TestTriangulo = TestarTriangulo.TesteTriangulo(A, B, C);
        
        // 4. impressão do resultado
        
        System.out.println("Os lados " + A + ", " + B + " e " + C + " " + TestTriangulo);
        
    };
    
    public static void Bhaskara(){
    
        // recebendo valores 
        
        double a = 0.0;
        double b = 0.0;
        double c = 0.0;
        
        // 2. leitura dos valores
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro coeficiente: ");
        a = scanner.nextFloat();
        
        System.out.println("Informe o segundo coeficiente: ");
        b = scanner.nextFloat();
        
        System.out.println("Informe o terceiro coeficiente: ");
        c = scanner.nextFloat();
        
        // instanciando o método para verificação das raízes
        
        DeltaBhaskara FormBhask = new DeltaBhaskara();
        
        // calculando 
        
        String resultado = FormBhask.CalcRaizes(a, b, c);
        System.out.println(resultado);
        
    };
}   

