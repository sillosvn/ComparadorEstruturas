package com.sillosvn;
import com.sillosvn.estrutura.Pilha;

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
    }
}