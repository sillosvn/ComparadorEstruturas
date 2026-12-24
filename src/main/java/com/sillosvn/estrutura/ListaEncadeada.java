package com.sillosvn.estrutura;

import com.sillosvn.result.Result;

public class ListaEncadeada<E> {
    private class Node {
        Node next;
        E value;

        private Node(E value) {
            this.value = value;
        }
    }
        private Node first;
        private Node last;
        private int size;

        public int getSize() {
            return size;
        }
        public void insert(E value){
            Node auxNode = new Node(value);
            if(getSize()==0){
                first = auxNode;
                last = auxNode;
            }
            else{
                auxNode.next = first;
                first = auxNode;
            }
            size++;
        }
        public void add(E value){
            if(getSize()==0){
                insert(value);
            }
            else{
                Node auxNode = new Node(value);
                last.next= auxNode;
                size++;
                last = auxNode;
            }


        }

        public Result search(E value){
            Node auxNode = first;
            boolean found = false;
            int steps=0;
            long start = System.nanoTime();
            while(auxNode!=null){

                steps++;
                if(auxNode.value.equals(value)){
                    found = true;
                    long time =System.nanoTime()-start;
                    return new Result("Lista",found,steps,time);
                }
                else{
                    auxNode = auxNode.next;
                }
            }
            long time = System.nanoTime()-start;
            return new Result("Lista",found,steps,time);
        }
        public Result remove(E value){
            Node auxNode= first;
            boolean found = false;
            int steps=0;
            long start = System.nanoTime();
            if(getSize()==0){
                long time = System.nanoTime()-start;
                return new Result("Lista",found,steps,time);
            }
            steps++;
            if(auxNode.value.equals(value)){
                first = first.next;
                size--;
                if(getSize()==0){
                    last=null;
                }
                long time = System.nanoTime()-start;
                return new Result("Lista",true,steps,time);
            }
            while(auxNode.next!=null){
                steps++;
                if(auxNode.next.value.equals(value)){
                    auxNode.next = auxNode.next.next;
                    if(auxNode.next==null){
                        last=auxNode;
                    }
                    size--;
                    long time = System.nanoTime()-start;
                    return new Result("Lista",true,steps,time);

                }
                else{
                    auxNode=auxNode.next;
                }
            }
            long time = System.nanoTime()-start;
            return new Result("Lista",found,steps,time);
        }
    }

