package ListaEncadeadaApp.ListaEncadeada;

import ListaEncadeadaApp.Nodo.Nodo;

public class ListaEncadeada {
    Nodo cabecao = null;

    public void inserir(int dado){
        Nodo novoNodo = new Nodo (dado);

        if(cabecao == null){
            cabecao = novoNodo;
            return;
        }

        Nodo temporario = cabecao;
        while(temporario.proximo != null){
            temporario = temporario.proximo;
        }
        temporario.proximo = novoNodo;

    }

    public void mostrar(){
        Nodo temporario = cabecao;

        while(temporario != null){
            System.out.printf("%d\n", temporario.dado);
            temporario = temporario.proximo;
        }
    }

    public void remover(int dado){
        if(cabecao != null && cabecao.dado == dado){
            cabecao = cabecao.proximo;
            return;
        }

        Nodo temporario = cabecao, anterior = null;

        while(temporario != null && temporario.dado != dado){
            anterior = temporario;
            temporario = temporario.proximo;
        }
        if(temporario == null)
            return;
        anterior.proximo = temporario.proximo;
    }
    public void inserir(int[] dados){
        for (int dado : dados){
            this.inserir(dado);
        }
    }

    public void reverter() {
        Nodo corrente = cabecao,
                proximo = null,
                anterior = null;

        while(corrente != null){
            proximo = corrente.proximo;
            corrente.proximo = anterior;
            anterior = proximo;
            corrente = proximo;
        }
        cabecao = anterior;
    }

    public void reverter2() {
        Nodo temporario = cabecao,
                anterior = null,
                novoCabecao = null;

        while(temporario != null){
            Nodo novoNodo = new Nodo(temporario.dado);

            if(anterior == null) {
                novoCabecao = novoNodo;
            } else {
                novoNodo.proximo = novoCabecao;
                novoCabecao = novoNodo;
            }

            temporario = temporario.proximo;
        }
    }
}