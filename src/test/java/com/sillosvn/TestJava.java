package com.sillosvn;
import com.sillosvn.estrutura.Pilha;
import com.sillosvn.estrutura.Fila;
import com.sillosvn.estrutura.ListaEncadeada;

public class TestJava {
    public static void main(String[] args) {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.push(6);
        pilha.push(4);
        pilha.push(32);
        pilha.push(7);
        System.out.println(pilha.search(7));
        System.out.println(pilha.remove(4));
        System.out.println(pilha.search(67));

        Fila<Integer> fila = new Fila<>();
        fila.enqueue(6);
        fila.enqueue(4);
        fila.enqueue(32);
        fila.enqueue(7);
        System.out.println(fila.search(6));
        System.out.println(fila.remove(32));
        System.out.println(fila.getSize());
        System.out.println(fila.search(7));
        ListaEncadeada<Integer> lista = new ListaEncadeada<>();
        lista.add(6);
        lista.add(4);
        lista.insert(8);
        lista.add(32);
        lista.add(7);
        System.out.println(lista.search(6));
        System.out.println(lista.remove(32));
        System.out.println(lista.getSize());
        System.out.println(lista.search(7));
        System.out.println(lista.remove(7));
        lista.add(50);
        System.out.println(lista.search(50));
        System.out.println(lista.remove(999));
    }
}