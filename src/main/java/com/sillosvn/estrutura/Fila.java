package com.sillosvn.estrutura;

import com.sillosvn.result.Result;

public class Fila<E> {
    private class Node{
        Node next;
        E value;

        private Node(E value){
            this.value=value;
        }
    }
    private Node first;
    private Node last;
    private int size;

public int getSize(){
    return size;
}
public void enqueue(E value){
    Node auxNode = new Node(value);
    if(getSize()==0) {
        first = auxNode;
    }
    else{
        last.next = auxNode;
    }
    last = auxNode;
    size++;
}
public E dequeue(){
    if(getSize()==0){
        return null;
    }
    Node auxNode = first;
    first = first.next;
    size--;
    if(getSize()==0){
        last=null;
    }
return auxNode.value;
}
public Result search(E value){
    Node auxNode = first;
    int steps=0;
    long start = System.nanoTime();
    while(auxNode!=null){
        steps++;
        if(auxNode.value.equals(value)){
            long time = System.nanoTime()-start;
            return new Result("Fila", true , steps, time);
        }
        else{
            auxNode = auxNode.next;
        }
    }
    long time = System.nanoTime()-start;
    return new Result("Fila", false , steps, time);
}
public Result remove(E value){
    Node auxNode = first;
    int steps=0;
    long start = System.nanoTime();
    int total = size;
    boolean found = false;

    for(int i=0;i<total;i++){
    E atual = dequeue();
    steps++;
    if(!found && atual.equals(value)) {
        found = true;
    }
    else{
        enqueue(atual);
        steps++;
    }
    }
    long time = System.nanoTime()-start;
    return new Result("Fila", found , steps, time);
    }
}
