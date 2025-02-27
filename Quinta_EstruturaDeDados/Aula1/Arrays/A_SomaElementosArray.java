package Quinta_EstruturaDeDados.Aula1.Arrays;

public class A_SomaElementosArray {
    public static void main(String[] args) {
        int [] numeros = {1,2,3,4,5};
        int soma = 0;

        for(int num: numeros){
            soma += num;
        }
        System.out.println("Soma:\n" + soma);
        imprimirSomaUsandoForTradicional(numeros);
        imprimirSomaUsandoWhile(numeros);
    }
    private static void imprimirSomaUsandoForTradicional(int[] numeros) {
        int soma = 0;
        for(int idx = 0; idx < numeros.length; idx++){
            soma += numeros[idx];
        }
        System.out.println("Soma Raiz:\n" + soma);
    }
    private static void imprimirSomaUsandoWhile(int[] numeros) {
        int soma = 0;
        int idx = 0;

        while (idx < numeros.length){
            soma += numeros[idx];
            idx++;
        }
        System.out.println("Sominha dos guri:\n" + soma);
    }
}