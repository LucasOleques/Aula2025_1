package ListaEncadeadaApp;

import ListaEncadeadaApp.ListaEncadeada.ListaEncadeada;

public class ListaEncadeadaApp {
    public static void main(String[] args) {
        ListaEncadeada lista = new ListaEncadeada();
        lista.inserir(13);
        lista.inserir(73);
        lista.inserir(8);

        lista.mostrar();

        lista.remover(73);
        System.out.println(" Depois da remoção do 73");

        lista.mostrar();

        lista.inserir(new int[]{9,83,5});
        System.out.println("Depois da inserção 9,83,5");

        lista.reverter();
        System.out.println("Depois da revelação");

        lista.mostrar();

        lista.reverter2();
        System.out.println("Reversão 2");

        lista.mostrar();
    }
}