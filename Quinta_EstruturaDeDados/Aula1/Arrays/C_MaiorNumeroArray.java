package Quinta_EstruturaDeDados.Aula1.Arrays;

public class C_MaiorNumeroArray {
    public static void main(String[] args) {
        int [] numeros = {1,2,3,4,5,6,7,8,9};
        int maior = numeros[0];
        int menor = numeros[0];

        for(int num: numeros){
            if (num > maior) maior = num;
            if (num < menor) menor = num;
        }
        System.out.printf("Maior: %d\nMenor %d", maior, menor);
    }
}
