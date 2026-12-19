package com.sillosvn.estrutura;


import com.sillosvn.result.Result;

public class Pilha<E> {
    private class Node{
        Node next;
        E value;

        private Node(E value){
            this.value = value;
        }
    }
    private Node top;
    private int height;

    public int getHeight(){
        return height;
    }

    public void push(E value){
    Node auxNode = new Node(value);
    auxNode.next = top;
    top = auxNode;
    height++;
    }

    public E pop(){
        if(height==0){
            return null;
        }
        E value = top.value;
        top = top.next;
        height--;
        return value;
    }
    public Result search(E value) {
        Node auxNode = top;
        long start = System.nanoTime();
        int steps = 0;

        while (auxNode != null) {
            steps++;
            if (auxNode.value.equals(value)) {
                long time = System.nanoTime()-start;
                return new Result("Pilha", true, steps,time);
            } else {
                auxNode = auxNode.next;
            }
        }
        long time = System.nanoTime()-start;
        return new Result("Pilha", false, steps, time);
    }
    public Result remove(E value){

        long start = System.nanoTime();
        int steps = 0;
        boolean found = false;
        Pilha<E> auxPilha = new Pilha<>();//Usar como auxiliar para receber o pilha.pop da pilha principal, quando o removido não for o top.

        while(top!=null){
            if(top.value.equals(value)){
                steps++;
                found=true;
                pop();
                break;
        }
            else{
            auxPilha.push(pop());
            steps++;
        }
        }
        while(auxPilha.top!=null){
            push(auxPilha.pop());
            steps++;
        }
        long time = System.nanoTime()-start;
        return new Result("Pilha", found, steps, time);
    }

}