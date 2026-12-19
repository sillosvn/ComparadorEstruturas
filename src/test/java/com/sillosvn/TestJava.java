package com.sillosvn;
import com.sillosvn.estrutura.Pilha;
import com.sillosvn.estrutura.Fila;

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
    }
}