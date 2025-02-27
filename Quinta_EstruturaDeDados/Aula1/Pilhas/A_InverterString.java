package Quinta_EstruturaDeDados.Aula1.Pilhas;

/*
Inverter uma String usando Pilha
Problema: Dada uma string, use uma pilha para inverter sua ordem.
 */

import java.util.Stack;

public class A_InverterString {
    public static void main(String[] args) {
        System.out.println(inverter("Estrutura de Dados"));
    }

    private static String inverter(String str) {
        Stack<Character> pilha = new Stack<>();

        for(char caracter: str.toCharArray()){
            pilha.push(caracter);
        }

        StringBuilder strInvertida = new StringBuilder();
        while (!pilha.isEmpty()){
            strInvertida.append(pilha.pop());
        }
        return strInvertida.toString();
    }
}
