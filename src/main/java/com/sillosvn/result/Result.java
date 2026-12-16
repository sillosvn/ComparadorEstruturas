package com.sillosvn.result;

public record Result(
            /*Tipo de estrutura, se achou, quantidade de passos, tempo gasto em nano*/
            String structure,
            boolean found,
            int steps,
            long times
    ){

}

