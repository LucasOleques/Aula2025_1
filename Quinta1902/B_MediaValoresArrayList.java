package Quinta1902;

import java.util.ArrayList;

public class B_MediaValoresArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        numeros.add(15);
        numeros.add(20);
        numeros.add(30);

        Integer soma = 0;
        for (Integer num: numeros){
            soma += num;
        }
        double media = soma / numeros.size();
        System.out.println("Média : \n" + media);
        imprimirComForRaiz(numeros);
        imprimirComWhile(numeros);
    }

    private static void imprimirComForRaiz(ArrayList<Integer> numeros) {
        int soma = 0;

        for(int pos =0; pos < numeros.size(); pos++){
            soma += numeros.get(pos);
        }
        double media = soma / numeros.size();
        System.out.println("Média Raiz : \n" + media);
    }
    // Vinicius
    private static void imprimirComWhile(ArrayList<Integer> numeros) {
        int soma = 0;
        int pos = 0;
        int arm = 0;

        while (pos < numeros.toArray().length){
            arm = numeros.get(pos);
            soma += arm;
            pos++;
        }
        double media = soma / numeros.size();
        System.out.println("Média dos guri:\n" + media);
    }
}
